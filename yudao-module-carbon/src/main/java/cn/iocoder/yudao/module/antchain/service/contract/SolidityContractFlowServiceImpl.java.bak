/**
 * Alipay.com Inc.
 * Copyright (c) 2004-2019 All Rights Reserved.
 */
package cn.iocoder.yudao.module.antchain.service.contract;

import cn.iocoder.yudao.module.antchain.service.query.QueryChainDataFlowService;
import cn.iocoder.yudao.module.antchain.util.BaseUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alipay.mychain.sdk.api.utils.Utils;
import com.alipay.mychain.sdk.common.VMTypeEnum;
import com.alipay.mychain.sdk.utils.ByteUtils;
import com.antfinancial.mychain.baas.tool.restclient.RestClient;
import com.antfinancial.mychain.baas.tool.restclient.RestClientProperties;
import com.antfinancial.mychain.baas.tool.restclient.chain.CallContractService;
import com.antfinancial.mychain.baas.tool.restclient.chain.ChainContractInvokeOptions;
import com.antfinancial.mychain.baas.tool.restclient.model.CallContractRequestWithSignature;
import com.antfinancial.mychain.baas.tool.restclient.model.ClientParam;
import com.antfinancial.mychain.baas.tool.restclient.model.Method;
import com.antfinancial.mychain.baas.tool.restclient.response.BaseResp;
import com.antfinancial.mychain.rest.model.ReceiptDecoration;
import com.antfinancial.mychain.rest.v2.request.ApplicationReqInfo;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;

/**
 * 密钥非托管模式，Solidity合约相关场景操作流，示例代码
 * 参考文档： https://antchain.antgroup.com/docs/11/428417
 */
@Service
public class SolidityContractFlowServiceImpl implements SolidityContractFlowService {

    @Autowired
    private CallContractService callContractService;

    @Autowired
    private RestClient restClient;

    @Autowired
    private RestClientProperties restClientProperties;

    @Autowired
    private QueryChainDataFlowService queryChainDataFlowService;

    /**
     * Solidity异步操作流
     * 该示例将完整的从 异步部署合约->异步合约调用->查询交易回执->异步更新合约->异步合约调用->查询交易回执  全链路场景来进行演示
     * @param contractName 合约名称
     *
     * @throws Exception
     */
    public void runFlow(String contractName) throws Exception {
        // 异步部署合约
        deploySolidityContract(contractName);
        Thread.sleep(500);
        // 异步合约调用
        String hash = callSolidityContract(contractName);
        Thread.sleep(500);
        //查询交易回执
        queryChainDataFlowService.queryTransactionReceipt(hash);

        // 异步更新合约
        updateSolidityContract(contractName);
        Thread.sleep(500);
        // 异步合约调用
        String updateHash = callSolidityContract(contractName);
        Thread.sleep(500);
        // 查询交易回执
        queryChainDataFlowService.queryTransactionReceipt(updateHash);
    }

