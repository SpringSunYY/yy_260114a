package cn.iocoder.yudao.module.carbon.dal.mysql.deposit;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.antchain.dal.dataobject.deposit.AntchainDepositRecordDO;
import cn.iocoder.yudao.module.carbon.controller.admin.deposit.vo.DepositRecordPageReqVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.deposit.DepositRecordDO;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.apache.ibatis.annotations.Mapper;

import javax.validation.Valid;

/**
 * 蚂蚁链存证记录 Mapper
 *
 * @author 陈虎
 */
@Mapper
public interface DepositRecordMapper extends BaseMapperX<DepositRecordDO> {

    default PageResult<DepositRecordDO> selectPage(DepositRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DepositRecordDO>()
                .eqIfPresent(DepositRecordDO::getBizType, reqVO.getBizType())
                .eqIfPresent(DepositRecordDO::getBizId, reqVO.getBizId())
                .eqIfPresent(DepositRecordDO::getBizNo, reqVO.getBizNo())
                .eqIfPresent(DepositRecordDO::getOrderId, reqVO.getOrderId())
                .eqIfPresent(DepositRecordDO::getTxHash, reqVO.getTxHash())
                .eqIfPresent(DepositRecordDO::getChainId, reqVO.getChainId())
                .eqIfPresent(DepositRecordDO::getAccount, reqVO.getAccount())
                .eqIfPresent(DepositRecordDO::getKmsId, reqVO.getKmsId())
                .eqIfPresent(DepositRecordDO::getDepositContent, reqVO.getDepositContent())
                .eqIfPresent(DepositRecordDO::getContentHash, reqVO.getContentHash())
                .eqIfPresent(DepositRecordDO::getFileKey, reqVO.getFileKey())
                .eqIfPresent(DepositRecordDO::getFileHash, reqVO.getFileHash())
                .eqIfPresent(DepositRecordDO::getDepositStatus, reqVO.getDepositStatus())
                .eqIfPresent(DepositRecordDO::getVerifyStatus, reqVO.getVerifyStatus())
                .eqIfPresent(DepositRecordDO::getBlockNumber, reqVO.getBlockNumber())
                .betweenIfPresent(DepositRecordDO::getBlockTime, reqVO.getBlockTime())
                .eqIfPresent(DepositRecordDO::getGasUsed, reqVO.getGasUsed())
                .eqIfPresent(DepositRecordDO::getResultCode, reqVO.getResultCode())
                .eqIfPresent(DepositRecordDO::getExecCode, reqVO.getExecCode())
                .eqIfPresent(DepositRecordDO::getTxFinish, reqVO.getTxFinish())
                .eqIfPresent(DepositRecordDO::getTxSuccess, reqVO.getTxSuccess())
                .eqIfPresent(DepositRecordDO::getTxErrorMsg, reqVO.getTxErrorMsg())
                .betweenIfPresent(DepositRecordDO::getDepositTime, reqVO.getDepositTime())
                .betweenIfPresent(DepositRecordDO::getChainTime, reqVO.getChainTime())
                .betweenIfPresent(DepositRecordDO::getVerifyTime, reqVO.getVerifyTime())
                .eqIfPresent(DepositRecordDO::getMetadata, reqVO.getMetadata())
                .betweenIfPresent(DepositRecordDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DepositRecordDO::getId));
    }


    /**
     * 根据订单ID查询
     */
    default DepositRecordDO selectByOrderId(String orderId) {
        return selectOne(DepositRecordDO::getOrderId, orderId);
    }

    /**
     * 根据交易哈希查询
     */
    default DepositRecordDO selectByHash(@Valid String hash) {
        return selectOne(DepositRecordDO::getTxHash, hash);
    }

    /**
     * 根据业务ID查询
     */
    default DepositRecordDO selectByBizId(String bizType, String bizId) {
        return selectOne(new LambdaQueryWrapper<DepositRecordDO>()
                .eq(DepositRecordDO::getBizType, bizType)
                .eq(DepositRecordDO::getBizId, bizId));
    }

}