/**
 * Alipay.com Inc.
 * Copyright (c) 2004-2019 All Rights Reserved.
 */
package cn.iocoder.yudao.module.antchain.service.contract;

/**
 * 密钥非托管模式，Wasm合约相关场景操作流，示例代码
 * 参考文档： https://antchain.antgroup.com/docs/11/428417
 */
public interface WasmContractFlowService {

    /**
     * Wasm异步操作流
     * 该示例将完整的从 异步部署合约->异步合约调用->查询交易回执->异步更新合约->异步合约调用->查询交易回执->重试同步查询交易回执  全链路场景来进行演示
     * @param contractName 合约名称
     * @throws Exception
     */
    void runFlow(String contractName) throws Exception;

    /**
     * 非托管模式-异步部署合约
     *  注意：wasm合约无需进行hex解码
     * @param contractName 合约名称
     *
     * @throws Exception
     */
    void deployWasmContract(String contractName) throws Exception;

    /**
     * 非托管模式-异步更新合约
     *  注意：wasm合约无需进行hex解码
     * @param contractName 合约名称
     * @throws Exception
     */
    void updateWasmContract(String contractName) throws Exception;

    /**
     * 非托管模式-调用wasm合约，异步
     *
     * @return
     * @throws Exception
     */
    String callWasmContract(String contractName) throws Exception;

    /**
     * 可靠上链，通过MQ通知交易状态
     * 服务端签名
     *
     * @return
     */
    String callWasmContractData() ;

    /**
     * 可靠上链，通过MQ通知交易状态
     * 客户端签名
     *
     * @return
     */
    String callWasmContractTx();
}