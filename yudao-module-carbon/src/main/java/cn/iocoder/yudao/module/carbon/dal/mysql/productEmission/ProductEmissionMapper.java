package cn.iocoder.yudao.module.carbon.dal.mysql.productEmission;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.carbon.dal.dataobject.productEmission.ProductEmissionDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.carbon.controller.admin.productEmission.vo.*;

/**
 * 产品碳排放数据 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface ProductEmissionMapper extends BaseMapperX<ProductEmissionDO> {

    default PageResult<ProductEmissionDO> selectPage(ProductEmissionPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductEmissionDO>()
                .likeIfPresent(ProductEmissionDO::getEnterpriseName, reqVO.getEnterpriseName())
                .eqIfPresent(ProductEmissionDO::getProductCode, reqVO.getProductCode())
                .likeIfPresent(ProductEmissionDO::getProductName, reqVO.getProductName())
                .likeIfPresent(ProductEmissionDO::getProductModel, reqVO.getProductModel())
                .likeIfPresent(ProductEmissionDO::getProductCategory, reqVO.getProductCategory())
                .betweenIfPresent(ProductEmissionDO::getReportDate, reqVO.getReportDate())
                .betweenIfPresent(ProductEmissionDO::getReportStartDate, reqVO.getReportStartDate())
                .betweenIfPresent(ProductEmissionDO::getReportEndDate, reqVO.getReportEndDate())
                .likeIfPresent(ProductEmissionDO::getProductionBatch, reqVO.getProductionBatch())
                .betweenIfPresent(ProductEmissionDO::getProductionDate, reqVO.getProductionDate())
                .likeIfPresent(ProductEmissionDO::getWeightUnit, reqVO.getWeightUnit())
                .likeIfPresent(ProductEmissionDO::getFunctionalUnit, reqVO.getFunctionalUnit())
                .likeIfPresent(ProductEmissionDO::getProductionWorkshop, reqVO.getProductionWorkshop())
                .likeIfPresent(ProductEmissionDO::getCreator, reqVO.getCreator())
                .betweenIfPresent(ProductEmissionDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ProductEmissionDO::getDataStatus, reqVO.getDataStatus())
                .eqIfPresent(ProductEmissionDO::getDepositStatus, reqVO.getDepositStatus())
                .orderByDesc(ProductEmissionDO::getId));
    }

    default List<ProductEmissionDO> selectListByDepositStatus(Integer depositStatus) {
        return selectList(new LambdaQueryWrapperX<ProductEmissionDO>()
                .eq(ProductEmissionDO::getDepositStatus, depositStatus));
    }

}