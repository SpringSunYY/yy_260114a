/**
 * Alipay.com Inc.
 * Copyright (c) 2004-2019 All Rights Reserved.
 */
package cn.iocoder.yudao.module.antchain.service.contract;

import cn.iocoder.yudao.module.antchain.service.query.QueryChainDataFlowforkmsService;
import cn.iocoder.yudao.module.antchain.util.BaseUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.mychain.sdk.common.VMTypeEnum;
import com.alipay.mychain.sdk.utils.IOUtil;
import com.antfinancial.mychain.baas.tool.restclient.RestClient;
import com.antfinancial.mychain.baas.tool.restclient.RestClientProperties;
import com.antfinancial.mychain.baas.tool.restclient.chain.CallContractService;
import com.antfinancial.mychain.baas.tool.restclient.chain.ChainContractInvokeOptions;
import com.antfinancial.mychain.baas.tool.restclient.model.CallRestBizParam;
import com.antfinancial.mychain.baas.tool.restclient.model.Method;
import com.antfinancial.mychain.baas.tool.restclient.response.BaseResp;
import com.antfinancial.mychain.rest.model.ReceiptDecoration;
import com.antfinancial.mychain.rest.v2.request.ApplicationReqInfo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.LinkedList;
import java.util.List;

/**
 * 密钥托管模式，Wasm合约相关场景操作流，示例代码提供
 * 参考文档： https://antchain.antgroup.com/docs/11/428418
 */
@Service
@Validated
@Slf4j
public class WasmContractFlowforkmsServiceImpl implements WasmContractFlowforkmsService {

    @Autowired
    private CallContractService callContractService;
    @Autowired
    private RestClient restClient;

    @Autowired
    private RestClientProperties restClientProperties;

    @Autowired
    private QueryChainDataFlowforkmsService queryChainDataFlowforkmsService;

