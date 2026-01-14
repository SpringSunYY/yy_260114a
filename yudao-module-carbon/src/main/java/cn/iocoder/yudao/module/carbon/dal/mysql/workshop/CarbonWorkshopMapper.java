package cn.iocoder.yudao.module.carbon.dal.mysql.workshop;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.carbon.dal.dataobject.workshop.CarbonWorkshopDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.carbon.controller.admin.workshop.vo.*;

/**
 * 车间信息 Mapper
 *
 * @author 陈虎
 */
@Mapper
public interface CarbonWorkshopMapper extends BaseMapperX<CarbonWorkshopDO> {

    default PageResult<CarbonWorkshopDO> selectPage(CarbonWorkshopPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarbonWorkshopDO>()
                .eqIfPresent(CarbonWorkshopDO::getEnterpriseId, reqVO.getEnterpriseId())
                .eqIfPresent(CarbonWorkshopDO::getEnterpriseCode, reqVO.getEnterpriseCode())
                .eqIfPresent(CarbonWorkshopDO::getWorkshopCode, reqVO.getWorkshopCode())
                .likeIfPresent(CarbonWorkshopDO::getWorkshopName, reqVO.getWorkshopName())
                .eqIfPresent(CarbonWorkshopDO::getWorkshopType, reqVO.getWorkshopType())
                .eqIfPresent(CarbonWorkshopDO::getArea, reqVO.getArea())
                .eqIfPresent(CarbonWorkshopDO::getManager, reqVO.getManager())
                .eqIfPresent(CarbonWorkshopDO::getPhone, reqVO.getPhone())
                .eqIfPresent(CarbonWorkshopDO::getLocation, reqVO.getLocation())
                .eqIfPresent(CarbonWorkshopDO::getProductionLineCount, reqVO.getProductionLineCount())
                .eqIfPresent(CarbonWorkshopDO::getEmployeeCount, reqVO.getEmployeeCount())
                .eqIfPresent(CarbonWorkshopDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(CarbonWorkshopDO::getCommissionDate, reqVO.getCommissionDate())
                .eqIfPresent(CarbonWorkshopDO::getDescription, reqVO.getDescription())
                .betweenIfPresent(CarbonWorkshopDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonWorkshopDO::getId));
    }

}