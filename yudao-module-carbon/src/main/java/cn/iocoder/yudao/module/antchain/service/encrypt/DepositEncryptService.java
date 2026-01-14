package cn.iocoder.yudao.module.antchain.service.encrypt;

public interface DepositEncryptService {

    /**
     * 加密存证内容
     */
    String encrypt(String content);

    /**
     * 解密存证内容
     */
    String decrypt(String encryptedContent);

    /**
     * 计算内容哈希（用于验证）
     */
    String calculateHash(String content);

}
