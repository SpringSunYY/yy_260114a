package cn.iocoder.yudao.module.antchain.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HexFormat;

import lombok.extern.slf4j.Slf4j;


import java.util.zip.CRC32;

/**
 * 哈希工具类
 * 提供多种哈希算法的计算功能，包括短哈希生成
 */
@Slf4j
public class HashUtils {

    // ========== 哈希算法常量 ==========

    public static final String ALGORITHM_MD5 = "MD5";
    public static final String ALGORITHM_SHA1 = "SHA-1";
    public static final String ALGORITHM_SHA256 = "SHA-256";
    public static final String ALGORITHM_SHA512 = "SHA-512";
    public static final String ALGORITHM_SHA3_256 = "SHA3-256";
    public static final String ALGORITHM_SHA3_512 = "SHA3-512";

    // ========== 默认算法和常量 ==========

    private static final String DEFAULT_ALGORITHM = ALGORITHM_SHA256;
    private static final HexFormat HEX_FORMAT = HexFormat.of();
    private static final int DEFAULT_SHORT_HASH_LENGTH = 8; // 默认短哈希长度

    // ========== 短哈希方法 ==========

    /**
     * 计算字符串的短哈希（默认SHA-256，取前8位）
     *
     * @param input 输入字符串
     * @return 短哈希字符串
     */
    public static String sha256Short(String input) {
        return sha256Short(input, DEFAULT_SHORT_HASH_LENGTH);
    }

    /**
     * 计算字符串的短哈希（SHA-256，取前length位）
     *
     * @param input 输入字符串
     * @param length 哈希长度
     * @return 短哈希字符串
     */
    public static String sha256Short(String input, int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("哈希长度必须大于0");
        }

