package cn.iocoder.yudao.module.carbon.service.workshopEmission;

import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo.DepositCreateReqVO;
import cn.iocoder.yudao.module.antchain.service.chain.AntChainService;
import cn.iocoder.yudao.module.carbon.controller.admin.workshopEmission.vo.WorkshopEmissionPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.workshopEmission.vo.WorkshopEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.api.workshopEmission.vo.WorkshopEmissionApiSaveReqVO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.CarbonEmissionDetailBaseDTO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.CarbonEmissionDetailDTO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.emissionDetail.EmissionDetailChainDTO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.workshopEmission.WorkshopEmissionChainDTO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.emissionDetail.EmissionDetailDO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.workshopEmission.WorkshopEmissionDO;
import cn.iocoder.yudao.module.carbon.dal.mysql.workshopEmission.WorkshopEmissionMapper;
import cn.iocoder.yudao.module.carbon.enums.CarbonEmissionSourceTypeEnum;
import cn.iocoder.yudao.module.carbon.enums.DepositBizTypeEnum;
import cn.iocoder.yudao.module.carbon.enums.DepositStatusEnum;
import cn.iocoder.yudao.module.carbon.enums.EmissionDataStatusEnum;
import cn.iocoder.yudao.module.carbon.service.emissionDetail.EmissionDetailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.WORKSHOP_EMISSION_NOT_EXISTS;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.WORKSHOP_EMISSION_REPORT_DATE_ERROR;

/**
 * 车间碳排放汇总 Service 实现类
 *
 * @author 芋道源码
 */
@Slf4j
@Service
@Validated
public class WorkshopEmissionServiceImpl implements WorkshopEmissionService {

    @Resource
    private WorkshopEmissionMapper workshopEmissionMapper;

    @Resource
    private EmissionDetailService emissionDetailService;

    @Resource
    private AntChainService antChainService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createWorkshopEmission(WorkshopEmissionSaveReqVO createReqVO) {

        // 插入
        WorkshopEmissionDO workshopEmission = BeanUtils.toBean(createReqVO, WorkshopEmissionDO.class);
        validateReportDate(workshopEmission);
        workshopEmission.setDepositStatus(DepositStatusEnum.PENDING.getCode());
        workshopEmissionMapper.insert(workshopEmission);
        emissionDetailService.createEmissionDetailList(
                initEmissionDetail(workshopEmission),
                createReqVO.getEmissionDetails()
        );
        // 返回
        return workshopEmission.getId();
    }

    /**
     * 初始化碳排放明细 DTO
     * @param emissionDO
     * @return
     */
    private static CarbonEmissionDetailBaseDTO initEmissionDetail(WorkshopEmissionDO emissionDO) {
        CarbonEmissionDetailBaseDTO emissionDetailDTO = new CarbonEmissionDetailBaseDTO();
        emissionDetailDTO.setSourceType(CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_WORKSHOP.getValue());
        emissionDetailDTO.setSourceId(emissionDO.getId());
        emissionDetailDTO.setSourceCode(emissionDO.getWorkshopCode());
        emissionDetailDTO.setEnterpriseId(emissionDO.getEnterpriseId());
        emissionDetailDTO.setEnterpriseCode(emissionDO.getEnterpriseCode());
        emissionDetailDTO.setReportDate(emissionDO.getReportDate());
        emissionDetailDTO.setReportStartDate(emissionDO.getReportStartDate());
        emissionDetailDTO.setReportEndDate(emissionDO.getReportEndDate());
        return emissionDetailDTO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createWorkshopEmissionByApi(WorkshopEmissionApiSaveReqVO createReqVO) {
        log.info("通过API创建车间碳排放数据，入参：{}", JsonUtils.toJsonString(createReqVO));
        // 插入
        WorkshopEmissionDO workshopEmission = BeanUtils.toBean(createReqVO, WorkshopEmissionDO.class);
        if(workshopEmission.getReportDate() != null) {
            workshopEmission.setReportDate(LocalDateTime.now());
        }
        workshopEmission.setDataStatus(EmissionDataStatusEnum.SUBMIT.getCode());
        workshopEmission.setDepositStatus(DepositStatusEnum.PENDING.getCode());
        // workshopEmission.setDataSource(workshopEmission.getDataSource());
        validateReportDate(workshopEmission);

        workshopEmission.setDepositStatus(DepositStatusEnum.PENDING.getCode());
        workshopEmissionMapper.insert(workshopEmission);

        List<CarbonEmissionDetailDTO> detailDTOList = createReqVO.getEmissionDetails().stream().map(
                emissionDetail -> {
                    CarbonEmissionDetailDTO emissionDetailDTO = new CarbonEmissionDetailDTO();
                    BeanUtils.copyProperties(emissionDetail, emissionDetailDTO);
                    emissionDetailDTO.setSourceType(CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_WORKSHOP.getValue());
                    return emissionDetailDTO;
                }
        ).toList();
        emissionDetailService.createEmissionDetailList(
                initEmissionDetail(workshopEmission), detailDTOList);
        // 返回
        return workshopEmission.getId();
    }

    private static void validateReportDate(WorkshopEmissionDO emissionDO) {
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
        validateReportDate(updateObj);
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
                CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_WORKSHOP.getValue()
        );
    }

