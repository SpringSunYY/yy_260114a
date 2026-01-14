package cn.iocoder.yudao.module.antchain.util;


import cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo.DepositRespVO;
import cn.iocoder.yudao.module.antchain.dal.dataobject.deposit.AntchainDepositRecordDO;
import cn.iocoder.yudao.module.antchain.enums.AntchainDepositEnums;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 存证对象转换器
 */
@Mapper
public interface DepositConvert {

    DepositConvert INSTANCE = Mappers.getMapper(DepositConvert.class);

    /**
     * DO 转 RespVO
     */
    default DepositRespVO convert(AntchainDepositRecordDO bean) {
        if (bean == null) {
            return null;
        }

        DepositRespVO respVO = new DepositRespVO();
        respVO.setId(bean.getId());
        respVO.setBizType(bean.getBizType());
        respVO.setBizId(bean.getBizId());
        respVO.setBizNo(bean.getBizNo());
        respVO.setOrderId(bean.getOrderId());
        respVO.setTxHash(bean.getTxHash());
        respVO.setChainId(bean.getChainId());
        respVO.setAccount(bean.getAccount());
        respVO.setContentHash(bean.getContentHash());
        respVO.setFilePath(bean.getFileKey());
        respVO.setFileHash(bean.getFileHash());

        // 状态转换
        respVO.setDepositStatus(bean.getDepositStatus());
        respVO.setDepositStatusName(AntchainDepositEnums.DepositStatus.getNameByCode(bean.getDepositStatus()));
        respVO.setVerifyStatus(bean.getVerifyStatus());
        respVO.setVerifyStatusName(AntchainDepositEnums.VerifyStatus.getNameByCode(bean.getVerifyStatus()));

        // 链上信息
        respVO.setBlockNumber(bean.getBlockNumber());
        respVO.setBlockTime(bean.getBlockTime());
        respVO.setGasUsed(bean.getGasUsed());
        respVO.setResultCode(bean.getResultCode());
        respVO.setResultCodeDesc(getResultCodeDesc(bean.getResultCode()));
        respVO.setTxFinish(bean.getTxFinish());
        respVO.setTxSuccess(bean.getTxSuccess());
        respVO.setTxErrorMsg(bean.getTxErrorMsg());

        // 时间信息
        respVO.setDepositTime(bean.getDepositTime());
        respVO.setChainTime(bean.getChainTime());
        respVO.setVerifyTime(bean.getVerifyTime());

        // 其他信息
        respVO.setMetadata(bean.getMetadata());
        respVO.setCreateBy(bean.getCreator());
        respVO.setCreateTime(bean.getCreateTime());
        respVO.setUpdateTime(bean.getUpdateTime());

        // 计算耗时
        if (bean.getDepositTime() != null && bean.getChainTime() != null) {
            long costTime = java.time.Duration.between(bean.getDepositTime(), bean.getChainTime()).toMillis();
            respVO.setCostTime(costTime);
        }

        // 判断操作权限
        respVO.setCanVerify(canVerify(bean));
        respVO.setCanRedeposit(canRedeposit(bean));

        return respVO;
    }

    /**
     * DO 列表转 RespVO 列表
     */
    List<DepositRespVO> convertList(List<AntchainDepositRecordDO> list);

    /**
     * 获取结果码描述
     */
    private String getResultCodeDesc(Integer resultCode) {
        if (resultCode == null) {
            return "未知";
        }

        switch (resultCode) {
            case 0: return "成功";
            case 104: return "处理中";
            case 1: return "失败";
            case 105: return "超时";
            default: return "未知(" + resultCode + ")";
        }
    }

    /**
     * 判断是否可以验证
     */
    private boolean canVerify(AntchainDepositRecordDO record) {
        if (record == null) {
            return false;
        }

        // 只有存证成功且未验证或验证失败的记录可以验证
        return AntchainDepositEnums.DepositStatus.SUCCESS.getCode().equals(record.getDepositStatus()) &&
                (AntchainDepositEnums.VerifyStatus.NOT_VERIFIED.getCode().equals(record.getVerifyStatus()) ||
                        AntchainDepositEnums.VerifyStatus.VERIFIED_FAILED.getCode().equals(record.getVerifyStatus()));
    }

    /**
     * 判断是否可以重新存证
     */
    private boolean canRedeposit(AntchainDepositRecordDO record) {
        if (record == null) {
            return false;
        }

        // 只有存证失败的记录可以重新存证
        return AntchainDepositEnums.DepositStatus.FAILED.getCode().equals(record.getDepositStatus()) ||
                AntchainDepositEnums.DepositStatus.TIMEOUT.getCode().equals(record.getDepositStatus());
    }
}
