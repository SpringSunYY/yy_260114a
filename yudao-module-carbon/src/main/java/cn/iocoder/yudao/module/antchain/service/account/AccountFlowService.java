package cn.iocoder.yudao.module.antchain.service.account;

import com.alipay.mychain.sdk.domain.account.Account;

/**
 * 账户管理相关示例代码。
 */

public interface AccountFlowService {

    /**
     * 创建KMS托管密钥的区块链账户
     * @param accountName 创建新账户的账户名称，如果为空，示例会自动创建一个账户名称。
     * @param accountKmsId 创建新账户的账户kmsId，如果为空，则会自动生成一个kmsId。
     */
    String createKmsAccountByTenant(String accountName, String accountKmsId);

    /**
     * 查询指定名称的区块链账户
     * @param accountName 账户名称
     */
    Account queryChainAccount(String accountName);
}