    /**
     * 非托管模式-异步部署合约
     *
     * @throws Exception
     */
    public void deploySolidityContract(String contractName) throws Exception {
        if (StringUtils.isBlank(contractName)) {
            //自定义合同名称
            contractName = BaseUtils.SOLIDITY_CONTRACT_NAME;
        }

        String path = SolidityContractFlowServiceImpl.class.getClassLoader().getResource("contract.txt").getPath();
        byte[] contractCode = FileUtils.readFileToByteArray(new File(path));
        String hexString = new String(contractCode);
        contractCode = ByteUtils.hexStringToBytes(hexString);
        // 创建部署合约签名交易
        ClientParam clientParam = restClient.createDeployContractTransaction(
                // 部署合约的账户名
                restClientProperties.getDefaultAccount(),
                // 合约名字(用于生成合约地址)
                contractName,
                // 合约编译后代码
                contractCode,
                // 合约类型,如：VMTypeEnum.EVM、VMTypeEnum.WASM
                VMTypeEnum.EVM,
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
        System.out.println("[Solidity合约异步部署] 结果Code: " + resp.getCode() + ", data is: " + resp.getData() + ", contractName is: " + contractName);
    }

    /**
     * 非托管模式-异步更新合约
     *
     * @throws Exception
     */
    public void updateSolidityContract(String contractName) throws Exception {
        if (StringUtils.isBlank(contractName)) {
            //自定义合同名称
            contractName = BaseUtils.SOLIDITY_CONTRACT_NAME;
        }
        String path = SolidityContractFlowServiceImpl.class.getClassLoader().getResource("contract.txt").getPath();
        byte[] contractCode = FileUtils.readFileToByteArray(new File(path));
        String hexString = new String(contractCode);
        contractCode = ByteUtils.hexStringToBytes(hexString);
        // 创建部署合约签名交易
        ClientParam clientParam = restClient.createUpdateContractTransaction(
                // 部署合约的账户名
                restClientProperties.getDefaultAccount(),
                // 合约名字(用于生成合约地址)
                contractName,
                // 合约编译后代码
                contractCode,
                // 合约类型,如：VMTypeEnum.EVM、VMTypeEnum.WASM
                VMTypeEnum.EVM,
                // 最多允许消耗Gas,针对开放联盟链，请设置；非开放联盟链，设置为0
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
        System.out.println("[Solidity合约异步更新] 结果Code: " + resp.getCode() + ", data is: " + resp.getData() + ", contractName is: " + contractName);
    }

    /**
     * 非托管模式-调用合约，异步
     *
     * @return
     * @throws Exception
     */
    public String callSolidityContract(String contractName) throws Exception {
        if (StringUtils.isBlank(contractName)) {
            //自定义合同名称
            contractName = BaseUtils.SOLIDITY_CONTRACT_NAME;
        }
        JSONArray jsonArray = new JSONArray();
        jsonArray.add(Utils.getIdentityByName("test002"));
        // 创建调用合约签名交易
        ClientParam clientParam = restClient.createCallContractTransaction(
                // 调用合约的账户名
                restClientProperties.getDefaultAccount(),
                // 合约名称，用于生成合约地址
                contractName,
                // 输出结果参数类型，非托管模式未进行解析，可以传入null即可
                null,
                // 合约方法签名，如: add(int64,int64)
                "Query(identity)",
                // 合约调用参数，json字符串格式，如: [123,1]
                jsonArray.toJSONString(),
                false,
                null,
                // 最多允许消耗Gas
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
                Method.CALLCONTRACT);
        System.out.println("[Solidity合约异步调用] 结果Code: " + resp.getCode() + ", data is: " + resp.getData() + ", contractName is: " + contractName + ", hash is: " + clientParam.getHash());
        return clientParam.getHash();
    }

    /**
     * 可靠上链
     * 服务端签名
     *
     * @return
     */
    public String callSolidityContractData() {
        ReceiptDecoration receiptDecoration = null;
        try {
            ApplicationReqInfo applicationReqInfo = BaseUtils.getReqInfo();
            ChainContractInvokeOptions options = ChainContractInvokeOptions.builder().contractName(BaseUtils.SOLIDITY_CONTRACT_NAME).method("Issue").inputParamTypeListJson("[\"identity\",\"uint256\"]").inputParamListJson(BaseUtils.getInputString()).outTypeListJson(null).isLocalTransaction(false).gas(0L).build();

            receiptDecoration = callContractService.solidityContract(options, applicationReqInfo);
            if (null == receiptDecoration) {
                System.out.println("[callSolidityContractData-default-account] " + applicationReqInfo.getOrderId() + " fail:" + receiptDecoration == null ? null : receiptDecoration.getCode());
                return null;
            }

            System.out.println("[callSolidityContractData] success, hash is: " + receiptDecoration.getHash());
            return receiptDecoration.getHash();
        } catch (Throwable e) {
            System.out.println("[callSolidityContractData-default-account] exception:" + e.getMessage());
            return null;
        }
    }

    /**
     * 可靠上链，通过MQ通知交易状态
     * 客户端签名
     *
     * @return
     */
    public String callSolidityContractTx() {
        ReceiptDecoration receiptDecoration = null;
        try {
            ApplicationReqInfo applicationReqInfo = BaseUtils.getReqInfo();
            ClientParam clientParam = restClient.createCallContractTransaction(restClientProperties.getDefaultAccount(), BaseUtils.SOLIDITY_CONTRACT_NAME, null, "Issue(identity,uint256)", BaseUtils.getInputString(), false, null, 0L, applicationReqInfo.getTraceId(), BaseUtils.GROUPID);

            CallContractRequestWithSignature callContractRequestWithSignature = JSON.parseObject(clientParam.getSignData(), CallContractRequestWithSignature.class);
            receiptDecoration = callContractService.solidityContractTx(restClientProperties.getBizid(), callContractRequestWithSignature.getCallContractRaw(), applicationReqInfo);
            if (null == receiptDecoration) {
                System.out.println("[callSolidityContractTx-default-account] " + applicationReqInfo.getOrderId() + " fail:" + receiptDecoration == null ? null : receiptDecoration.getCode());
                return null;
            }

            System.out.println("[callSolidityContractTx] success, hash is: " + clientParam.getHash());
            return receiptDecoration.getHash();
        } catch (Throwable e) {
            System.out.println("[callSolidityContractTx-default-account] exception:" + e.getMessage());
            return null;
        }
    }
}