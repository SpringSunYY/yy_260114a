package cn.iocoder.yudao.module.antchain.service.query;

import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.module.system.controller.admin.dept.vo.dept.DeptListReqVO;
import cn.iocoder.yudao.module.system.controller.admin.dept.vo.dept.DeptSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import com.antfinancial.mychain.baas.tool.restclient.model.ReceiptDecoration;
import com.antfinancial.mychain.baas.tool.restclient.response.ReplyTransaction;

import java.util.*;

/**
 * 部门 Service 接口
 *
 * @author 芋道源码
 */
public interface QueryChainDataFlowforkmsService {

    /**
     * 根据交易Hash查询交易内容
     *
     * @param hash
     * @return
     */
    ReplyTransaction queryTransaction(String hash);

    /**
     * 密钥托管模式-根据交易Hash查询交易回执内容
     *
     * @param hash
     */
    ReceiptDecoration queryReceipt(String hash);


    /**
     * 密钥托管模式：根据订单ID查询交易
     */
    ReplyTransaction queryTransactionBiz(String orderId);


    /**
     * 密钥托管模式：根据订单ID查询交易回执
     *
     * @param orderId
     */
    ReceiptDecoration queryReceiptBiz(String orderId);

    /**
     * 密钥托管模式-查询交易回执，并解析合约返回值内容。
     *
     * @param hash
     * @throws Exception
     */
    String receiptParseOutput(String hash);

    /**
     * 密钥托管模式-查询交易回执，解析合约logData--WASM解析
     *
     * @param hash
     */
    List<Object> receiptParseLogDataWASM(String hash);

    /**
     * 密钥托管模式-查询交易回执，解析合约logData--EVM解析
     *
     * @param hash
     */
    List<Object> receiptParseLogDataEVM(String hash);
}
