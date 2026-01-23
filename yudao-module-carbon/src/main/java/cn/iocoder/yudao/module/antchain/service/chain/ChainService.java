package cn.iocoder.yudao.module.antchain.service.chain;

import cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo.DepositCreateReqVO;
import cn.iocoder.yudao.module.antchain.dal.dataobject.deposit.AntchainDepositRecordDO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.deposit.DepositRecordDO;
import com.antfinancial.mychain.baas.tool.restclient.model.ReceiptDecoration;
import com.antfinancial.mychain.baas.tool.restclient.response.ReplyTransaction;

/**
 * 上链服务接口20260119
 */
public interface ChainService {


    /**
     * 保存存证记录
     *
     * @param createReqVO 20260119
     * @return Long 存证记录ID
     */
    Long createDeposit(DepositCreateReqVO createReqVO);

    /**
     * 执行存证操作
     *
     * @param id 存证记录ID
     * @return 存证结果
     */
    String executeDeposit(Long id);


    /**
     * 根据交易Hash查询存证记录
     * @param hash
     *
     * @return DepositRecordDO
     */
    DepositRecordDO queryByChain(String hash);

    /**
     * 根据交易Hash查询存证记录
     * @param hash
     *
     * @return DepositRecordDO
     */
    void queryChainInfo(String hash);

    /**
     * 根据交易Hash查询交易内容
     * @param hash
     *
     * @return DepositRecordDO
     */
    DepositRecordDO queryTransaction(String hash);

    /**
     * 根据交易Hash查询交易回执内容
     *
     * @param hash 交易 hash
     */
    DepositRecordDO queryReceipt(String hash);
}