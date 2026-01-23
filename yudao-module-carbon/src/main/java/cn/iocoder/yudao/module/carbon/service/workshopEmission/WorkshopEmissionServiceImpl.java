package cn.iocoder.yudao.module.carbon.service.workshopEmission;

import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.carbon.controller.admin.workshopEmission.vo.WorkshopEmissionPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.workshopEmission.vo.WorkshopEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.controller.open.workshopEmission.vo.OpenWorkshopEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.EmissionDetailDto;
import cn.iocoder.yudao.module.carbon.dal.dataobject.workshopEmission.WorkshopEmissionDO;
import cn.iocoder.yudao.module.carbon.dal.mysql.workshopEmission.WorkshopEmissionMapper;
import cn.iocoder.yudao.module.carbon.enums.CarbonEmissionDetailSourceTypeEnum;
import cn.iocoder.yudao.module.carbon.service.emissionDetail.EmissionDetailService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.WORKSHOP_EMISSION_NOT_EXISTS;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.WORKSHOP_EMISSION_REPORT_DATE_ERROR;

/**
 * 车间碳排放汇总 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class WorkshopEmissionServiceImpl implements WorkshopEmissionService {

    @Resource
    private WorkshopEmissionMapper workshopEmissionMapper;

    @Resource
    private EmissionDetailService emissionDetailService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createWorkshopEmission(WorkshopEmissionSaveReqVO createReqVO) {

        // 插入
        WorkshopEmissionDO workshopEmission = BeanUtils.toBean(createReqVO, WorkshopEmissionDO.class);
        validateBase(workshopEmission);
        workshopEmissionMapper.insert(workshopEmission);
        emissionDetailService.createEmissionDetailList(
                initEmissionDetail(workshopEmission),
                createReqVO.getEmissionDetails()
        );
        // 返回
        return workshopEmission.getId();
    }

    private static EmissionDetailDto initEmissionDetail(WorkshopEmissionDO emissionDO) {
        EmissionDetailDto emissionDetailDto = new EmissionDetailDto();
        emissionDetailDto.setSourceType(CarbonEmissionDetailSourceTypeEnum.CARBON_EMISSION_DETAIL_SOURCE_TYPE_WORKSHOP.getValue());
        emissionDetailDto.setSourceId(emissionDO.getId());
        emissionDetailDto.setSourceCode(emissionDO.getWorkshopCode());
        emissionDetailDto.setEnterpriseId(emissionDO.getEnterpriseId());
        emissionDetailDto.setEnterpriseCode(emissionDO.getEnterpriseCode());
        emissionDetailDto.setReportDate(emissionDO.getReportDate());
        emissionDetailDto.setReportStartDate(emissionDO.getReportStartDate());
        emissionDetailDto.setReportEndDate(emissionDO.getReportEndDate());
        return emissionDetailDto;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createWorkshopEmissionByOpen(OpenWorkshopEmissionSaveReqVO createReqVO) {
        // 插入
        WorkshopEmissionDO workshopEmission = BeanUtils.toBean(createReqVO, WorkshopEmissionDO.class);
        validateBase(workshopEmission);
        workshopEmissionMapper.insert(workshopEmission);
        emissionDetailService.createEmissionDetailList(
                initEmissionDetail(workshopEmission),
                createReqVO.getEmissionDetails()
        );
        // 返回
        return workshopEmission.getId();
    }

    private static void validateBase(WorkshopEmissionDO emissionDO) {
        //基础校验
        if (ObjectUtil.isNotNull(emissionDO.getReportStartDate()) && ObjectUtil.isNotNull(emissionDO.getReportEndDate())) {
            //判断开始时间是否小于结束时间
            if (emissionDO.getReportStartDate().isAfter(emissionDO.getReportEndDate())) {
                throw exception(WORKSHOP_EMISSION_REPORT_DATE_ERROR);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateWorkshopEmission(WorkshopEmissionSaveReqVO updateReqVO) {
        // 校验存在
        validateWorkshopEmissionExists(updateReqVO.getId());
        // 更新
        WorkshopEmissionDO updateObj = BeanUtils.toBean(updateReqVO, WorkshopEmissionDO.class);
        validateBase(updateObj);
        workshopEmissionMapper.updateById(updateObj);
        emissionDetailService.updateEmissionDetailList(
                initEmissionDetail(updateObj),
                updateReqVO.getEmissionDetails()
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteWorkshopEmission(Long id) {
        // 校验存在
        WorkshopEmissionDO workshopEmissionDO = validateWorkshopEmissionExists(id);
        // 删除
        workshopEmissionMapper.deleteById(id);
        emissionDetailService.deleteEmissionDetailList(
                workshopEmissionDO.getId(),
                workshopEmissionDO.getWorkshopCode(),
                CarbonEmissionDetailSourceTypeEnum.CARBON_EMISSION_DETAIL_SOURCE_TYPE_WORKSHOP.getValue()
        );
    }

    @Override
    public void deleteWorkshopEmissionListByIds(List<Long> ids) {
        for (Long id : ids) {
            WorkshopEmissionDO workshopEmissionDO = validateWorkshopEmissionExists(id);
            emissionDetailService.deleteEmissionDetailList(
                    workshopEmissionDO.getId(),
                    workshopEmissionDO.getWorkshopCode(),
                    CarbonEmissionDetailSourceTypeEnum.CARBON_EMISSION_DETAIL_SOURCE_TYPE_WORKSHOP.getValue()
            );
        }
        // 删除
        workshopEmissionMapper.deleteByIds(ids);
    }


    private WorkshopEmissionDO validateWorkshopEmissionExists(Long id) {
        WorkshopEmissionDO workshopEmissionDO = workshopEmissionMapper.selectById(id);
        if (workshopEmissionDO == null) {
            throw exception(WORKSHOP_EMISSION_NOT_EXISTS);
        }
        return workshopEmissionDO;
    }

    @Override
    public WorkshopEmissionDO getWorkshopEmission(Long id) {
        return workshopEmissionMapper.selectById(id);
    }

    @Override
    public PageResult<WorkshopEmissionDO> getWorkshopEmissionPage(WorkshopEmissionPageReqVO pageReqVO) {
        return workshopEmissionMapper.selectPage(pageReqVO);
    }

}
