/**
 * Alipay.com Inc.
 * Copyright (c) 2004-2019 All Rights Reserved.
 */
package cn.iocoder.yudao.module.antchain.service.deposit;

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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 * 密钥托管模式，存证场景示例
 * 参考文档： https://antchain.antgroup.com/docs/11/428418
 */
public interface DepositFlowforkmsService {

    /**
     * 存证操作流
     * 该示例将完整的从 异步数据上链存证->根据交易Hash查询交易内容->根据交易Hash查询交易回执->根据订单ID查询交易内容->根据订单ID查询交易回执  全链路场景来进行演示
     *
     */
    public void runFlow();

    /**
     * 数据上链存证, 异步
     */
    public String deposit(String orderId) throws Exception;

    /**
     * 数据上链存证, 同步(文档api不存在)
     */
    public String depositSyn() throws Exception;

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
}