    /**
     * Wasm异步操作流
     * 该示例将完整的从 异步部署合约->异步合约调用->查询交易回执->异步更新合约->异步合约调用->查询交易回执  全链路场景来进行演示
     *
     * @throws Exception
     */
    public void asyncRunFlow(String contractName) {
        try {
            //异步部署合约
            deployWasmContractAsync(contractName);
            Thread.sleep(500L);
            //合约调用（异步）
            String hash = callWasmContractAsync(contractName);
            Thread.sleep(500L);
            //查询回执
            queryChainDataFlowforkmsService.queryReceipt(hash);

            //合约升级（异步）
            updateWASMContractAsync(contractName);
            Thread.sleep(500L);
            //合约调用（异步）
            String updateHash = callWasmContractAsync(contractName);
            Thread.sleep(500L);
            //查询回执
            queryChainDataFlowforkmsService.queryReceipt(updateHash);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Wasm同步操作流
     * 该示例将完整的从 同步部署合约->同步合约调用->查询交易回执->同步更新合约->同步合约调用->查询交易回执  全链路场景来进行演示
     *
     * @throws Exception
     */
    public void synRunFlow(String contractName) {
        try {

            //同步部署合约
            deployWasmContract(contractName);
            Thread.sleep(500L);
            //合约调用（同步）
            String hash = callWasmContractSyn(contractName);
            Thread.sleep(500L);
            //查询回执
            queryChainDataFlowforkmsService.queryReceipt(hash);

            //合约升级（同步）
            updateWASMContractSyn(contractName);
            Thread.sleep(500L);
            //合约调用（同步）
            String updateHash = callWasmContractSyn(contractName);
            Thread.sleep(500L);
            //查询回执
            queryChainDataFlowforkmsService.queryReceipt(updateHash);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * KMS签名同步部署WASM合约（同步）
     * 注意： 合约代码无需进行hex解码，但是需要Base64编码后进行传输
     *
     * @throws Exception
     */
    public void deployWasmContract(String contractName) {
        try {
            if (StringUtils.isBlank(contractName)) {
                //自定义合同名称
                contractName = BaseUtils.WASM_CONTRACT_NAME_KMS;
            }
            byte[] contractCode = IOUtil.inputStreamToByte(WasmContractFlowService.class.getClassLoader().getResourceAsStream("show_content.wasc"));
            CallRestBizParam callRestBizParam = CallRestBizParam.builder()
                    //方法名称
                    .method(Method.DEPLOYWASMCONTRACT)
                    //业务方的唯一性请求标识
                    .orderId(BaseUtils.createOrderId())
                    //链id
                    .bizid(restClientProperties.getBizid())
                    //账户名
                    .account(restClientProperties.getAccount())
                    //租户id
                    .tenantid(restClientProperties.getTenantid())
                    //合约名
                    .contractName(contractName)
                    //wasc文件的二进制数据经Base64编码后的字符串
                    .contractCode(Base64.encodeBase64String(contractCode))
                    //创建账户时使用的mykmsKeyId
                    .mykmsKeyId(restClientProperties.getKmsId())
                    //部署带构造方法合约，合约初始化方法签名，可以为null
                    .methodSignature(null)
                    //合约初始化参数，可以为null
                    .inputParamListStr(null)
                    //最多允许消耗Gas,针对开放联盟链，请设置，且需要足够合约执行消耗，否则会失败；非开放联盟链，设置为0
                    .gas(0L)
                    //是否使用Gas代扣。
                    .withGasHold(false)
                    //代扣账户名
                    .gasAccount(null)
                    //使用tee链时候，指定加密密钥，后续调用合约、查询交易、查询回执的时候也要填上对应的密钥
                    //.secretKey("mySecretKey")
                    //使用tee链部署隐私存证管理合约时需要设置此参数
                    //.useConfidentialDeposit(true)
                    .build();
            BaseResp resp = restClient.chainCallForBiz(callRestBizParam);
            // code == 200，为成功
            System.out.println("[Wasm合约同步部署] 结果Code: " + resp.getCode() + ", data is: " + resp.getData() + ", orderId is: " + callRestBizParam.getOrderId() + ", contractName is: " + contractName);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * KMS签名异步部署WASM合约（异步）
     *
     * @throws Exception
     */
    public void deployWasmContractAsync(String contractName) {
        try {
            if (StringUtils.isBlank(contractName)) {
                //自定义合同名称
                contractName = BaseUtils.WASM_CONTRACT_NAME_KMS;
            }
            byte[] contractCode = IOUtil.inputStreamToByte(WasmContractFlowService.class.getClassLoader().getResourceAsStream("show_content.wasc"));
            CallRestBizParam callRestBizParam = CallRestBizParam.builder()
                    //方法名称
                    .method(Method.DEPLOYWASMCONTRACTASYNC)
                    //业务方的唯一性请求标识
                    .orderId(BaseUtils.createOrderId())
                    //链id
                    .bizid(restClientProperties.getBizid())
                    //账户名
                    .account(restClientProperties.getAccount())
                    //租户id
                    .tenantid(restClientProperties.getTenantid())
                    //合约名
                    .contractName(contractName)
                    //wasc文件的二进制数据经Base64编码后的字符串
                    .contractCode(Base64.encodeBase64String(contractCode))
                    //创建账户时使用的mykmsKeyId
                    .mykmsKeyId(restClientProperties.getKmsId())
                    //部署带构造方法合约，合约初始化方法签名，可以为null
                    .methodSignature(null)
                    //合约初始化参数，可以为null
                    .inputParamListStr(null)
                    //最多允许消耗Gas,针对开放联盟链，请设置，且需要足够合约执行消耗，否则会失败；非开放联盟链，设置为0
                    .gas(0L)
                    //是否使用Gas代扣。
                    .withGasHold(false)
                    //代扣账户名
                    .gasAccount(null)
                    //使用tee链时候，指定加密密钥，后续调用合约、查询交易、查询回执的时候也要填上对应的密钥
                    //.secretKey("mySecretKey")
                    //使用tee链部署隐私存证管理合约时需要设置此参数
                    //.useConfidentialDeposit(true)
                    .build();
            BaseResp resp = restClient.chainCallForBiz(callRestBizParam);
            // code == 200，为成功
            System.out.println("[Wasm合约异步部署] 结果Code: " + resp.getCode() + ", data is: " + resp.getData() + ", orderId is: " + callRestBizParam.getOrderId() + ", contractName is: " + contractName);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 调用WASM合约（同步）
     *
     * @return
     * @throws Exception
     */
    public String callWasmContractSyn(String contractName) {
        try {
            if (StringUtils.isBlank(contractName)) {
                //自定义合同名称
                contractName = BaseUtils.WASM_CONTRACT_NAME_KMS;
            }
            CallRestBizParam callRestBizParam = CallRestBizParam.builder()
                    //方法名
                    .method(Method.CALLWASMCONTRACT)
                    //业务方的唯一性请求标识
                    .orderId(BaseUtils.createOrderId())
                    //链id
                    .bizid(restClientProperties.getBizid())
                    //账户名
                    .account(restClientProperties.getAccount())
                    //租户id
                    .tenantid(restClientProperties.getTenantid())
                    //合约名
                    .contractName(contractName)
                    //创建账户时使用的mykmsKeyId
                    .mykmsKeyId(restClientProperties.getKmsId())
                    //合约方法签名
                    // 注意：1.中间不要带空格
                    //  2.只写参数类型,不要带参数名 如:QueryContent(uint256 a,uint256 b)  则需要写为：QueryContent(uint256,uint256)
                    //  3.参数类型填写争取  请不要填写如int  需要填写完整uint
                    .methodSignature("QueryContent(string)")
                    // json串，方法的实参
                    .inputParamListStr(BaseUtils.getWasmInputString())
                    // json串，合约返回值类型，如果为空，请传入："[]"
                    .outTypes("[\"string\"]")
                    //最多允许消耗Gas,针对开放联盟链，请设置，且需要足够合约执行消耗，否则会失败；非开放联盟链，设置为0
                    .gas(0L)
                    //是否使用Gas代扣。
                    .withGasHold(false)
                    //代扣账户名
                    .gasAccount(null)
                    //使用tee链时候，指定交易的加密密钥，后续查询交易、查询回执的时候也要填上对应的密钥，否则无法解密结果
                    //.secretKey("mySecretKey")
                    //是否是本地交易模式（本地交易不消耗Gas，但会做Gas检查）
                    //.isLocalTransaction(null)
                    .build();
            BaseResp resp = restClient.chainCallForBiz(callRestBizParam);
            // code == 200，为成功
            System.out.println("[Wasm合约同步调用] 结果Code: " + resp.getCode() + ", data is: " + resp.getData() + ", orderId is: " + callRestBizParam.getOrderId() + ", contractName is: " + contractName);
            if ("200".equals(resp.getCode())) {
                JSONObject jsonObject = JSON.parseObject(resp.getData());
                JSONObject transaction = jsonObject.getJSONObject("transaction");
                // 查询某账户的余额（本地）
                return transaction.getString("txHash");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    /**
     * 调用WASM合约(异步)
     *
     * @return
     * @throws Exception
     */
    public String callWasmContractAsync(String contractName) {
        try {
            if (StringUtils.isBlank(contractName)) {
                //自定义合同名称
                contractName = BaseUtils.WASM_CONTRACT_NAME_KMS;
            }
            List<Object> inputParams = new LinkedList<>();
            List<Object> strings = new LinkedList<>();
            strings.add("say");
            strings.add("hello world");
            inputParams.add(strings);
            List<String> outTypes = new LinkedList<>();
            outTypes.add("string[]");
            CallRestBizParam callRestBizParam = CallRestBizParam.builder()
                    //方法名
                    .method(Method.CALLWASMCONTRACTASYNC)
                    //业务方的唯一性请求标识
                    .orderId(BaseUtils.createOrderId())
                    //链id
                    .bizid(restClientProperties.getBizid())
                    //账户名
                    .account(restClientProperties.getAccount())
                    //租户id
                    .tenantid(restClientProperties.getTenantid())
                    //合约名
                    .contractName(contractName)
                    //创建账户时使用的mykmsKeyId
                    .mykmsKeyId(restClientProperties.getKmsId())
                    //合约方法签名
                    // 注意：1.中间不要带空格
                    //  2.只写参数类型,不要带参数名 如:QueryContent(uint256 a,uint256 b)  则需要写为：QueryContent(uint256,uint256)
                    //  3.参数类型填写争取  请不要填写如int  需要填写完整uint
                    .methodSignature("QueryContent(string)")
                    //json串，方法的实参
                    .inputParamListStr(BaseUtils.getWasmInputString())
                    //json串，返回参数类型列表，如果为空，请传入："[]"
                    .outTypes("[\"string\"]")
                    .gas(0L)
                    //是否使用Gas代扣。
                    .withGasHold(false)
                    //代扣账户名
                    .gasAccount(null)
                    //使用tee链时候，指定加密密钥，后续调用合约、查询交易、查询回执的时候也要填上对应的密钥
                    //.secretKey("mySecretKey")
                    //是否是本地交易模式（本地交易不消耗Gas，但会做Gas检查）
                    //.isLocalTransaction(null)
                    .build();
            BaseResp resp = restClient.bizChainCallWithReceipt(callRestBizParam);
            // code == 200，为成功
            System.out.println("[Wasm合约异步调用] 结果Code: " + resp.getCode() + ", data is: " + resp.getData() + ", orderId is: " + callRestBizParam.getOrderId() + ", contractName is: " + contractName);
            if ("200".equals(resp.getCode())) {
                JSONObject jsonObject = JSON.parseObject(resp.getData());
                return jsonObject.getString("hash");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    /**
     * 合约升级(同步)WASM
     *
     * @throws Exception
     */
    public void updateWASMContractSyn(String contractName) {
        try {

            if (StringUtils.isBlank(contractName)) {
                //自定义合同名称
                contractName = BaseUtils.WASM_CONTRACT_NAME_KMS;
            }
            byte[] contractCode = IOUtil.inputStreamToByte(WasmContractFlowService.class.getClassLoader().getResourceAsStream("show_content.wasc"));

            CallRestBizParam callRestBizParam = CallRestBizParam.builder()
                    //方法名
                    .method(Method.UPDATECONTRACTFORBIZ)
                    //业务方的唯一性请求标识
                    .orderId(BaseUtils.createOrderId())
                    //链id
                    .bizid(restClientProperties.getBizid())
                    //账户名
                    .account(restClientProperties.getAccount())
                    //租户id
                    .tenantid(restClientProperties.getTenantid())
                    //合约名
                    .contractName(contractName)
                    //wasc文件的二进制数据经Base64编码后的字符串
                    .contractCode(Base64.encodeBase64String(contractCode))
                    //创建账户时使用的mykmsKeyId
                    .mykmsKeyId(restClientProperties.getKmsId())
                    //合约类型
                    .vmTypeEnum(VMTypeEnum.WASM)
                    //部署带构造方法合约，合约初始化方法签名，可以为null
                    .methodSignature(null)
                    //合约初始化参数，可以为null
                    .inputParamListStr(null)
                    //是否使用Gas代扣。
                    .withGasHold(false)
                    //代扣账户名
                    .gasAccount(null)
                    //若区块链配置了Gas，务必设置该值，确保设置的Gas参数足够大，且执行创建的账户中有足够Gas，并且账户燃料要大于参数数值
                    .gas(0L)
                    //使用tee链时候，指定加密密钥，后续调用合约、查询交易、查询回执的时候也要填上对应的密钥
                    //.secretKey("mySecretKey")
                    //使用tee链部署隐私存证管理合约时需要设置此参数
                    //.useConfidentialDeposit(true)
                    .build();

            BaseResp resp = restClient.chainCallForBiz(callRestBizParam);
            // code == 200，为成功
            System.out.println("[Wasm合约同步升级] 结果Code: " + resp.getCode() + ", data is: " + resp.getData() + ", orderId is: " + callRestBizParam.getOrderId() + ", contractName is: " + contractName);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 合约升级(异步)WASM
     *
     * @throws Exception
     */
    public void updateWASMContractAsync(String contractName) {
        try {
            if (StringUtils.isBlank(contractName)) {
                //自定义合同名称
                contractName = BaseUtils.WASM_CONTRACT_NAME_KMS;
            }
            byte[] contractCode = IOUtil.inputStreamToByte(WasmContractFlowService.class.getClassLoader().getResourceAsStream("show_content.wasc"));

            CallRestBizParam callRestBizParam = CallRestBizParam.builder()
                    //方法名
                    .method(Method.UPDATECONTRACTFORBIZASYNC)
                    //业务方的唯一性请求标识
                    .orderId(BaseUtils.createOrderId())
                    //链id
                    .bizid(restClientProperties.getBizid())
                    //账户名
                    .account(restClientProperties.getAccount())
                    //租户id
                    .tenantid(restClientProperties.getTenantid())
                    //合约名
                    .contractName(contractName)
                    //wasc文件的二进制数据经Base64编码后的字符串
                    .contractCode(Base64.encodeBase64String(contractCode))
                    //创建账户时使用的mykmsKeyId
                    .mykmsKeyId(restClientProperties.getKmsId())
                    //合约类型
                    .vmTypeEnum(VMTypeEnum.WASM)
                    //部署带构造方法合约(需要使用密钥托管账户)，合约初始化方法签名，可以为null
                    .methodSignature(null)
                    //合约初始化参数，可以为null
                    .inputParamListStr(null)
                    //是否使用Gas代扣。
                    .withGasHold(false)
                    //代扣账户名
                    .gasAccount(null)
                    //若区块链配置了Gas，务必设置该值，确保设置的Gas参数足够大，且执行创建的账户中有足够Gas，并且账户燃料要大于参数数值
                    .gas(0L)
                    //使用tee链时候，指定加密密钥，后续调用合约、查询交易、查询回执的时候也要填上对应的密钥
                    //.secretKey("mySecretKey")
                    //使用tee链部署隐私存证管理合约时需要设置此参数
                    //.useConfidentialDeposit(true)
                    .build();

            BaseResp resp = restClient.chainCallForBiz(callRestBizParam);
            // code == 200，为成功
            System.out.println("[Wasm合约异步升级] 结果Code: " + resp.getCode() + ", data is: " + resp.getData() + ", orderId is: " + callRestBizParam.getOrderId() + ", contractName is: " + contractName);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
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
            ChainContractInvokeOptions options = ChainContractInvokeOptions.builder().contractName(BaseUtils.WASM_CONTRACT_NAME_KMS).method("QueryContent").inputParamTypeListJson("[\"string\"]").inputParamListJson(BaseUtils.getWasmInputString()).outTypeListJson("[\"string\"]").isLocalTransaction(false).gas(0L).build();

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


}