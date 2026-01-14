/**
 * Alipay.com Inc.
 * Copyright (c) 2004-2019 All Rights Reserved.
 */
package cn.iocoder.yudao.module.antchain.service.deposit;

/**
 * 密钥非托管模式，存证场景示例
 * 参考文档： https://antchain.antgroup.com/docs/11/428417
 */

public interface DepositFlowService {

    /**
     * 存证操作流
     * 该示例将完整的从 异步数据上链存证->查询交易内容->查询交易回执内容  全链路场景来进行演示
     *
     * @throws Exception
     */
    public void runFlow() throws Exception;

    /**
     * 非托管模式-数据上链存证(异步)
     */
    public String deposit() throws Exception;


    /**
     * 可靠上链场景，通过MQ通知交易状态，服务端签名
     *
     * @return
     * @throws Exception
     */
    public String depositData();

    /**
     * 可靠上链场景，通过MQ通知交易状态，服务端签名，指定带扣账户
     *
     * @return
     * @throws Exception
     */
    public String depositDataWithOption();

    /**
     * 可靠上链场景，通过MQ通知交易状态，客户端签名
     *
     * @return
     * @throws Exception
     */
    public String depositTx();
}