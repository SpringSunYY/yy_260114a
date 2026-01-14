/**
 * Alipay.com Inc.
 * Copyright (c) 2004-2019 All Rights Reserved.
 */
package cn.iocoder.yudao.module.antchain.service.contract;

import cn.iocoder.yudao.module.antchain.service.query.QueryChainDataFlowService;
import cn.iocoder.yudao.module.antchain.util.BaseUtils;
import com.alibaba.fastjson.JSON;
import com.alipay.mychain.sdk.common.VMTypeEnum;
import com.alipay.mychain.sdk.utils.IOUtil;
import com.antfinancial.mychain.baas.tool.restclient.RestClient;
import com.antfinancial.mychain.baas.tool.restclient.RestClientProperties;
import com.antfinancial.mychain.baas.tool.restclient.chain.CallContractService;
import com.antfinancial.mychain.baas.tool.restclient.chain.ChainContractInvokeOptions;
import com.antfinancial.mychain.baas.tool.restclient.model.CallWasmContractRequestWithSignature;
import com.antfinancial.mychain.baas.tool.restclient.model.ClientParam;
import com.antfinancial.mychain.baas.tool.restclient.model.Method;
import com.antfinancial.mychain.baas.tool.restclient.response.BaseResp;
import com.antfinancial.mychain.rest.model.ReceiptDecoration;
import com.antfinancial.mychain.rest.v2.request.ApplicationReqInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 密钥非托管模式，Wasm合约相关场景操作流，示例代码
 * 参考文档： https://antchain.antgroup.com/docs/11/428417
 */
@Service
public class WasmContractFlowServiceImpl implements WasmContractFlowService {

    @Autowired
    private CallContractService callContractService;
    @Autowired
    private RestClient restClient;

    @Autowired
    private RestClientProperties restClientProperties;

    @Autowired
    private QueryChainDataFlowService queryChainDataFlowService;

    /**
     * Wasm异步操作流
     * 该示例将完整的从 异步部署合约->异步合约调用->查询交易回执->异步更新合约->异步合约调用->查询交易回执->重试同步查询交易回执  全链路场景来进行演示
     *
     * @param contractName 合约名称
     * @throws Exception
     */
    public void runFlow(String contractName) throws Exception {
        //异步部署合约
        deployWasmContract(contractName);
        Thread.sleep(500);
        //异步合约调用
        String hash = callWasmContract(contractName);
        Thread.sleep(500L);
        //查询交易回执
        queryChainDataFlowService.queryTransactionReceipt(hash);

        //异步异步更新合约
        updateWasmContract(contractName);
        Thread.sleep(500);
        //异步合约调用
        String updateHash = callWasmContract(contractName);
        Thread.sleep(500L);
        //查询交易回执
        queryChainDataFlowService.queryTransactionReceipt(updateHash);
        //（重试）同步查询交易回执
        queryChainDataFlowService.multipleQueryReceipt(updateHash);
    }

    /**
     * 非托管模式-异步部署合约
     * 注意：wasm合约无需进行hex解码
     *
     * @param contractName 合约名称
     * @throws Exception
     */
    public void deployWasmContract(String contractName) throws Exception {
        if (StringUtils.isBlank(contractName)) {
            //自定义合同名称
            contractName = BaseUtils.WASM_CONTRACT_NAME;
        }
        byte[] contractCode = IOUtil.inputStreamToByte(WasmContractFlowServiceImpl.class.getClassLoader().getResourceAsStream("show_content.wasc"));

        // 创建部署合约签名交易
        ClientParam clientParam = restClient.createDeployContractTransaction(
                // 部署合约的账户名
                restClientProperties.getDefaultAccount(),
                // 合约名字(用于生成合约地址)
                contractName,
                // 合约编译后代码，wasm合约无需进行hex解码
                contractCode,
                // 合约类型,如：VMTypeEnum.EVM、VMTypeEnum.WASM
                VMTypeEnum.WASM,
                // 最多允许消耗Gas,针对开放联盟链，请设置，且需要足够合约执行消耗，否则会失败；非开放联盟链，设置为0
                0L,
                // 私钥信息，针对Tee链的，如果是隐私交易，请设置，非隐私交易或者不是Tee链，设置为null
                null);

        // 发送合约部署请求
        BaseResp resp = restClient.chainCall(
                // 交易Hash
                clientParam.getHash(),
                //链ID，若未设置：使用客户端默认配置
                restClientProperties.getBizid(),
                // 签名后交易内容
                clientParam.getSignData(),
                // 方法名称
                Method.DEPLOYCONTRACT);
        System.out.println("[Wasm合约异步部署] 结果Code: " + resp.getCode() + ", data is: " + resp.getData() + ", contractName is: " + contractName + ", hash is: " + clientParam.getHash());
    }

