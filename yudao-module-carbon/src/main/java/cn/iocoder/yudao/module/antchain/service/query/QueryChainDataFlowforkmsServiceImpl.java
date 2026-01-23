package cn.iocoder.yudao.module.antchain.service.query;

import cn.iocoder.yudao.module.system.service.dept.DeptService;
import com.alibaba.fastjson.JSON;
import com.alipay.mychain.sdk.common.VMTypeEnum;
import com.alipay.mychain.sdk.domain.transaction.LogEntry;
import com.alipay.mychain.sdk.vm.EVMOutput;
import com.alipay.mychain.sdk.vm.WASMOutput;
import com.antfinancial.mychain.baas.tool.restclient.RestClient;
import com.antfinancial.mychain.baas.tool.restclient.RestClientProperties;
import com.antfinancial.mychain.baas.tool.restclient.model.CallRestBizParam;
import com.antfinancial.mychain.baas.tool.restclient.model.Method;
import com.antfinancial.mychain.baas.tool.restclient.model.ReceiptDecoration;
import com.antfinancial.mychain.baas.tool.restclient.response.BaseResp;
import com.antfinancial.mychain.baas.tool.restclient.response.ReplyTransaction;
import com.antfinancial.mychain.baas.tool.restclient.response.TransactionDO;
import com.antfinancial.mychain.baas.tool.utils.ContractParameterUtils;
import com.antfinancial.mychain.baas.tool.utils.WasmParaUtils;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringUtils;
import org.bouncycastle.util.encoders.Hex;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static java.util.Arrays.asList;

/**
 * 密钥托管模式，查询链相关数据接口示例
 * 参考文档： https://antchain.antgroup.com/docs/11/428418
 */
@Service
@Validated
@Slf4j
public class QueryChainDataFlowforkmsServiceImpl implements QueryChainDataFlowforkmsService {

    @Autowired
    private RestClient restClient;

    @Autowired
    private RestClientProperties restClientProperties;

    private static final String QUERY_TRANSACTION_PREFIX = "[查询交易内容]";
    private static final String QUERY_RECEIPT_PREFIX = "[查询交易回执]";
    private static final String PARSE_OUTPUT_PREFIX = "[解析合约返回值]";

