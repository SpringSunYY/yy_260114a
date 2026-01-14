package cn.iocoder.yudao.module.antchain.service.query;

import com.antfinancial.mychain.baas.tool.restclient.model.ReceiptDecoration;

/**
 * 密钥非托管模式，查询链相关数据接口示例
 * 参考文档： https://antchain.antgroup.com/docs/11/428417
 */
public interface QueryChainDataFlowService {

    /**
     * 非托管模式-根据交易Hash查询交易内容
     */
    public void queryTransaction(String hash) throws Exception;

    /**
     * 非托管模式-根据交易Hash查询交易回执内容
     */
    ReceiptDecoration queryTransactionReceipt(String hash) throws Exception;

    /**
     * 非托管模式-（重试）同步查询交易回执
     */
    public void multipleQueryReceipt(String hash) throws Exception;

    /**
     * 非托管模式-查询最新区块头信息
     */
    public String queryLastBlock() throws Exception;

    /**
     * 非托管模式-查询指定区块头信息
     */
    public void queryBlockHead(Long blockNumber) throws Exception;

    /**
     * 非托管模式-查询指定区块内容
     */
    public void queryBlockBody(Long blockNumber) throws Exception;

    /**
     * 通过交易Hash查询链上数据(文档api不存在)
     */
    public void queryTransactionFromBlockchain(String hash) throws Exception;

    /**
     * 非托管模式-查询区块块头信息列表
     */
    public void queryBlockHeaderInfos(Long blockNumber, String hash, String maxAmount, String reverse) throws Exception;
}
