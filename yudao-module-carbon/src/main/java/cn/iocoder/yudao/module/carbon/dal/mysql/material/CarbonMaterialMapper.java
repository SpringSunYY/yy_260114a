package cn.iocoder.yudao.module.carbon.dal.mysql.material;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.carbon.dal.dataobject.material.CarbonMaterialDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.carbon.controller.admin.material.vo.*;

/**
 * 物料基础信息 Mapper
 *
 * @author 陈虎
 */
@Mapper
public interface CarbonMaterialMapper extends BaseMapperX<CarbonMaterialDO> {

    default PageResult<CarbonMaterialDO> selectPage(CarbonMaterialPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarbonMaterialDO>()
                .eqIfPresent(CarbonMaterialDO::getEnterpriseId, reqVO.getEnterpriseId())
                .eqIfPresent(CarbonMaterialDO::getEnterpriseCode, reqVO.getEnterpriseCode())
                .eqIfPresent(CarbonMaterialDO::getMaterialCode, reqVO.getMaterialCode())
                .likeIfPresent(CarbonMaterialDO::getMaterialName, reqVO.getMaterialName())
                .eqIfPresent(CarbonMaterialDO::getMaterialType, reqVO.getMaterialType())
                .eqIfPresent(CarbonMaterialDO::getEmissionTypeCode, reqVO.getEmissionTypeCode())
                .eqIfPresent(CarbonMaterialDO::getSpecifications, reqVO.getSpecifications())
                .eqIfPresent(CarbonMaterialDO::getUnit, reqVO.getUnit())
                .eqIfPresent(CarbonMaterialDO::getDefaultEmissionFactor, reqVO.getDefaultEmissionFactor())
                .eqIfPresent(CarbonMaterialDO::getSupplier, reqVO.getSupplier())
                .eqIfPresent(CarbonMaterialDO::getPurchasePrice, reqVO.getPurchasePrice())
                .eqIfPresent(CarbonMaterialDO::getStorageLocation, reqVO.getStorageLocation())
                .eqIfPresent(CarbonMaterialDO::getSafetyStock, reqVO.getSafetyStock())
                .eqIfPresent(CarbonMaterialDO::getStatus, reqVO.getStatus())
                .eqIfPresent(CarbonMaterialDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(CarbonMaterialDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonMaterialDO::getId));
    }

}