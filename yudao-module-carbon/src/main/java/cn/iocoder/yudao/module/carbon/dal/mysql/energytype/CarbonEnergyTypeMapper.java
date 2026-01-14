package cn.iocoder.yudao.module.carbon.dal.mysql.energytype;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.carbon.dal.dataobject.energytype.CarbonEnergyTypeDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.carbon.controller.admin.energytype.vo.*;

/**
 * 能源类型字典 Mapper
 *
 * @author 陈虎
 */
@Mapper
public interface CarbonEnergyTypeMapper extends BaseMapperX<CarbonEnergyTypeDO> {

    default PageResult<CarbonEnergyTypeDO> selectPage(CarbonEnergyTypePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarbonEnergyTypeDO>()
                .eqIfPresent(CarbonEnergyTypeDO::getEnergyCode, reqVO.getEnergyCode())
                .likeIfPresent(CarbonEnergyTypeDO::getEnergyName, reqVO.getEnergyName())
                .eqIfPresent(CarbonEnergyTypeDO::getEnergyUnit, reqVO.getEnergyUnit())
                .eqIfPresent(CarbonEnergyTypeDO::getEnergyCategory, reqVO.getEnergyCategory())
                .eqIfPresent(CarbonEnergyTypeDO::getCoefficient, reqVO.getCoefficient())
                .eqIfPresent(CarbonEnergyTypeDO::getStatus, reqVO.getStatus())
                .eqIfPresent(CarbonEnergyTypeDO::getSort, reqVO.getSort())
                .eqIfPresent(CarbonEnergyTypeDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(CarbonEnergyTypeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonEnergyTypeDO::getId));
    }

}