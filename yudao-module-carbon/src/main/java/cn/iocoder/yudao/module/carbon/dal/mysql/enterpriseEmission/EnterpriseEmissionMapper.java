package cn.iocoder.yudao.module.carbon.dal.mysql.enterpriseEmission;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.carbon.dal.dataobject.enterpriseEmission.EnterpriseEmissionDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.carbon.controller.admin.enterpriseEmission.vo.*;

/**
 * 企业碳排放数据 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface EnterpriseEmissionMapper extends BaseMapperX<EnterpriseEmissionDO> {

    default PageResult<EnterpriseEmissionDO> selectPage(EnterpriseEmissionPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<EnterpriseEmissionDO>()
                .likeIfPresent(EnterpriseEmissionDO::getEnterpriseName, reqVO.getEnterpriseName())
                .betweenIfPresent(EnterpriseEmissionDO::getReportDate, reqVO.getReportDate())
                .betweenIfPresent(EnterpriseEmissionDO::getReportStartDate, reqVO.getReportStartDate())
                .betweenIfPresent(EnterpriseEmissionDO::getReportEndDate, reqVO.getReportEndDate())
                .eqIfPresent(EnterpriseEmissionDO::getDataQuality, reqVO.getDataQuality())
                .eqIfPresent(EnterpriseEmissionDO::getDataStatus, reqVO.getDataStatus())
                .likeIfPresent(EnterpriseEmissionDO::getCreator, reqVO.getCreator())
                .betweenIfPresent(EnterpriseEmissionDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(EnterpriseEmissionDO::getId));
    }

    default List<EnterpriseEmissionDO> selectListByDepositStatus(Integer depositStatus) {
        return selectList(new LambdaQueryWrapperX<EnterpriseEmissionDO>()
                .eq(EnterpriseEmissionDO::getDepositStatus, depositStatus));
    }

}