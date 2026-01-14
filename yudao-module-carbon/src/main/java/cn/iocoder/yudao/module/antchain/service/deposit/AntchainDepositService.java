/**
 * Alipay.com Inc.
 * Copyright (c) 2004-2019 All Rights Reserved.
 */
package cn.iocoder.yudao.module.antchain.service.deposit;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo.*;
import cn.iocoder.yudao.module.antchain.dal.dataobject.deposit.AntchainDepositRecordDO;

import java.util.List;

/**
 * 存证服务接口
 */
public interface AntchainDepositService {

    /**
     * 创建存证记录
     */
    Long createDeposit(DepositCreateReqVO createReqVO);

    /**
     * 执行存证上链
     */
    void executeDeposit(Long id);

    void test(String  hash);

    /**
     * 查询存证记录
     */
    // AntchainDepositRecordDO getDepositRecord(Long id);

    /**
     * 根据业务ID查询
     */
    // AntchainDepositRecordDO getDepositByBizId(String bizType, String bizId);

    /**
     * 查询存证列表
     */
    //PageResult<AntchainDepositRecordDO> getDepositPage(DepositPageReqVO pageReqVO);

    /**
     * 验证存证内容
     */
    //boolean verifyDeposit(Long id, String originalContent);

    /**
     * 查询链上状态
     */
    //void syncChainStatus(Long id);

    /**
     * 批量同步状态
     */
    //void batchSyncStatus(List<Long> ids);

    /**
     * 获取存证统计
     */
    //DepositStatRespVO getDepositStatistics(DepositStatReqVO reqVO);
}