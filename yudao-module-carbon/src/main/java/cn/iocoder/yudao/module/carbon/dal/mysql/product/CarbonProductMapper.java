package cn.iocoder.yudao.module.carbon.dal.mysql.product;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.carbon.dal.dataobject.product.CarbonProductDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.carbon.controller.admin.product.vo.*;

/**
 * 产品信息 Mapper
 *
 * @author 陈虎
 */
@Mapper
public interface CarbonProductMapper extends BaseMapperX<CarbonProductDO> {

    default PageResult<CarbonProductDO> selectPage(CarbonProductPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarbonProductDO>()
                .eqIfPresent(CarbonProductDO::getEnterpriseId, reqVO.getEnterpriseId())
                .eqIfPresent(CarbonProductDO::getEnterpriseCode, reqVO.getEnterpriseCode())
                .eqIfPresent(CarbonProductDO::getProductCode, reqVO.getProductCode())
                .likeIfPresent(CarbonProductDO::getProductName, reqVO.getProductName())
                .eqIfPresent(CarbonProductDO::getProductType, reqVO.getProductType())
                .eqIfPresent(CarbonProductDO::getMaterialType, reqVO.getMaterialType())
                .eqIfPresent(CarbonProductDO::getSpecifications, reqVO.getSpecifications())
                .eqIfPresent(CarbonProductDO::getUnit, reqVO.getUnit())
                .eqIfPresent(CarbonProductDO::getProductionProcess, reqVO.getProductionProcess())
                .eqIfPresent(CarbonProductDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(CarbonProductDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonProductDO::getId));
    }

}