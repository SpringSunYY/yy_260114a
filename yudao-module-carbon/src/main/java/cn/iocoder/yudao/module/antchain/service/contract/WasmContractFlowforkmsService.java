/**
 * Alipay.com Inc.
 * Copyright (c) 2004-2019 All Rights Reserved.
 */
package cn.iocoder.yudao.module.antchain.service.contract;

/**
 * 密钥托管模式，Wasm合约相关场景操作流，示例代码提供
 * 参考文档： https://antchain.antgroup.com/docs/11/428418
 */
public interface WasmContractFlowforkmsService {


    /**
     * Wasm异步操作流
     * 该示例将完整的从 异步部署合约->异步合约调用->查询交易回执->异步更新合约->异步合约调用->查询交易回执  全链路场景来进行演示
     *
     * @throws Exception
     */
    void asyncRunFlow(String contractName);

    /**
     * Wasm同步操作流
     * 该示例将完整的从 同步部署合约->同步合约调用->查询交易回执->同步更新合约->同步合约调用->查询交易回执  全链路场景来进行演示
     *
     * @throws Exception
     */
    void synRunFlow(String contractName);

    /**
     * KMS签名同步部署WASM合约（同步）
     * 注意： 合约代码无需进行hex解码，但是需要Base64编码后进行传输
     *
     * @throws Exception
     */
    void deployWasmContract(String contractName);

    /**
     * KMS签名异步部署WASM合约（异步）
     *
     * @throws Exception
     */
    void deployWasmContractAsync(String contractName);

    /**
     * 调用WASM合约（同步）
     *
     * @return
     * @throws Exception
     */
    String callWasmContractSyn(String contractName);

    /**
     * 调用WASM合约(异步)
     *
     * @return
     * @throws Exception
     */
    String callWasmContractAsync(String contractName);

    /**
     * 合约升级(同步)WASM
     *
     * @throws Exception
     */
    void updateWASMContractSyn(String contractName);

    /**
     * 合约升级(异步)WASM
     *
     * @throws Exception
     */
    void updateWASMContractAsync(String contractName);


    /**
     * 可靠上链，通过MQ通知交易状态
     * 服务端签名
     *
     * @return
     */
    String callWasmContractData();

}