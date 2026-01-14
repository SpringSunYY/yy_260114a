package cn.iocoder.yudao.module.antchain.service.encrypt;

import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.module.antchain.enums.ErrorCodeConstants;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.apache.commons.codec.binary.Hex;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Base64;

import static cn.iocoder.yudao.module.antchain.enums.ErrorCodeConstants.ANTCHAIN_ENCRYPT_CONTENT_FAILE;
import static com.baomidou.mybatisplus.extension.ddl.DdlScriptErrorHandler.PrintlnLogErrorHandler.log;

@Service
public class DepositEncryptServiceImpl implements DepositEncryptService {

    // ========== 配置常量 ==========

    private static final String AES_ALGORITHM = "AES";
    private static final String AES_TRANSFORMATION = "AES/GCM/NoPadding";
    private static final String SECRET_KEY_ALGORITHM = "PBKDF2WithHmacSHA256";
    private static final int GCM_TAG_LENGTH = 128; // GCM标签长度，可以是128, 120, 112, 104, 96
    private static final int GCM_IV_LENGTH = 12; // GCM IV长度，推荐12字节

    private static final String HASH_ALGORITHM = "SHA-256";
    private static final int SALT_LENGTH = 16; // 盐值长度
    private static final int ITERATION_COUNT = 65536; // PBKDF2迭代次数
    private static final int KEY_LENGTH = 256; // 密钥长度

    // ========== 配置属性 ==========

    @Value("${yudao.encrypt.deposit-key:default-deposit-key-2023}")
    private String encryptKey;

    @Value("${yudao.encrypt.deposit-salt:default-deposit-salt-2023}")
    private String salt;

    // ========== 内部状态 ==========

    private SecretKey cachedSecretKey;
    private final Object lock = new Object();

    // ========== 核心方法 ==========

    /**
     * 获取加密密钥（线程安全）
     */
    private SecretKey getKey() {
        if (cachedSecretKey == null) {
            synchronized (lock) {
                if (cachedSecretKey == null) {
                    cachedSecretKey = generateSecretKey();
                }
            }
        }
        return cachedSecretKey;
    }

    /**
     * 生成密钥
     */
    private SecretKey generateSecretKey() {
        try {
            // 方法1：使用PBKDF2从密码和盐生成密钥
            return generateSecretKeyPBKDF2();

            // 方法2：或者直接使用字符串的哈希作为密钥
            // return generateSecretKeyFromHash();

        } catch (Exception e) {
            log.error("生成加密密钥失败", e);
            throw new ServiceException(ErrorCodeConstants.ANTCHAIN_GENERATE_SECRET_KEY_FAILE);
        }
    }

    /**
     * 方法1：使用PBKDF2生成密钥
     */
    private SecretKey generateSecretKeyPBKDF2() throws Exception {
        // 将密码和盐值转换为字节数组
        char[] password = encryptKey.toCharArray();
        byte[] saltBytes = salt.getBytes(StandardCharsets.UTF_8);

        // 使用PBKDF2生成密钥
        KeySpec spec = new PBEKeySpec(password, saltBytes, ITERATION_COUNT, KEY_LENGTH);
        SecretKeyFactory factory = SecretKeyFactory.getInstance(SECRET_KEY_ALGORITHM);
        byte[] keyBytes = factory.generateSecret(spec).getEncoded();

        // 创建AES密钥
        return new SecretKeySpec(keyBytes, AES_ALGORITHM);
    }

    /**
     * 方法2：使用字符串哈希直接生成密钥
     */
    private SecretKey generateSecretKeyFromHash() throws Exception {
        // 计算密钥字符串的SHA-256哈希
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = digest.digest(encryptKey.getBytes(StandardCharsets.UTF_8));

        // 使用哈希的前32字节作为AES-256密钥
        byte[] keyBytes = new byte[32];
        System.arraycopy(hashBytes, 0, keyBytes, 0, Math.min(hashBytes.length, 32));

        // 创建AES密钥
        return new SecretKeySpec(keyBytes, AES_ALGORITHM);
    }

    // ========== 加密方法 ==========

