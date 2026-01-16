package cn.iocoder.yudao.module.carbon.dal.mysql.emissionType;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.carbon.controller.admin.emissionType.vo.EmissionTypePageReqVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.emissionType.EmissionTypeDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 碳排放类型配置 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface EmissionTypeMapper extends BaseMapperX<EmissionTypeDO> {

    default PageResult<EmissionTypeDO> selectPage(EmissionTypePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<EmissionTypeDO>()
                .eqIfPresent(EmissionTypeDO::getTypeCode, reqVO.getTypeCode())
                .likeIfPresent(EmissionTypeDO::getTypeName, reqVO.getTypeName())
                .likeIfPresent(EmissionTypeDO::getParentCode, reqVO.getParentCode())
                .eqIfPresent(EmissionTypeDO::getLevelType, reqVO.getLevelType())
                .likeIfPresent(EmissionTypeDO::getUnit, reqVO.getUnit())
                .eqIfPresent(EmissionTypeDO::getCalculationFormula, reqVO.getCalculationFormula())
                .betweenIfPresent(EmissionTypeDO::getCreateTime, reqVO.getCreateTime())
                .likeIfPresent(EmissionTypeDO::getCreator, reqVO.getCreator())
                .orderByDesc(EmissionTypeDO::getId));
    }

}
