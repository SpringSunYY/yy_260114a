package cn.iocoder.yudao.module.carbon.dal.mysql.productmaterial;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.carbon.dal.dataobject.productmaterial.CarbonProductMaterialDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.carbon.controller.admin.productmaterial.vo.*;

/**
 * 产品-物料关联 Mapper
 *
 * @author 陈虎
 */
@Mapper
public interface CarbonProductMaterialMapper extends BaseMapperX<CarbonProductMaterialDO> {

    default PageResult<CarbonProductMaterialDO> selectPage(CarbonProductMaterialPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarbonProductMaterialDO>()
                .eqIfPresent(CarbonProductMaterialDO::getEnterpriseId, reqVO.getEnterpriseId())
                .eqIfPresent(CarbonProductMaterialDO::getProductId, reqVO.getProductId())
                .eqIfPresent(CarbonProductMaterialDO::getMaterialId, reqVO.getMaterialId())
                .eqIfPresent(CarbonProductMaterialDO::getMaterialType, reqVO.getMaterialType())
                .eqIfPresent(CarbonProductMaterialDO::getMaterialUsage, reqVO.getMaterialUsage())
                .eqIfPresent(CarbonProductMaterialDO::getWasteRate, reqVO.getWasteRate())
                .eqIfPresent(CarbonProductMaterialDO::getIsMainMaterial, reqVO.getIsMainMaterial())
                .eqIfPresent(CarbonProductMaterialDO::getProcessStage, reqVO.getProcessStage())
                .eqIfPresent(CarbonProductMaterialDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(CarbonProductMaterialDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonProductMaterialDO::getId));
    }

    default List<CarbonProductMaterialDO> selectListByProductId(Long productId) {
        return selectList(CarbonProductMaterialDO::getProductId, productId);
    }

    default int deleteByProductId(Long productId) {
        return delete(CarbonProductMaterialDO::getProductId, productId);
    }

    default int deleteByProductIds(List<Long> productIds) {
        return deleteBatch(CarbonProductMaterialDO::getProductId, productIds);
    }

}