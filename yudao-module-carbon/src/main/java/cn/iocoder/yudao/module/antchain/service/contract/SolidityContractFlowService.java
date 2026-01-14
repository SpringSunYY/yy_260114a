/**
 * Alipay.com Inc.
 * Copyright (c) 2004-2019 All Rights Reserved.
 */
package cn.iocoder.yudao.module.antchain.service.contract;

import org.springframework.stereotype.Service;

/**
 * 密钥非托管模式，Solidity合约相关场景操作流，示例代码
 * 参考文档： https://antchain.antgroup.com/docs/11/428417
 */
@Service
public interface SolidityContractFlowService {

    /**
     * Solidity异步操作流
     * 该示例将完整的从 异步部署合约->异步合约调用->查询交易回执->异步更新合约->异步合约调用->查询交易回执  全链路场景来进行演示
     * @param contractName 合约名称
     *
     * @throws Exception
     */
    void runFlow(String contractName) throws Exception;

    /**
     * 非托管模式-异步部署合约
     *
     * @throws Exception
     */
    void deploySolidityContract(String contractName) throws Exception;

    /**
     * 非托管模式-异步更新合约
     *
     * @throws Exception
     */
    void updateSolidityContract(String contractName) throws Exception;

    /**
     * 非托管模式-调用合约，异步
     *
     * @return
     * @throws Exception
     */
    String callSolidityContract(String contractName) throws Exception;

    /**
     * 可靠上链
     * 服务端签名
     *
     * @return
     */
    String callSolidityContractData();

    /**
     * 可靠上链，通过MQ通知交易状态
     * 客户端签名
     *
     * @return
     */
    String callSolidityContractTx();
}