        String fullHash = sha256(input);
        if (length >= fullHash.length()) {
            return fullHash;
        }
        return fullHash.substring(0, length);
    }

    /**
     * 计算带盐值的短哈希
     *
     * @param input 输入字符串
     * @param salt 盐值
     * @param length 哈希长度
     * @return 短哈希字符串
     */
    public static String sha256ShortWithSalt(String input, String salt, int length) {
        String combined = input + salt;
        return sha256Short(combined, length);
    }

    /**
     * 计算字符串的短哈希（通用方法）
     *
     * @param input 输入字符串
     * @param algorithm 哈希算法
     * @param length 哈希长度
     * @return 短哈希字符串
     */
    public static String shortHash(String input, String algorithm, int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("哈希长度必须大于0");
        }

        String fullHash = hash(input, algorithm);
        if (length >= fullHash.length()) {
            return fullHash;
        }
        return fullHash.substring(0, length);
    }

    // ========== 一致性哈希方法 ==========

    /**
     * 计算一致性短哈希（基于MurmurHash变种）
     * 用于分布式系统中的一致哈希分片
     *
     * @param input 输入字符串
     * @param maxValue 最大分片值
     * @return 一致性哈希值（0 ~ maxValue-1）
     */
    public static int consistentShortHash(String input, int maxValue) {
        if (maxValue <= 0) {
            throw new IllegalArgumentException("最大分片值必须大于0");
        }

        // 使用CRC32作为简单的一致性哈希
        CRC32 crc32 = new CRC32();
        crc32.update(input.getBytes(StandardCharsets.UTF_8));
        long hash = crc32.getValue();

        return (int) (Math.abs(hash) % maxValue);
    }

    /**
     * 计算分片ID（基于短哈希）
     *
     * @param input 输入字符串
     * @param shardCount 分片数量
     * @return 分片ID（1 ~ shardCount）
     */
    public static int calculateShardId(String input, int shardCount) {
        if (shardCount <= 0) {
            throw new IllegalArgumentException("分片数量必须大于0");
        }

        // 使用短哈希计算分片
        String shortHash = sha256Short(input, 4); // 取4位哈希
        int hashValue = Integer.parseInt(shortHash, 16); // 转为十进制

        return (hashValue % shardCount) + 1; // 分片ID从1开始
    }

    // ========== 基础哈希方法 ==========

    /**
     * 计算字符串的哈希值（默认SHA-256）
     *
     * @param input 输入字符串
     * @return 十六进制哈希字符串
     */
    public static String hash(String input) {
        return hash(input, DEFAULT_ALGORITHM);
    }

    /**
     * 计算字符串的哈希值
     *
     * @param input 输入字符串
     * @param algorithm 哈希算法
     * @return 十六进制哈希字符串
     */
    public static String hash(String input, String algorithm) {
        try {
            MessageDigest digest = MessageDigest.getInstance(algorithm);
            byte[] hashBytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            return HEX_FORMAT.formatHex(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            log.error("哈希算法不存在: {}", algorithm, e);
            throw new RuntimeException("哈希算法不存在: " + algorithm, e);
        }
    }

    /**
     * 计算字节数组的哈希值
     *
     * @param input 输入字节数组
     * @param algorithm 哈希算法
     * @return 十六进制哈希字符串
     */
    public static String hash(byte[] input, String algorithm) {
        try {
            MessageDigest digest = MessageDigest.getInstance(algorithm);
            byte[] hashBytes = digest.digest(input);
            return HEX_FORMAT.formatHex(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            log.error("哈希算法不存在: {}", algorithm, e);
            throw new RuntimeException("哈希算法不存在: " + algorithm, e);
        }
    }

    // ========== 特定算法快捷方法 ==========

    /**
     * 计算MD5哈希
     */
    public static String md5(String input) {
        return hash(input, ALGORITHM_MD5);
    }

    /**
     * 计算MD5哈希（字节数组）
     */
    public static String md5(byte[] input) {
        return hash(input, ALGORITHM_MD5);
    }

    /**
     * 计算SHA-1哈希
     */
    public static String sha1(String input) {
        return hash(input, ALGORITHM_SHA1);
    }

    /**
     * 计算SHA-256哈希（最常用）
     */
    public static String sha256(String input) {
        return hash(input, ALGORITHM_SHA256);
    }

    /**
     * 计算SHA-256哈希（字节数组）
     */
    public static String sha256(byte[] input) {
        return hash(input, ALGORITHM_SHA256);
    }

    /**
     * 计算SHA-512哈希
     */
    public static String sha512(String input) {
        return hash(input, ALGORITHM_SHA512);
    }

    /**
     * 计算SHA3-256哈希
     */
    public static String sha3_256(String input) {
        return hash(input, ALGORITHM_SHA3_256);
    }

    /**
     * 计算SHA3-512哈希
     */
    public static String sha3_512(String input) {
        return hash(input, ALGORITHM_SHA3_512);
    }

    // ========== 带盐值的哈希方法 ==========

    /**
     * 计算带盐值的哈希
     *
     * @param input 输入字符串
     * @param salt 盐值
     * @return 十六进制哈希字符串
     */
    public static String hashWithSalt(String input, String salt) {
        return hashWithSalt(input, salt, DEFAULT_ALGORITHM);
    }

    /**
     * 计算带盐值的哈希
     *
     * @param input 输入字符串
     * @param salt 盐值
     * @param algorithm 哈希算法
     * @return 十六进制哈希字符串
     */
    public static String hashWithSalt(String input, String salt, String algorithm) {
        String combined = input + salt;
        return hash(combined, algorithm);
    }

    /**
     * 生成随机盐值
     *
     * @param length 盐值长度
     * @return Base64编码的盐值
     */
    public static String generateSalt(int length) {
        byte[] salt = new byte[length];
        new SecureRandom().nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }

    // ========== 验证方法 ==========

    /**
     * 验证短哈希
     *
     * @param input 输入字符串
     * @param shortHash 短哈希值
     * @param length 哈希长度
     * @return 是否匹配
     */
    public static boolean verifyShortHash(String input, String shortHash, int length) {
        String calculated = sha256Short(input, length);
        return calculated.equalsIgnoreCase(shortHash);
    }

    /**
     * 验证哈希
     *
     * @param input 输入字符串
     * @param expectedHash 期望的哈希值
     * @return 是否匹配
     */
    public static boolean verify(String input, String expectedHash) {
        return verify(input, expectedHash, DEFAULT_ALGORITHM);
    }

    /**
     * 验证哈希
     *
     * @param input 输入字符串
     * @param expectedHash 期望的哈希值
     * @param algorithm 哈希算法
     * @return 是否匹配
     */
    public static boolean verify(String input, String expectedHash, String algorithm) {
        String actualHash = hash(input, algorithm);
        return actualHash.equalsIgnoreCase(expectedHash);
    }

    /**
     * 验证带盐值的哈希
     *
     * @param input 输入字符串
     * @param expectedHash 期望的哈希值
     * @param salt 盐值
     * @return 是否匹配
     */
    public static boolean verifyWithSalt(String input, String expectedHash, String salt) {
        return verifyWithSalt(input, expectedHash, salt, DEFAULT_ALGORITHM);
    }

    /**
     * 验证带盐值的哈希
     *
     * @param input 输入字符串
     * @param expectedHash 期望的哈希值
     * @param salt 盐值
     * @param algorithm 哈希算法
     * @return 是否匹配
     */
    public static boolean verifyWithSalt(String input, String expectedHash, String salt, String algorithm) {
        String actualHash = hashWithSalt(input, salt, algorithm);
        return actualHash.equalsIgnoreCase(expectedHash);
    }

    // ========== 特殊格式哈希 ==========

    /**
     * 计算Base64编码的哈希
     *
     * @param input 输入字符串
     * @return Base64编码的哈希
     */
    public static String base64Hash(String input) {
        return base64Hash(input, DEFAULT_ALGORITHM);
    }

    /**
     * 计算Base64编码的哈希
     *
     * @param input 输入字符串
     * @param algorithm 哈希算法
     * @return Base64编码的哈希
     */
    public static String base64Hash(String input, String algorithm) {
        try {
            MessageDigest digest = MessageDigest.getInstance(algorithm);
            byte[] hashBytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            log.error("哈希算法不存在: {}", algorithm, e);
            throw new RuntimeException("哈希算法不存在: " + algorithm, e);
        }
    }

    /**
     * 计算URL安全的Base64哈希
     */
    public static String urlSafeHash(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance(DEFAULT_ALGORITHM);
            byte[] hashBytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            return Base64.getUrlEncoder().withoutPadding().encodeToString(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            log.error("哈希算法不存在: {}", DEFAULT_ALGORITHM, e);
            throw new RuntimeException("哈希算法不存在: " + DEFAULT_ALGORITHM, e);
        }
    }

    /**
     * 计算短Base64哈希
     */
    public static String shortBase64Hash(String input, int length) {
        String base64 = base64Hash(input);
        if (length >= base64.length()) {
            return base64;
        }
        return base64.substring(0, length);
    }

    // ========== 文件哈希方法 ==========

    /**
     * 计算文件的短哈希
     *
     * @param filePath 文件路径
     * @param length 哈希长度
     * @return 短哈希字符串
     */
    public static String fileShortHash(String filePath, int length) {
        String fullHash = fileHash(filePath, DEFAULT_ALGORITHM);
        if (length >= fullHash.length()) {
            return fullHash;
        }
        return fullHash.substring(0, length);
    }

    /**
     * 计算文件的哈希值
     *
     * @param filePath 文件路径
     * @param algorithm 哈希算法
     * @return 十六进制哈希字符串
     */
    public static String fileHash(String filePath, String algorithm) {
        try {
            MessageDigest digest = MessageDigest.getInstance(algorithm);
            try (java.io.InputStream inputStream = new java.io.FileInputStream(filePath)) {
                byte[] buffer = new byte[8192];
                int bytesRead;
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    digest.update(buffer, 0, bytesRead);
                }
            }
            byte[] hashBytes = digest.digest();
            return HEX_FORMAT.formatHex(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            log.error("哈希算法不存在: {}", algorithm, e);
            throw new RuntimeException("哈希算法不存在: " + algorithm, e);
        } catch (java.io.IOException e) {
            log.error("读取文件失败: {}", filePath, e);
            throw new RuntimeException("读取文件失败: " + filePath, e);
        }
    }

    /**
     * 计算文件流的哈希值
     *
     * @param inputStream 输入流
     * @param algorithm 哈希算法
     * @return 十六进制哈希字符串
     */
    public static String streamHash(java.io.InputStream inputStream, String algorithm) {
        try {
            MessageDigest digest = MessageDigest.getInstance(algorithm);
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                digest.update(buffer, 0, bytesRead);
            }
            byte[] hashBytes = digest.digest();
            return HEX_FORMAT.formatHex(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            log.error("哈希算法不存在: {}", algorithm, e);
            throw new RuntimeException("哈希算法不存在: " + algorithm, e);
        } catch (java.io.IOException e) {
            log.error("读取输入流失败", e);
            throw new RuntimeException("读取输入流失败", e);
        }
    }

    // ========== 组合哈希方法 ==========

    /**
     * 计算组合短哈希
     *
     * @param length 哈希长度
     * @param parts 字符串部分
     * @return 组合短哈希
     */
    public static String combinedShortHash(int length, String... parts) {
        String combined = combineParts(parts);
        return sha256Short(combined, length);
    }

    /**
     * 计算组合哈希（多个字符串的哈希）
     *
     * @param parts 字符串部分
     * @return 组合哈希
     */
    public static String combinedHash(String... parts) {
        String combined = combineParts(parts);
        return hash(combined);
    }

    /**
     * 组合多个部分
     */
    private static String combineParts(String... parts) {
        StringBuilder combined = new StringBuilder();
        for (String part : parts) {
            combined.append(part).append("|");
        }
        return combined.toString();
    }

    // ========== 碰撞概率计算方法 ==========

    /**
     * 计算短哈希的碰撞概率
     *
     * @param hashLength 哈希长度（字符数）
     * @param itemCount 项目数量
     * @return 碰撞概率（百分比）
     */
    public static double calculateCollisionProbability(int hashLength, long itemCount) {
        if (hashLength <= 0 || itemCount <= 0) {
            return 0.0;
        }

        // 哈希空间大小（16进制，每个字符4位）
        double hashSpace = Math.pow(16, hashLength);

        // 使用生日悖论公式计算碰撞概率
        // P ≈ 1 - e^(-k(k-1)/(2N))
        double k = itemCount;
        double N = hashSpace;

        double exponent = -k * (k - 1) / (2 * N);
        double probability = 1 - Math.exp(exponent);

        return probability * 100; // 转换为百分比
    }

    /**
     * 推荐安全的短哈希长度
     *
     * @param itemCount 预计的项目数量
     * @param maxProbability 最大允许碰撞概率（百分比）
     * @return 推荐的哈希长度
     */
    public static int recommendSafeHashLength(long itemCount, double maxProbability) {
        if (itemCount <= 0 || maxProbability <= 0) {
            return DEFAULT_SHORT_HASH_LENGTH;
        }

        for (int length = 4; length <= 32; length++) {
            double probability = calculateCollisionProbability(length, itemCount);
            if (probability < maxProbability) {
                return length;
            }
        }

        return 32; // 默认返回最大长度
    }

    // ========== 性能测试方法 ==========

    /**
     * 测试短哈希性能
     *
     * @param input 测试输入
     * @param iterations 迭代次数
     */
    public static void performanceTestShortHash(String input, int iterations) {
        log.info("开始短哈希性能测试，输入长度: {}，迭代次数: {}", input.length(), iterations);

        int[] lengths = {4, 6, 8, 10, 12, 16};

        for (int length : lengths) {
            try {
                long startTime = System.nanoTime();

                for (int i = 0; i < iterations; i++) {
                    sha256Short(input, length);
                }

                long endTime = System.nanoTime();
                double costMs = (endTime - startTime) / 1_000_000.0;

                log.info("短哈希长度: {}，{}次耗时: {}ms，平均: {}ms/次",
                        length, iterations, String.format("%.2f", costMs),
                        String.format("%.4f", costMs / iterations));

            } catch (Exception e) {
                log.warn("短哈希长度 {} 测试失败: {}", length, e.getMessage());
            }
        }

        log.info("短哈希性能测试完成");
    }

    // ========== 工具方法 ==========

    /**
     * 检查哈希算法是否可用
     */
    public static boolean isAlgorithmAvailable(String algorithm) {
        try {
            MessageDigest.getInstance(algorithm);
            return true;
        } catch (NoSuchAlgorithmException e) {
            return false;
        }
    }

    /**
     * 获取所有可用的哈希算法
     */
    public static java.util.List<String> getAvailableAlgorithms() {
        java.util.List<String> algorithms = new java.util.ArrayList<>();
        String[] testAlgorithms = {ALGORITHM_MD5, ALGORITHM_SHA1, ALGORITHM_SHA256,
                ALGORITHM_SHA512, ALGORITHM_SHA3_256, ALGORITHM_SHA3_512};

        for (String algorithm : testAlgorithms) {
            if (isAlgorithmAvailable(algorithm)) {
                algorithms.add(algorithm);
            }
        }

        return algorithms;
    }

    /**
     * 十六进制字符串转字节数组
     */
    public static byte[] hexToBytes(String hex) {
        return HEX_FORMAT.parseHex(hex);
    }

    /**
     * 字节数组转十六进制字符串
     */
    public static String bytesToHex(byte[] bytes) {
        return HEX_FORMAT.formatHex(bytes);
    }

    public static void main(String[] args) {
        // 1. 基本使用
        String content = "Hello, World!";

        // 生成默认长度的短哈希（8位）
        String shortHash1 = HashUtils.sha256Short(content);
        System.out.println("8位短哈希: " + shortHash1); // 例如: "a591a6d7"

        // 生成指定长度的短哈希
        String shortHash2 = HashUtils.sha256Short(content, 6);
        System.out.println("6位短哈希: " + shortHash2); // 例如: "a591a6"

        // 2. 带盐值的短哈希
        String salt = "random_salt";
        String saltedShortHash = HashUtils.sha256ShortWithSalt(content, salt, 8);
        System.out.println("带盐值的8位短哈希: " + saltedShortHash);

        // 3. 一致性哈希（用于分片）
        String userId = "user123";
        int shardId = HashUtils.calculateShardId(userId, 8);
        System.out.println("用户 " + userId + " 的分片ID: " + shardId);

        // 4. 验证短哈希
        boolean isValid = HashUtils.verifyShortHash(content, shortHash1, 8);
        System.out.println("短哈希验证结果: " + isValid);

        // 5. 碰撞概率计算
        long itemCount = 1000000L; // 100万个项目
        int hashLength = 8;
        double probability = HashUtils.calculateCollisionProbability(hashLength, itemCount);
        System.out.println(String.format("8位短哈希，100万项目的碰撞概率: %.6f%%", probability));

        // 6. 推荐安全哈希长度
        int recommendedLength = HashUtils.recommendSafeHashLength(itemCount, 0.01); // 0.01%碰撞概率
        System.out.println("推荐的安全哈希长度: " + recommendedLength);

        // 7. 组合短哈希
        String combinedShortHash = HashUtils.combinedShortHash(8, "part1", "part2", "part3");
        System.out.println("组合短哈希: " + combinedShortHash);
    }

    // 在文件标识中使用
    public String generateFileId(byte[] fileContent) {
        // 生成文件哈希
        String fullHash = HashUtils.sha256(fileContent);

        // 取前12位作为文件ID
        return HashUtils.sha256Short(fullHash, 12);
    }

    // 在分布式锁中使用
    public String generateLockKey(String resource, String owner) {
        // 生成资源标识的短哈希
        String resourceHash = HashUtils.sha256Short(resource, 8);

        // 组合成锁键
        return String.format("lock:%s:%s", resourceHash, owner);
    }
}