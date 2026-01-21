package cn.iocoder.yudao.module.carbon.dal.mysql.emissionDetail;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.carbon.dal.dataobject.emissionDetail.EmissionDetailDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.carbon.controller.admin.emissionDetail.vo.*;

/**
 * 碳排放明细 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface EmissionDetailMapper extends BaseMapperX<EmissionDetailDO> {

    default PageResult<EmissionDetailDO> selectPage(EmissionDetailPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<EmissionDetailDO>()
                .eqIfPresent(EmissionDetailDO::getEnterpriseId, reqVO.getEnterpriseId())
                .eqIfPresent(EmissionDetailDO::getEnterpriseCode, reqVO.getEnterpriseCode())
                .eqIfPresent(EmissionDetailDO::getSourceId, reqVO.getSourceId())
                .eqIfPresent(EmissionDetailDO::getSourceType, reqVO.getSourceType())
                .eqIfPresent(EmissionDetailDO::getSourceCode, reqVO.getSourceCode())
                .likeIfPresent(EmissionDetailDO::getEmissionType, reqVO.getEmissionType())
                .betweenIfPresent(EmissionDetailDO::getReportDate, reqVO.getReportDate())
                .betweenIfPresent(EmissionDetailDO::getReportStartDate, reqVO.getReportStartDate())
                .betweenIfPresent(EmissionDetailDO::getReportEndDate, reqVO.getReportEndDate())
                .eqIfPresent(EmissionDetailDO::getActivityUnit, reqVO.getActivityUnit())
                .eqIfPresent(EmissionDetailDO::getDataQuality, reqVO.getDataQuality())
                .eqIfPresent(EmissionDetailDO::getVerificationStatus, reqVO.getVerificationStatus())
                .eqIfPresent(EmissionDetailDO::getDataStatus, reqVO.getDataStatus())
                .eqIfPresent(EmissionDetailDO::getDepositStatus, reqVO.getDepositStatus())
                .likeIfPresent(EmissionDetailDO::getCreator, reqVO.getCreator())
                .betweenIfPresent(EmissionDetailDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(EmissionDetailDO::getId));
    }

}