    /**
     * 根据交易Hash查询交易内容
     *
     * @param hash
     * @return
     */
    public ReplyTransaction queryTransaction(String hash) {
        ReplyTransaction transaction = new ReplyTransaction();
        try {
            CallRestBizParam callRestBizParam = CallRestBizParam.builder()
                    // 查询交易方法标识
                    .method(Method.QUERYTRANSACTION)
                    //链id
                    .bizid(restClientProperties.getBizid())
                    // 交易Hash，16进制编码字符串
                    .hash(hash)
                    // TEE链加密密钥
                    .secretKey(null)
                    .build();
            BaseResp resp = restClient.chainCallForBiz(callRestBizParam);
            log.info("[查询交易内容] Code: {}, data is: {}, hash is: {}", resp.getCode(), resp.getData(), hash);
            if (resp.isSuccess()) {
                // 解析返回的交易内容
                transaction = JSON.parseObject(resp.getData(), ReplyTransaction.class);
                TransactionDO transactionDO = transaction.getTransactionDO();
                log.info("[查询交易内容]， 结果: {}", new String(transactionDO.getData()));
            } else {
                log.error("[查询交易内容] Code: {}, data is: {}, hash is: {}", resp.getCode(), resp.getData(), hash);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    /**
     * 密钥托管模式-根据交易Hash查询交易回执内容
     *
     * @param hash
     */

    public ReceiptDecoration queryReceipt(String hash) {
        log.info("[查询交易回执] 开始查询, hash: {}", hash);

        if (StringUtils.isBlank(hash)) {
            log.warn("[查询交易回执] 参数校验失败: hash为空");
            return new ReceiptDecoration();
        }

        try {
            CallRestBizParam callRestBizParam = CallRestBizParam.builder()
                    .method(Method.QUERYRECEIPT)
                    .hash(hash.trim())
                    .bizid("")
                    .secretKey(null)
                    .build();

            BaseResp resp = restClient.chainCallForBiz(callRestBizParam);

            log.debug("[查询交易回执] 响应结果, code: {}, hash: {},data:{}", resp.getCode(), hash, resp.getData());

            if (resp.isSuccess() && StringUtils.isNotBlank(resp.getData())) {
                ReceiptDecoration receipt = JSON.parseObject(resp.getData(), ReceiptDecoration.class);
                log.info("[查询交易回执] 查询成功, hash: {},data:{}", hash, resp.getData());
                return receipt;
            } else {
                log.warn("[查询交易回执] 查询失败, code: {}, message: {}, hash: {}",
                        resp.getCode(), resp.getData(), hash);
                return new ReceiptDecoration();
            }

        } catch (JsonProcessingException e) {
            log.error("[查询交易回执] JSON解析失败, hash: {}, 错误: {}", hash, e.getMessage());
            return new ReceiptDecoration();
        } catch (Exception e) {
            log.error("[查询交易回执] 系统异常, hash: {}", hash, e);
            throw new RuntimeException("查询交易回执失败, hash: " + hash, e);
        }
    }

    /**
     * 密钥托管模式：根据订单ID查询交易
     */
    public ReplyTransaction queryTransactionBiz(String orderId) {
        if (StringUtils.isBlank(orderId)) {
            log.warn("{} 参数校验失败: orderId为空", QUERY_TRANSACTION_PREFIX);
            return null;
        }

        CallRestBizParam callRestBizParam = CallRestBizParam.builder()
                // 查询交易方法标识
                .method(Method.QUERYTRANSACTIONBIZ)
                // 业务方的唯一性请求标识
                .orderId(orderId)
                //租户ID
                .tenantid(restClientProperties.getTenantid())
                // 链ID，若未设置，使用客户端配置默认链
                .bizid(restClientProperties.getBizid())
                .build();
        try {
            BaseResp resp = restClient.chainCallForBiz(callRestBizParam);
            log.info("{} 交易数据内容: {}", QUERY_TRANSACTION_PREFIX, resp);
            if (resp.isSuccess()) {
                // 解析返回的交易内容
                ReplyTransaction transaction = JSON.parseObject(resp.getData(), ReplyTransaction.class);
                TransactionDO transactionDO = transaction.getTransactionDO();
                String data = new String(transactionDO.getData());
                log.info("{} 交易数据内容: {}", QUERY_TRANSACTION_PREFIX, data);
                return transaction;
            }
        } catch (Exception e) {
            log.error("{} 系统异常, orderId: {}", QUERY_TRANSACTION_PREFIX, orderId, e);
            return null;
        }
        return null;
    }

    /**
     * 密钥托管模式：根据订单ID查询交易回执
     *
     * @param orderId
     */
    public ReceiptDecoration queryReceiptBiz(String orderId) {
        if (StringUtils.isBlank(orderId)) {
            log.warn("{} 参数校验失败: orderId为空", QUERY_TRANSACTION_PREFIX);
            return null;
        }

        CallRestBizParam callRestBizParam = CallRestBizParam.builder()
                // 查询交易回执方法标识
                .method(Method.QUERYRECEIPTBIZ)
                // 业务方的唯一性请求标识
                .orderId(orderId)
                // 租户ID
                .tenantid(restClientProperties.getTenantid())
                // 链ID，若未设置，使用客户端配置默认链
                .bizid(restClientProperties.getBizid())
                // TEE链加密密钥
                .secretKey(null)
                .build();
        try {
            BaseResp resp = restClient.chainCallForBiz(callRestBizParam);
            log.info("[查询交易回执] Code:{} , data is: {}, orderId is:{}", resp.getCode(), resp.getData(), orderId);
            if (resp.isSuccess()) {
                // 解析返回的交易回执
                ReceiptDecoration receipt = JSON.parseObject(resp.getData(), ReceiptDecoration.class);
                log.info("{} 交易回执Hash: {}", QUERY_RECEIPT_PREFIX, receipt.getHash());
                return receipt;
            }

        } catch (Exception e) {
            log.error("{} 系统异常, orderId: {}", QUERY_RECEIPT_PREFIX, orderId, e);
            return null;
        }
        return null;
    }


    /**
     * 密钥托管模式-查询交易回执，并解析合约返回值内容。
     *
     * @param hash
     */
    public String receiptParseOutput(String hash) {
        if (StringUtils.isBlank(hash)) {
            log.warn("{} 解析合约返回值: hash", QUERY_TRANSACTION_PREFIX);
            return null;
        }

        //查询交易回执内容
        ReceiptDecoration receipt = queryReceipt(hash);

        if (receipt != null) {

            CallRestBizParam callRestBizParam = CallRestBizParam.builder()
                    // 解析合约返回参数方法标识
                    .method(Method.PARSEOUTPUT)
                    //业务方的唯一性请求标识，用于重试去重。该参数有唯一性校验，当请求参数发生变化或接口发生变化时，需确保每次传入的值唯一，否则会引起调用失败。
                    .orderId("order_" + System.currentTimeMillis())
                    // 链ID，若未设置，使用客户端配置默认链
                    .bizid(restClientProperties.getBizid())
                    // 租户ID
                    .tenantid(restClientProperties.getTenantid())
                    // 待解析密文// 解析返回的交易回执
                    .content(new String(receipt.getOutput()))
                    // EVM/WASM
                    .vmTypeEnum(VMTypeEnum.EVM)
                    // 如下方式填写返回值类型，[\”string\”]，合约返回值类型需自己根据合约修改
                    .abi("[\"uint256\"]")
                    .build();
            try {
                BaseResp resp = restClient.chainCallForBiz(callRestBizParam);
                log.info("[解析合约返回值] Code: " + resp.getCode() + ", data is: " + resp.getData() + ", hash is: " + hash);
                return resp.getData();
            } catch (Exception e) {
                log.error("{} 系统异常, orderId: {}", QUERY_RECEIPT_PREFIX, hash, e);
                return null;
            }

        }
        return null;
    }

    /**
     * 密钥托管模式-查询交易回执，解析合约logData--WASM解析
     *
     * @param hash
     */
    public List<Object> receiptParseLogDataWASM(String hash) {
        if (StringUtils.isBlank(hash)) {
            log.info("receiptParseLogDataWASM error, cause by hash is null!");
            return null;
        }
        //查询交易回执内容
        // 解析返回的交易回执
        ReceiptDecoration transaction = queryReceipt(hash);
        //解析合约logData
        for (LogEntry log : transaction.getLogs()) {
            if (log.getLogData().length > 0) {
                //传入回执中的logdata转换为WASMOutput
                WASMOutput logOutput = new WASMOutput(Hex.toHexString(log.getLogData()));
                //根据事件传入类型按顺序传值,如event test(string a,uint256 b); 则填写new String[]{"string","uint256"}
                return WasmParaUtils.getWasmReturnValues(logOutput, new String[]{"string"});

            }
        }
        return null;
    }

    /**
     * 密钥托管模式-查询交易回执，解析合约logData--EVM解析
     *
     * @param hash
     */
    public List<Object> receiptParseLogDataEVM(String hash) {
        if (StringUtils.isBlank(hash)) {
            System.out.println("receiptParseLogDataEVM error, cause by hash is null!");
            return null;
        }

        //查询交易回执内容
        // 解析返回的交易回执
        ReceiptDecoration transaction = queryReceipt(hash);
        //解析合约logData
        for (LogEntry log : transaction.getLogs()) {
            if (log.getLogData().length > 0) {
                //传入回执中的logdata转换为EVMoutput
                EVMOutput logOutput = new EVMOutput(Hex.toHexString(log.getLogData()));
                //根据事件传入类型按顺序传值,如event test(string a,uint256 b); 则填写asList("string","uint256")
                return ContractParameterUtils.getEVMOutput(logOutput, asList("string"));

            }
        }
        return null;
    }
}
