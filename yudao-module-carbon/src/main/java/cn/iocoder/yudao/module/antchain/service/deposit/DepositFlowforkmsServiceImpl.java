/**
 * Alipay.com Inc.
 * Copyright (c) 2004-2019 All Rights Reserved.
 */
package cn.iocoder.yudao.module.antchain.service.deposit;

import cn.iocoder.yudao.module.antchain.service.query.QueryChainDataFlowService;
import cn.iocoder.yudao.module.antchain.service.query.QueryChainDataFlowforkmsService;
import cn.iocoder.yudao.module.antchain.util.BaseUtils;
import com.antfinancial.mychain.baas.tool.restclient.RestClient;
import com.antfinancial.mychain.baas.tool.restclient.RestClientProperties;
import com.antfinancial.mychain.baas.tool.restclient.chain.ChainInvokeOptions;
import com.antfinancial.mychain.baas.tool.restclient.chain.DepositService;
import com.antfinancial.mychain.baas.tool.restclient.model.CallRestBizParam;
import com.antfinancial.mychain.baas.tool.restclient.model.Method;
import com.antfinancial.mychain.baas.tool.restclient.response.BaseResp;
import com.antfinancial.mychain.rest.enums.KeyManageTypeEnum;
import com.antfinancial.mychain.rest.model.ReceiptDecoration;
import com.antfinancial.mychain.rest.v2.request.ApplicationReqInfo;
import com.antfinancial.mychain.rest.v2.request.TxSigningAccount;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;


/**
 * 密钥托管模式，存证场景示例
 * 参考文档： https://antchain.antgroup.com/docs/11/428418
 */
@Service
@Validated
@Slf4j
public class DepositFlowforkmsServiceImpl implements DepositFlowforkmsService {

    @Autowired
    private DepositService depositService;

    @Autowired
    private RestClient restClient;


    @Autowired
    private RestClientProperties restClientProperties;
    @Autowired
    private QueryChainDataFlowforkmsService queryChainDataFlowforkmsService;


    /**
     * 存证操作流
     * 该示例将完整的从 异步数据上链存证->根据交易Hash查询交易内容->根据交易Hash查询交易回执->根据订单ID查询交易内容->根据订单ID查询交易回执  全链路场景来进行演示
     *
     * @throws Exception
     */
    public void runFlow() {
        try{
            String orderId = BaseUtils.createOrderId();
            // 发起存证
            String hash = deposit(orderId);

            if (hash != null && !hash.contains("account config invalid")) {
                log.info("存证成功，hash: {}", hash);
            } else {
                log.error("存证失败，请检查账户配置");
            }

            //根据交易Hash查询交易回执内容
            queryChainDataFlowforkmsService.queryReceipt(hash);
            //根据交易Hash查询交易内容
            queryChainDataFlowforkmsService.queryTransaction(hash);
            //根据订单ID查询交易回执
            queryChainDataFlowforkmsService.queryReceiptBiz(orderId);
            //根据订单ID查询交易
            queryChainDataFlowforkmsService.queryTransactionBiz(orderId);
        } catch (Exception e) {
            log.error("系统异常",  e);

        }
    }

    /**
     * 数据上链存证, 异步
     */
    public String deposit(String orderId) throws Exception {
        //存证内容
        String data = "Deposit data at " + System.currentTimeMillis();
        log.info("链id:{}, 账户名:{}, 租户id:{}, 创建账户时使用的mykmsKeyId:{}, 存证内容:{}",restClientProperties.getBizid(),restClientProperties.getAccount(),restClientProperties.getTenantid(),restClientProperties.getKmsId(),data);
        CallRestBizParam callRestBizParam = CallRestBizParam.builder()
                .method(Method.DEPOSIT)
                //业务方的唯一性请求标识，用于重试去重。该参数有唯一性校验，当请求参数发生变化或接口发生变化时，需确保每次传入的值唯一，否则会引起调用失败。
                .orderId(orderId)
                //链id
                .bizid(restClientProperties.getBizid())
                //账户名
                .account(restClientProperties.getAccount())
                //租户id
                .tenantid(restClientProperties.getTenantid())
                //创建账户时使用的mykmsKeyId
                .mykmsKeyId(restClientProperties.getKmsId())
                //存证内容
                .content(data)
                //最多允许消耗Gas,针对开放联盟链，请设置，且需要足够合约执行消耗，否则会失败；非开放联盟链，设置为0
                //gas参数根据交易复杂度进行调整。越复杂需要越多，当前5W能满足，如果存证内容需改变，请相应修改gas参数
                .gas(50000L)
                .build();
        //发起存证
        BaseResp resp = restClient.chainCallForBiz(callRestBizParam);
        System.out.println("[异步上链存证] Code: " + resp.getCode() + ", data is: " + resp.getData());
        return resp.getData();
    }

