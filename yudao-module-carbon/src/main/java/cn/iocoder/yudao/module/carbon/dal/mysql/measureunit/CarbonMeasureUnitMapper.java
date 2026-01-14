package cn.iocoder.yudao.module.carbon.dal.mysql.measureunit;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.carbon.dal.dataobject.measureunit.CarbonMeasureUnitDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.carbon.controller.admin.measureunit.vo.*;

/**
 * 计量单位 Mapper
 *
 * @author 陈虎
 */
@Mapper
public interface CarbonMeasureUnitMapper extends BaseMapperX<CarbonMeasureUnitDO> {

    default PageResult<CarbonMeasureUnitDO> selectPage(CarbonMeasureUnitPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarbonMeasureUnitDO>()
                .eqIfPresent(CarbonMeasureUnitDO::getMeasureCode, reqVO.getMeasureCode())
                .likeIfPresent(CarbonMeasureUnitDO::getMeasureName, reqVO.getMeasureName())
                .eqIfPresent(CarbonMeasureUnitDO::getPrimaryFlag, reqVO.getPrimaryFlag())
                .eqIfPresent(CarbonMeasureUnitDO::getPrimaryId, reqVO.getPrimaryId())
                .eqIfPresent(CarbonMeasureUnitDO::getChangeRate, reqVO.getChangeRate())
                .eqIfPresent(CarbonMeasureUnitDO::getEnableFlag, reqVO.getEnableFlag())
                .eqIfPresent(CarbonMeasureUnitDO::getRemark, reqVO.getRemark())
                .eqIfPresent(CarbonMeasureUnitDO::getAttr1, reqVO.getAttr1())
                .eqIfPresent(CarbonMeasureUnitDO::getAttr2, reqVO.getAttr2())
                .eqIfPresent(CarbonMeasureUnitDO::getAttr3, reqVO.getAttr3())
                .eqIfPresent(CarbonMeasureUnitDO::getAttr4, reqVO.getAttr4())
                .betweenIfPresent(CarbonMeasureUnitDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonMeasureUnitDO::getId));
    }

}