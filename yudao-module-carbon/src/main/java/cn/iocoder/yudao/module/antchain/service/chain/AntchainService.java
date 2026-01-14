package cn.iocoder.yudao.module.antchain.service.chain;

import cn.iocoder.yudao.module.antchain.util.DepositResult;
import cn.iocoder.yudao.module.antchain.service.query.QueryResult;

/**
 * 蚂蚁链服务接口
 */
public interface AntchainService {

    // ========== 存证相关 ==========

    /**
     * 异步存证到蚂蚁链
     */
    DepositResult depositToChain(String content, String orderId);

    /**
     * 同步存证到蚂蚁链
     */
    DepositResult depositToChainSync(String content, String orderId);

    /**
     * 可靠存证（带重试机制）
     */
    DepositResult reliableDeposit(String content, String orderId);

    // ========== 查询相关 ==========

    /**
     * 根据交易哈希查询交易内容
     */
    QueryResult queryTransactionByHash(String txHash);

    /**
     * 根据交易哈希查询交易回执
     */
    QueryResult queryReceiptByHash(String txHash);

    /**
     * 根据订单ID查询交易内容
     */
    QueryResult queryTransactionByOrderId(String orderId);

    /**
     * 根据订单ID查询交易回执
     */
    QueryResult queryReceiptByOrderId(String orderId);

    /**
     * 查询区块信息
     */
    // QueryResult queryBlock(Long blockNumber);

    // ========== 账户相关 ==========

    /**
     * 查询账户余额
     */
    // QueryResult queryAccountBalance(String account);

    /**
     * 查询账户信息
     */
    // QueryResult queryAccountInfo(String account);

    // ========== 验证相关 ==========

    /**
     * 验证链上数据
     */
    boolean verifyOnChain(String txHash, String expectedContentHash);

    /**
     * 验证存证有效性
     */
    boolean verifyDepositValidity(String txHash, String orderId, String contentHash);

    // ========== 工具方法 ==========

    /**
     * 生成订单ID
     */
    String generateOrderId(String bizType);

    /**
     * 获取链状态
     */
    QueryResult getChainStatus();

    /**
     * 测试连接
     */
    boolean testConnection();

}