package cn.iocoder.yudao.module.carbon.dal.mysql.energydata;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.carbon.dal.dataobject.energydata.CarbonEnergyDataDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.carbon.controller.admin.energydata.vo.*;

/**
 * 能源数据 Mapper
 *
 * @author 陈虎
 */
@Mapper
public interface CarbonEnergyDataMapper extends BaseMapperX<CarbonEnergyDataDO> {

    default PageResult<CarbonEnergyDataDO> selectPage(CarbonEnergyDataPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarbonEnergyDataDO>()
                .eqIfPresent(CarbonEnergyDataDO::getEnterpriseId, reqVO.getEnterpriseId())
                .eqIfPresent(CarbonEnergyDataDO::getEnterpriseCode, reqVO.getEnterpriseCode())
                .eqIfPresent(CarbonEnergyDataDO::getDataScope, reqVO.getDataScope())
                .eqIfPresent(CarbonEnergyDataDO::getDataBusinessId, reqVO.getDataBusinessId())
                .betweenIfPresent(CarbonEnergyDataDO::getReportDate, reqVO.getReportDate())
                .eqIfPresent(CarbonEnergyDataDO::getTotalEnergy, reqVO.getTotalEnergy())
                .eqIfPresent(CarbonEnergyDataDO::getTotalCost, reqVO.getTotalCost())
                .eqIfPresent(CarbonEnergyDataDO::getTotalUsage, reqVO.getTotalUsage())
                .eqIfPresent(CarbonEnergyDataDO::getDataSource, reqVO.getDataSource())
                .eqIfPresent(CarbonEnergyDataDO::getDataQuality, reqVO.getDataQuality())
                .eqIfPresent(CarbonEnergyDataDO::getDataStatus, reqVO.getDataStatus())
                .eqIfPresent(CarbonEnergyDataDO::getDepositRecordId, reqVO.getDepositRecordId())
                .eqIfPresent(CarbonEnergyDataDO::getDepositStatus, reqVO.getDepositStatus())
                .eqIfPresent(CarbonEnergyDataDO::getRemark, reqVO.getRemark())
                .eqIfPresent(CarbonEnergyDataDO::getExtData, reqVO.getExtData())
                .betweenIfPresent(CarbonEnergyDataDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonEnergyDataDO::getId));
    }

}