    /**
     * 非托管模式-异步更新合约
     * 注意：wasm合约无需进行hex解码
     *
     * @param contractName 合约名称
     * @throws Exception
     */
    public void updateWasmContract(String contractName) throws Exception {
        if (StringUtils.isBlank(contractName)) {
            //自定义合同名称
            contractName = BaseUtils.WASM_CONTRACT_NAME;
        }
        byte[] contractCode = IOUtil.inputStreamToByte(WasmContractFlowServiceImpl.class.getClassLoader().getResourceAsStream("show_content.wasc"));

        // 创建部署合约签名交易
        ClientParam clientParam = restClient.createUpdateContractTransaction(
                // 部署合约的账户名
                restClientProperties.getDefaultAccount(),
                // 合约名字(用于生成合约地址)
                contractName,
                // 合约编译后代码，wasm合约无需进行hex解码
                contractCode,
                // 合约类型,如：VMTypeEnum.EVM、VMTypeEnum.WASM
                VMTypeEnum.WASM,
                // 最多允许消耗Gas,针对开放联盟链，请设置，且需要足够合约执行消耗，否则会失败；非开放联盟链，设置为0
                0L,
                // 私钥信息，针对Tee链的，如果是隐私交易，请设置，非隐私交易或者不是Tee链，设置为null
                null);

        // 发送合约部署请求
        BaseResp resp = restClient.chainCall(
                // 交易Hash
                clientParam.getHash(),
                //链ID，若未设置：使用客户端默认配置
                restClientProperties.getBizid(),
                // 签名后交易内容
                clientParam.getSignData(),
                // 方法名称
                Method.UPDATECONTRACT);
        System.out.println("[Wasm合约异步更新] 结果Code: " + resp.getCode() + ", data is: " + resp.getData() + ", contractName is: " + contractName + ", hash is: " + clientParam.getHash());
    }

    /**
     * 非托管模式-调用wasm合约，异步
     *
     * @return
     * @throws Exception
     */
    public String callWasmContract(String contractName) throws Exception {
        if (StringUtils.isBlank(contractName)) {
            //自定义合同名称
            contractName = BaseUtils.WASM_CONTRACT_NAME;
        }
        // 创建调用合约签名交易，如果是隐私交易，调用方法：restClient.createCallWasmContractTransactionEncrypt
        ClientParam clientParam = restClient.createCallWasmContractTransaction(
                // 调用合约的账户名
                restClientProperties.getDefaultAccount(),
                // 合约名称，用于生成合约地址
                contractName,
                // 输出结果解析方式，非托管模式下未使用，可以传入null
                "[\"string\"]",
                //合约方法签名
                // 注意：1.中间不要带空格
                //  2.只写参数类型,不要带参数名 如:QueryContent(uint256 a,uint256 b)  则需要写为：QueryContent(uint256,uint256)
                //  3.参数类型填写争取  请不要填写如int  需要填写完整uint
                "QueryContent(string)",
                // 合约调用参数，json字符串格式，如: [123,1]，如果没有返回值，设置为："[]"
                BaseUtils.getWasmInputString(),
                false,
                null,
                // 最多允许消耗Gas,针对开放联盟链，请设置，且需要足够合约执行消耗，否则会失败；非开放联盟链，设置为0
                0L);

        // 发送合约调用请求
        BaseResp resp = restClient.chainCall(
                // 交易Hash
                clientParam.getHash(),
                //链ID，若未设置：使用客户端默认配置
                restClientProperties.getBizid(),
                // 签名后交易内容
                clientParam.getSignData(),
                // 调用的方法
                Method.CALLWASMCONTRACT);
        System.out.println("[Wasm合约异步调用] 结果Code: " + resp.getCode() + ", data is: " + resp.getData() + ", contractName is: " + contractName + ", hash is: " + clientParam.getHash());
        return clientParam.getHash();
    }

    /**
     * 可靠上链，通过MQ通知交易状态
     * 服务端签名
     *
     * @return
     */
    public String callWasmContractData() {
        ReceiptDecoration receiptDecoration = null;
        try {
            ApplicationReqInfo applicationReqInfo = BaseUtils.getReqInfo();
            ChainContractInvokeOptions options = ChainContractInvokeOptions.builder().contractName(BaseUtils.WASM_CONTRACT_NAME).method("QueryContent").inputParamTypeListJson("[\"string\"]").inputParamListJson(BaseUtils.getWasmInputString()).outTypeListJson("[\"string\"]").isLocalTransaction(false).gas(0L).build();

            receiptDecoration = callContractService.wasmContract(options, applicationReqInfo);
            if (null == receiptDecoration) {
                System.out.println("[callWasmContractData-default-account] " + applicationReqInfo.getOrderId() + " fail:" + receiptDecoration == null ? null : receiptDecoration.getCode());
                return null;
            }

            return receiptDecoration.getHash();
        } catch (Throwable e) {
            System.out.println("[callWasmContractData-default-account] exception:" + e.getMessage());
        }

        return null;
    }

    /**
     * 可靠上链，通过MQ通知交易状态
     * 客户端签名
     *
     * @return
     */
    public String callWasmContractTx() {
        ReceiptDecoration receiptDecoration = null;
        try {
            ApplicationReqInfo applicationReqInfo = BaseUtils.getReqInfo();
            ClientParam clientParam = restClient.createCallWasmContractTransaction(restClientProperties.getDefaultAccount(), BaseUtils.WASM_CONTRACT_NAME, "[\"string\"]", "QueryContent(string)", BaseUtils.getWasmInputString(), true, null, 0L, applicationReqInfo.getTraceId(), BaseUtils.GROUPID);

            CallWasmContractRequestWithSignature callWasmContractRequestWithSignature = JSON.parseObject(clientParam.getSignData(), CallWasmContractRequestWithSignature.class);
            receiptDecoration = callContractService.wasmContractTx(restClientProperties.getBizid(), callWasmContractRequestWithSignature.getCallWasmContractRaw(), applicationReqInfo);
            if (null == receiptDecoration) {
                System.out.println("[callWasmContractTx-default-account] " + applicationReqInfo.getOrderId() + " fail:" + receiptDecoration == null ? null : receiptDecoration.getCode());
                return null;
            }

            return receiptDecoration.getHash();
        } catch (Throwable e) {
            System.out.println("[callWasmContractTx-default-account] exception:" + e.getMessage());
        }

        return null;
    }
}