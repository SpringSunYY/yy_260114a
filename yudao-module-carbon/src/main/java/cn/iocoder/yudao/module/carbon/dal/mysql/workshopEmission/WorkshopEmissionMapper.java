package cn.iocoder.yudao.module.carbon.dal.mysql.workshopEmission;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.carbon.dal.dataobject.workshopEmission.WorkshopEmissionDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.carbon.controller.admin.workshopEmission.vo.*;

/**
 * 车间碳排放汇总 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface WorkshopEmissionMapper extends BaseMapperX<WorkshopEmissionDO> {

    default PageResult<WorkshopEmissionDO> selectPage(WorkshopEmissionPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<WorkshopEmissionDO>()
                .likeIfPresent(WorkshopEmissionDO::getEnterpriseName, reqVO.getEnterpriseName())
                .likeIfPresent(WorkshopEmissionDO::getWorkshopCode, reqVO.getWorkshopCode())
                .betweenIfPresent(WorkshopEmissionDO::getReportDate, reqVO.getReportDate())
                .betweenIfPresent(WorkshopEmissionDO::getReportStartDate, reqVO.getReportStartDate())
                .betweenIfPresent(WorkshopEmissionDO::getReportEndDate, reqVO.getReportEndDate())
                .eqIfPresent(WorkshopEmissionDO::getDataSource, reqVO.getDataSource())
                .eqIfPresent(WorkshopEmissionDO::getDataStatus, reqVO.getDataStatus())
                .eqIfPresent(WorkshopEmissionDO::getDepositStatus, reqVO.getDepositStatus())
                .likeIfPresent(WorkshopEmissionDO::getCreator, reqVO.getCreator())
                .betweenIfPresent(WorkshopEmissionDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(WorkshopEmissionDO::getId));
    }

    default List<WorkshopEmissionDO> selectListByDepositStatus(Integer depositStatus) {
        return selectList(new LambdaQueryWrapperX<WorkshopEmissionDO>()
                .eq(WorkshopEmissionDO::getDepositStatus, depositStatus));
    }

}