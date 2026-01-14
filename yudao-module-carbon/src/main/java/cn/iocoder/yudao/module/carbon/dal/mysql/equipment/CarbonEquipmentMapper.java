package cn.iocoder.yudao.module.carbon.dal.mysql.equipment;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.carbon.dal.dataobject.equipment.CarbonEquipmentDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.carbon.controller.admin.equipment.vo.*;

/**
 * 设备信息 Mapper
 *
 * @author 陈虎
 */
@Mapper
public interface CarbonEquipmentMapper extends BaseMapperX<CarbonEquipmentDO> {

    default PageResult<CarbonEquipmentDO> selectPage(CarbonEquipmentPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarbonEquipmentDO>()
                .eqIfPresent(CarbonEquipmentDO::getEnterpriseId, reqVO.getEnterpriseId())
                .eqIfPresent(CarbonEquipmentDO::getEnterpriseCode, reqVO.getEnterpriseCode())
                .eqIfPresent(CarbonEquipmentDO::getWorkshopId, reqVO.getWorkshopId())
                .eqIfPresent(CarbonEquipmentDO::getWorkshopCode, reqVO.getWorkshopCode())
                .eqIfPresent(CarbonEquipmentDO::getEquipmentCode, reqVO.getEquipmentCode())
                .likeIfPresent(CarbonEquipmentDO::getEquipmentName, reqVO.getEquipmentName())
                .eqIfPresent(CarbonEquipmentDO::getEquipmentType, reqVO.getEquipmentType())
                .eqIfPresent(CarbonEquipmentDO::getIsKeyEquipment, reqVO.getIsKeyEquipment())
                .eqIfPresent(CarbonEquipmentDO::getStatus, reqVO.getStatus())
                .eqIfPresent(CarbonEquipmentDO::getSpecifications, reqVO.getSpecifications())
                .eqIfPresent(CarbonEquipmentDO::getManufacturer, reqVO.getManufacturer())
                .eqIfPresent(CarbonEquipmentDO::getModel, reqVO.getModel())
                .eqIfPresent(CarbonEquipmentDO::getPower, reqVO.getPower())
                .betweenIfPresent(CarbonEquipmentDO::getInstallDate, reqVO.getInstallDate())
                .betweenIfPresent(CarbonEquipmentDO::getCommissionDate, reqVO.getCommissionDate())
                .betweenIfPresent(CarbonEquipmentDO::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(CarbonEquipmentDO::getCommissionDate, reqVO.getCommissionDate())
                .eqIfPresent(CarbonEquipmentDO::getAnnualRunningHours, reqVO.getAnnualRunningHours())
                .eqIfPresent(CarbonEquipmentDO::getCarbonEmissionFactor, reqVO.getCarbonEmissionFactor())
                .eqIfPresent(CarbonEquipmentDO::getDataSource, reqVO.getDataSource())
                .eqIfPresent(CarbonEquipmentDO::getBlockHash, reqVO.getBlockHash())
                .eqIfPresent(CarbonEquipmentDO::getChainStatus, reqVO.getChainStatus())
                .eqIfPresent(CarbonEquipmentDO::getChainTransactionId, reqVO.getChainTransactionId())
                .betweenIfPresent(CarbonEquipmentDO::getChainTime, reqVO.getChainTime())
                .orderByDesc(CarbonEquipmentDO::getId));
    }

}