    @Override
    public void deleteWorkshopEmissionListByIds(List<Long> ids) {
        for (Long id : ids) {
            WorkshopEmissionDO workshopEmissionDO = validateWorkshopEmissionExists(id);
            emissionDetailService.deleteEmissionDetailList(
                    workshopEmissionDO.getId(),
                    workshopEmissionDO.getWorkshopCode(),
                    CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_WORKSHOP.getValue()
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
        log.info("车间碳排放信息: {}", workshopEmissionDO);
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

    @Override
    @Transactional
    public Long depositWorkshopEmission(Long id) {
        DepositCreateReqVO createReqVO = new DepositCreateReqVO();
        WorkshopEmissionDO workshopEmissionDO = validateWorkshopEmissionExists(id);
        List<EmissionDetailChainDTO> detailsDTOlist = new ArrayList<EmissionDetailChainDTO>();
        WorkshopEmissionChainDTO  workshopEmissionChain = BeanUtils.toBean(workshopEmissionDO, WorkshopEmissionChainDTO.class);
                // 获取碳排放明细
        List<EmissionDetailDO> details = emissionDetailService.getEmissionDetailList(workshopEmissionDO.getId(), workshopEmissionDO.getWorkshopCode(), CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_WORKSHOP.getValue());
        details.forEach(emissionDetailDO -> {
            EmissionDetailChainDTO emissionDetailDTO = BeanUtils.toBean(emissionDetailDO, EmissionDetailChainDTO.class);
           // 添加到存证内容WorkshopEmissionDO的details中
            detailsDTOlist.add(emissionDetailDTO);
        });
        workshopEmissionChain.setEmissionDetails(detailsDTOlist);
        createReqVO.setBizType(DepositBizTypeEnum.WORKSHOP_EMISSION.getCode());

        createReqVO.setBizId(String.valueOf(workshopEmissionDO.getId()));
        createReqVO.setCreator(workshopEmissionDO.getCreator());
        // createReqVO.setTenantId(workshopEmissionDO.getTenantId());
        String content = JsonUtils.toJsonString(workshopEmissionChain);
        createReqVO.setContent(content);
        log.info("完成创建车间碳排信息查询: {}, content: {}", workshopEmissionChain, content);
        Long depositId = antChainService.createDepositRecord(createReqVO);
        // 更新存证记录信息
        workshopEmissionDO.setDepositRecordId(depositId);
        workshopEmissionDO.setDepositStatus(DepositStatusEnum.PROCESSING.getCode());
        workshopEmissionMapper.updateById(workshopEmissionDO);
        return depositId;
    }

    @Override
    @Transactional
    public Integer batchDepositWorkshopEmission() {
        // 查询所有depositStatus为0（待存证）的数据
        List<WorkshopEmissionDO> pendingDepositList = workshopEmissionMapper.selectListByDepositStatus(DepositStatusEnum.PENDING.getCode());
        
        int successCount = 0;
        for (WorkshopEmissionDO workshopEmissionDO : pendingDepositList) {
            try {
                // 对每条待存证数据执行存证操作
                depositWorkshopEmission(workshopEmissionDO.getId());
                successCount++;
            } catch (Exception e) {
                log.error("批量存证车间碳排放汇总失败，ID：{}", workshopEmissionDO.getId(), e);
                // 继续处理下一条数据
            }
        }
        
        return successCount;
    }


}