    /**
     * 加密存证内容
     */
    public String encrypt(String content) {
        try {
            // 1. 生成随机的IV
            byte[] iv = generateIV();

            // 2. 获取密钥
            SecretKey secretKey = getKey();

            // 3. 初始化加密器
            Cipher cipher = Cipher.getInstance(AES_TRANSFORMATION);
            GCMParameterSpec parameterSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey, parameterSpec);

            // 4. 执行加密
            byte[] encryptedBytes = cipher.doFinal(content.getBytes(StandardCharsets.UTF_8));

            // 5. 组合 IV + 加密内容
            byte[] combined = new byte[iv.length + encryptedBytes.length];
            System.arraycopy(iv, 0, combined, 0, iv.length);
            System.arraycopy(encryptedBytes, 0, combined, iv.length, encryptedBytes.length);

            // 6. 返回Base64编码的字符串
            return Base64.getEncoder().encodeToString(combined);

        } catch (Exception e) {
            log.error("加密存证内容失败", e);
            throw new ServiceException(ErrorCodeConstants.ANTCHAIN_ENCRYPT_CONTENT_FAILE);
        }
    }

    /**
     * 解密存证内容
     */
    public String decrypt(String encryptedContent) {
        try {
            // 1. 解码Base64
            byte[] combined = Base64.getDecoder().decode(encryptedContent);

            // 2. 分离IV和加密内容
            if (combined.length < GCM_IV_LENGTH) {
                throw new IllegalArgumentException("加密内容格式错误");
            }

            byte[] iv = new byte[GCM_IV_LENGTH];
            byte[] encryptedBytes = new byte[combined.length - GCM_IV_LENGTH];
            System.arraycopy(combined, 0, iv, 0, GCM_IV_LENGTH);
            System.arraycopy(combined, GCM_IV_LENGTH, encryptedBytes, 0, encryptedBytes.length);

            // 3. 获取密钥
            SecretKey secretKey = getKey();

            // 4. 初始化解密器
            Cipher cipher = Cipher.getInstance(AES_TRANSFORMATION);
            GCMParameterSpec parameterSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);
            cipher.init(Cipher.DECRYPT_MODE, secretKey, parameterSpec);

            // 5. 执行解密
            byte[] decryptedBytes = cipher.doFinal(encryptedBytes);

            // 6. 返回原始内容
            return new String(decryptedBytes, StandardCharsets.UTF_8);

        } catch (Exception e) {
            log.error("解密存证内容失败", e);
            throw new ServiceException(ErrorCodeConstants.ANTCHAIN_DECRYPT_CONTENT_FAILE);
        }
    }

    /**
     * 安全地加密内容，并返回加密数据和验证信息
     */
    public EncryptResult encryptWithResult(String content) {
        try {
            // 计算内容哈希
            String contentHash = calculateHash(content);

            // 加密内容
            String encryptedContent = encrypt(content);

            // 返回加密结果
            return new EncryptResult(encryptedContent, contentHash);

        } catch (Exception e) {
            log.error("安全加密内容失败", e);
            throw new ServiceException(ErrorCodeConstants.ANTCHAIN_ENCRYPT_WITH_RESULT_FAILE);
        }
    }

    /**
     * 验证并解密内容
     */
    public String decryptWithVerification(String encryptedContent, String expectedHash) {
        try {
            // 先解密
            String content = decrypt(encryptedContent);

            // 验证哈希
            String actualHash = calculateHash(content);
            if (!actualHash.equals(expectedHash)) {
                throw new ServiceException(ErrorCodeConstants.ANTCHAIN_DECRYPT_WITH_VERIFICATION_FAILE);
            }

            return content;

        } catch (Exception e) {
            log.error("验证并解密内容失败", e);
            throw new ServiceException(ErrorCodeConstants.ANTCHAIN_DECRYPT_WITH_VERIFICATION_FAILE);
        }
    }

    // ========== 哈希计算方法 ==========

    /**
     * 计算内容哈希（SHA-256）
     */
    public String calculateHash(String content) {
        try {
            MessageDigest digest = MessageDigest.getInstance(HASH_ALGORITHM);
            byte[] hashBytes = digest.digest(content.getBytes(StandardCharsets.UTF_8));
            return bytesToHex(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            log.error("计算哈希失败，算法不存在: {}", e);
            throw new ServiceException(ErrorCodeConstants.ANTCHAIN_CALCULATE_HASH_FAILE);
        }
    }

    /**
     * 计算文件哈希（SHA-256）
     */
    public String calculateFileHash(byte[] fileContent) {
        try {
            MessageDigest digest = MessageDigest.getInstance(HASH_ALGORITHM);
            byte[] hashBytes = digest.digest(fileContent);
            return bytesToHex(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            log.error("计算文件哈希失败，算法不存在: {}",  e);
            throw new ServiceException(ErrorCodeConstants.ANTCHAIN_CALCULATE_FILE_HASH_FAILE);
        }
    }

    // ========== 辅助方法 ==========

    /**
     * 生成随机的IV
     */
    private byte[] generateIV() {
        byte[] iv = new byte[GCM_IV_LENGTH];
        new SecureRandom().nextBytes(iv);
        return iv;
    }

    /**
     * 字节数组转十六进制字符串
     */
    private String bytesToHex(byte[] bytes) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : bytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }

    /**
     * 加密结果
     */
    @Data
    @AllArgsConstructor
    public static class EncryptResult {
        private String encryptedContent; // 加密后的内容
        private String contentHash;      // 内容哈希值
    }
}
