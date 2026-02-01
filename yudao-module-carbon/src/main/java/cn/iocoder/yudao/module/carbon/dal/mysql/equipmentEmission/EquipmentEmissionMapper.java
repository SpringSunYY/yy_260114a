package cn.iocoder.yudao.module.carbon.dal.mysql.equipmentEmission;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.carbon.dal.dataobject.equipmentEmission.EquipmentEmissionDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.carbon.controller.admin.equipmentEmission.vo.*;

/**
 * 设备碳排放数据 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface EquipmentEmissionMapper extends BaseMapperX<EquipmentEmissionDO> {

    default PageResult<EquipmentEmissionDO> selectPage(EquipmentEmissionPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<EquipmentEmissionDO>()
                .likeIfPresent(EquipmentEmissionDO::getEnterpriseName, reqVO.getEnterpriseName())
                .likeIfPresent(EquipmentEmissionDO::getWorkshopCode, reqVO.getWorkshopCode())
                .likeIfPresent(EquipmentEmissionDO::getEquipmentCode, reqVO.getEquipmentCode())
                .likeIfPresent(EquipmentEmissionDO::getEquipmentName, reqVO.getEquipmentName())
                .likeIfPresent(EquipmentEmissionDO::getEquipmentType, reqVO.getEquipmentType())
                .betweenIfPresent(EquipmentEmissionDO::getReportDate, reqVO.getReportDate())
                .betweenIfPresent(EquipmentEmissionDO::getReportStartDate, reqVO.getReportStartDate())
                .betweenIfPresent(EquipmentEmissionDO::getReportEndDate, reqVO.getReportEndDate())
                .likeIfPresent(EquipmentEmissionDO::getEnergyUnit, reqVO.getEnergyUnit())
                .likeIfPresent(EquipmentEmissionDO::getOutputUnit, reqVO.getOutputUnit())
                .eqIfPresent(EquipmentEmissionDO::getDataStatus, reqVO.getDataStatus())
                .eqIfPresent(EquipmentEmissionDO::getDepositStatus, reqVO.getDepositStatus())
                .likeIfPresent(EquipmentEmissionDO::getCreator, reqVO.getCreator())
                .betweenIfPresent(EquipmentEmissionDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(EquipmentEmissionDO::getId));
    }

    default List<EquipmentEmissionDO> selectListByDepositStatus(Integer depositStatus) {
        return selectList(new LambdaQueryWrapperX<EquipmentEmissionDO>()
                .eq(EquipmentEmissionDO::getDepositStatus, depositStatus));
    }

}