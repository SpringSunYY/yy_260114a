/**
 * Alipay.com Inc.
 * Copyright (c) 2004-2019 All Rights Reserved.
 */
package cn.iocoder.yudao.module.antchain.service.deposit;

import cn.iocoder.yudao.module.antchain.service.query.QueryChainDataFlowService;
import cn.iocoder.yudao.module.antchain.util.BaseUtils;
import com.alibaba.fastjson.JSON;
import com.antfinancial.mychain.baas.tool.restclient.RestClient;
import com.antfinancial.mychain.baas.tool.restclient.RestClientProperties;
import com.antfinancial.mychain.baas.tool.restclient.chain.ChainInvokeOptions;
import com.antfinancial.mychain.baas.tool.restclient.chain.DepositService;
import com.antfinancial.mychain.baas.tool.restclient.model.ClientParam;
import com.antfinancial.mychain.baas.tool.restclient.model.DepositWithSignature;
import com.antfinancial.mychain.baas.tool.restclient.model.Method;
import com.antfinancial.mychain.baas.tool.restclient.response.BaseResp;
import com.antfinancial.mychain.rest.enums.KeyManageTypeEnum;
import com.antfinancial.mychain.rest.model.ReceiptDecoration;
import com.antfinancial.mychain.rest.v2.request.ApplicationReqInfo;
import com.antfinancial.mychain.rest.v2.request.TxSigningAccount;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 密钥非托管模式，存证场景示例
 * 参考文档： https://antchain.antgroup.com/docs/11/428417
 */
@Service
public class DepositFlowServiceImpl implements DepositFlowService {
    @Autowired
    private DepositService depositService;

    @Autowired
    private RestClient restClient;

    @Autowired
    private RestClientProperties restClientProperties;

    @Autowired
    private QueryChainDataFlowService queryChainDataFlowService;

    /**
     * 存证操作流
     * 该示例将完整的从 异步数据上链存证->查询交易内容->查询交易回执内容  全链路场景来进行演示
     *
     * @throws Exception
     */
    public void runFlow() throws Exception {
        // 数据上链存证(异步)， 非同步接口有存证后需等待才能查到（同步接口见文档），因此此处演示查询之前的交易Hash
        String hash = deposit();
        Thread.sleep(500);
        //根据交易Hash查询交易回执内容
        queryChainDataFlowService.queryTransactionReceipt(hash);
        //根据交易Hash查询交易内容
        queryChainDataFlowService.queryTransaction(hash);
    }

    /**
     * 非托管模式-数据上链存证(异步)
     */
    public String deposit() throws Exception {
        String data = "Test deposit data at " + System.currentTimeMillis();
        // 创建存证签名交易
        ClientParam clientParam = restClient.createDepositTransaction(
                // 发起存证的链账户
                restClientProperties.getDefaultAccount(),
                // 存证数据内容
                data,
                // 最多允许消耗Gas,针对开放联盟链，请设置，且需要足够合约执行消耗，否则会失败；非开放联盟链，设置为0
                0L);

        // 发送存证请求
        BaseResp resp = restClient.chainCall(
                // 交易Hash
                clientParam.getHash(),
                //链ID，若未设置：使用客户端默认配置
                restClientProperties.getBizid(),
                // 签名后交易内容
                clientParam.getSignData(),
                // 方法名称
                Method.DEPOSIT);
        System.out.println("[异步上链存证] Code: " + resp.getCode() + ", data is: " + resp.getData()+ ", hash is: " + clientParam.getHash());
        return clientParam.getHash();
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
            System.out.println("[deposit-new] exception:" + e.getMessage());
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
            signAccount.setAccount(restClientProperties.getDefaultAccount());
            signAccount.setKmType(KeyManageTypeEnum.Local.name());
            ChainInvokeOptions options = ChainInvokeOptions.builder().signAccount(signAccount).bizId(restClientProperties.getBizid()).build();
            ApplicationReqInfo applicationReqInfo = BaseUtils.getReqInfo();
            receiptDecoration = depositService.deposit(data, applicationReqInfo, options);
            if (null == receiptDecoration) {
                System.out.println("[deposit-options-new] " + applicationReqInfo.getOrderId() + " fail:" + receiptDecoration == null ? null : receiptDecoration.getCode());
                return null;
            }
            return receiptDecoration.getHash();
        } catch (Throwable e) {
            System.out.println("[deposit-options-new] exception:" + e.getMessage());
            return null;
        }
    }

    /**
     * 可靠上链场景，通过MQ通知交易状态，客户端签名
     *
     * @return
     * @throws Exception
     */
    public String depositTx() {
        String data = "Test deposit-tx data at " + System.currentTimeMillis();
        ReceiptDecoration receiptDecoration = null;
        try {
            ApplicationReqInfo applicationReqInfo = BaseUtils.getReqInfo();
            ClientParam clientParam = restClient.createDepositTransaction(restClientProperties.getDefaultAccount(), data, 0L, applicationReqInfo.getTraceId(), BaseUtils.GROUPID);

            DepositWithSignature depositWithSignature = JSON.parseObject(clientParam.getSignData(), DepositWithSignature.class);
            receiptDecoration = depositService.depositTx(restClientProperties.getBizid(), depositWithSignature.getDepositRaw(), applicationReqInfo);
            if (null == receiptDecoration) {
                System.out.println("[deposit-tx-new] " + applicationReqInfo.getOrderId() + " fail:" + receiptDecoration == null ? null : receiptDecoration.getCode());
                return null;
            }

            return receiptDecoration.getHash();
        } catch (Throwable e) {
            System.out.println("[deposit-tx-new] exception:" + e.getMessage());
            return null;
        }
    }
}