    /**
     * 数据上链存证, 同步(文档api不存在)
     */
    public String depositSyn() throws Exception {
        //存证内容
        String data = "Test depositSyn data at " + System.currentTimeMillis();
        String orderId = "order_" + System.currentTimeMillis();
        CallRestBizParam callRestBizParam = CallRestBizParam.builder()
                .orderId(orderId)
                .bizid(restClientProperties.getBizid())
                .account(restClientProperties.getAccount())
                .content(data)
                .mykmsKeyId(restClientProperties.getKmsId())
                .method(Method.DEPOSITWITHADMIN)
                .tenantid(restClientProperties.getTenantid())
                //最多允许消耗Gas,针对开放联盟链，请设置，且需要足够合约执行消耗，否则会失败；非开放联盟链，设置为0
                .gas(50000L)
                .build();
        //发起存证
        BaseResp baseResp = restClient.chainCallForBiz(callRestBizParam);
        System.out.println("[depositSyn-存证数据] Hash: " + baseResp.getData() + "Result: " + baseResp);
        return baseResp.getData();
    }

    /**
     * 可靠上链场景，通过MQ通知交易状态，服务端签名
     *
     * @return
     * @throws Exception
     */
    public String depositData() {
        String data = "Test deposit data at " + System.currentTimeMillis();
        ReceiptDecoration receiptDecoration = null;
        try {
            ApplicationReqInfo applicationReqInfo = BaseUtils.getReqInfo();
            receiptDecoration = depositService.deposit(data, applicationReqInfo);
            if (null == receiptDecoration) {
                System.out.println("[deposit-new] " + applicationReqInfo.getOrderId() + " fail:" + receiptDecoration == null ? null : receiptDecoration.getCode());
                return null;
            }

            return receiptDecoration.getHash();
        } catch (Throwable e) {
            System.out.println("[DepositFlowforkms-new] exception:" + e.getMessage());
            return null;
        }
    }

    /**
     * 可靠上链场景，通过MQ通知交易状态，服务端签名，指定带扣账户
     *
     * @return
     * @throws Exception
     */
    public String depositDataWithOption() {
        String data = "Test deposit-option data at " + System.currentTimeMillis();
        ReceiptDecoration receiptDecoration = null;
        try {
            TxSigningAccount signAccount = new TxSigningAccount();
            signAccount.setAccount(restClientProperties.getAccount());
            signAccount.setKmType(KeyManageTypeEnum.KMS.name());
            signAccount.setKeyId(restClientProperties.getKmsId());
            ChainInvokeOptions options = ChainInvokeOptions.builder().signAccount(signAccount).bizId(restClientProperties.getBizid()).build();
            ApplicationReqInfo applicationReqInfo = BaseUtils.getReqInfo();
            receiptDecoration = depositService.deposit(data, applicationReqInfo, options);
            if (null == receiptDecoration) {
                System.out.println("[DepositFlowforkms-options-new] " + applicationReqInfo.getOrderId() + " fail:" + receiptDecoration == null ? null : receiptDecoration.getCode());
                return null;
            }

            return receiptDecoration.getHash();
        } catch (Throwable e) {
            System.out.println("[DepositFlowforkms-options-new] exception:" + e.getMessage());
            return null;
        }
    }
}