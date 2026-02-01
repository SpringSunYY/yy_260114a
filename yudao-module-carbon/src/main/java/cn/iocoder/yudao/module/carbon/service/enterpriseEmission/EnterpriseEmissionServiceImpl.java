package cn.iocoder.yudao.module.carbon.service.enterpriseEmission;

import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo.DepositCreateReqVO;
import cn.iocoder.yudao.module.antchain.service.chain.ChainService;
import cn.iocoder.yudao.module.carbon.controller.admin.enterpriseEmission.vo.EnterpriseEmissionPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.enterpriseEmission.vo.EnterpriseEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.api.enterpriseEmission.vo.EnterpriseEmissionApiReqVO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.CarbonEmissionDetailBaseDTO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.CarbonEmissionDetailDTO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.emissionDetail.EmissionDetailChainDTO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.enterpriseEmission.EnterpriseEmissionChainDTO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.emissionDetail.EmissionDetailDO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.enterpriseEmission.EnterpriseEmissionDO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.equipmentEmission.EquipmentEmissionDO;
import cn.iocoder.yudao.module.carbon.dal.mysql.enterpriseEmission.EnterpriseEmissionMapper;
import cn.iocoder.yudao.module.carbon.enums.CarbonEmissionSourceTypeEnum;
import cn.iocoder.yudao.module.carbon.enums.DepositBizTypeEnum;
import cn.iocoder.yudao.module.carbon.enums.DepositStatusEnum;
import cn.iocoder.yudao.module.carbon.service.emissionDetail.EmissionDetailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.ENTERPRISE_EMISSION_NOT_EXISTS;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.ENTERPRISE_EMISSION_REPORT_DATE_ERROR;

/**
 * 企业碳排放数据 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
@Slf4j
public class EnterpriseEmissionServiceImpl implements EnterpriseEmissionService {

    @Resource
    private EnterpriseEmissionMapper enterpriseEmissionMapper;

    @Resource
    private EmissionDetailService emissionDetailService;

    @Resource
    private ChainService chainService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createEnterpriseEmission(EnterpriseEmissionSaveReqVO createReqVO) {
        log.info("创建企业碳排放数据，入参：{}", createReqVO);
        // 插入
        EnterpriseEmissionDO enterpriseEmission = BeanUtils.toBean(createReqVO, EnterpriseEmissionDO.class);
        validateBase(enterpriseEmission);
        enterpriseEmissionMapper.insert(enterpriseEmission);
        CarbonEmissionDetailBaseDTO emissionDetailDto = initEmissionDetail(enterpriseEmission);
        emissionDetailService.createEmissionDetailList(emissionDetailDto, createReqVO.getEmissionDetails());

        // 返回
        return enterpriseEmission.getId();
    }

    private static CarbonEmissionDetailBaseDTO initEmissionDetail(EnterpriseEmissionDO enterpriseEmission) {
        CarbonEmissionDetailBaseDTO emissionDetailDTO = new CarbonEmissionDetailBaseDTO();
        emissionDetailDTO.setSourceType(CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_ENTERPRISE.getValue());
        emissionDetailDTO.setSourceId(enterpriseEmission.getId());
        emissionDetailDTO.setSourceCode(enterpriseEmission.getEnterpriseCode());
        emissionDetailDTO.setEnterpriseId(enterpriseEmission.getEnterpriseId());
        emissionDetailDTO.setEnterpriseCode(enterpriseEmission.getEnterpriseCode());
        emissionDetailDTO.setReportDate(enterpriseEmission.getReportDate());
        emissionDetailDTO.setReportStartDate(enterpriseEmission.getReportStartDate());
        emissionDetailDTO.setReportEndDate(enterpriseEmission.getReportEndDate());
        return emissionDetailDTO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createEnterpriseEmissionByApi(EnterpriseEmissionApiReqVO createReqVO) {
        log.info("通过API创建企业碳排放数据，入参：{}", createReqVO);
        // 插入
        EnterpriseEmissionDO enterpriseEmission = BeanUtils.toBean(createReqVO, EnterpriseEmissionDO.class);
        validateBase(enterpriseEmission);
        enterpriseEmission.setDepositStatus(DepositStatusEnum.PENDING.getCode());
        enterpriseEmission.setDepositStatus(DepositStatusEnum.PENDING.getCode());
        enterpriseEmission.setDepositStatus(DepositStatusEnum.PENDING.getCode());
        enterpriseEmissionMapper.insert(enterpriseEmission);
        log.info("通过API创建企业碳排放数据，插入企业碳排放数据，enterpriseEmission：{}",enterpriseEmission);
        CarbonEmissionDetailBaseDTO emissionDetailDto = initEmissionDetail(enterpriseEmission);
        List<CarbonEmissionDetailDTO> detailDTOList = createReqVO.getEmissionDetails().stream().map(
                emissionDetail -> {
                    CarbonEmissionDetailDTO emissionDetailDTO = new CarbonEmissionDetailDTO();
                    BeanUtils.copyProperties(emissionDetail, emissionDetailDTO);
                    emissionDetailDTO.setSourceType(CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_ENTERPRISE.getValue());
                    return emissionDetailDTO;
                }
        ).toList();
        emissionDetailService.createEmissionDetailList(emissionDetailDto, detailDTOList);

        // 返回
        return enterpriseEmission.getId();
    }

    private static void validateBase(EnterpriseEmissionDO emissionDO) {
        //基础校验
        if (ObjectUtil.isNotNull(emissionDO.getReportStartDate())
                && ObjectUtil.isNotNull(emissionDO.getReportEndDate())) {
            //判断开始时间是否小于结束时间
            if (emissionDO.getReportStartDate().isAfter(emissionDO.getReportEndDate())) {
                throw exception(ENTERPRISE_EMISSION_REPORT_DATE_ERROR);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateEnterpriseEmission(EnterpriseEmissionSaveReqVO updateReqVO) {
        // 校验存在
        validateEnterpriseEmissionExists(updateReqVO.getId());
        // 更新
        EnterpriseEmissionDO updateObj = BeanUtils.toBean(updateReqVO, EnterpriseEmissionDO.class);
        validateBase(updateObj);
        enterpriseEmissionMapper.updateById(updateObj);
        // 更新子表
        CarbonEmissionDetailBaseDTO emissionDetailDto = initEmissionDetail(updateObj);
        emissionDetailService.updateEmissionDetailList(emissionDetailDto, updateReqVO.getEmissionDetails());

    }

    @Override
    public void deleteEnterpriseEmission(Long id) {
        // 校验存在
        EnterpriseEmissionDO enterpriseEmissionDO = validateEnterpriseEmissionExists(id);
        emissionDetailService.deleteEmissionDetailList(enterpriseEmissionDO.getId(), enterpriseEmissionDO.getEnterpriseCode(),
                CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_ENTERPRISE.getValue());
        // 删除
        enterpriseEmissionMapper.deleteById(id);
    }

    @Override
    public void deleteEnterpriseEmissionListByIds(List<Long> ids) {
        ids.forEach(id -> {
            // 校验存在
            EnterpriseEmissionDO enterpriseEmissionDO = validateEnterpriseEmissionExists(id);
            emissionDetailService.deleteEmissionDetailList(enterpriseEmissionDO.getId(), enterpriseEmissionDO.getEnterpriseCode(),
                    CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_ENTERPRISE.getValue());
        });
        // 删除
        enterpriseEmissionMapper.deleteByIds(ids);
    }


    private EnterpriseEmissionDO validateEnterpriseEmissionExists(Long id) {
        EnterpriseEmissionDO enterpriseEmissionDO = enterpriseEmissionMapper.selectById(id);
        if (enterpriseEmissionDO == null) {
            throw exception(ENTERPRISE_EMISSION_NOT_EXISTS);
        }
        return enterpriseEmissionDO;
    }

    @Override
    public EnterpriseEmissionDO getEnterpriseEmission(Long id) {
        return enterpriseEmissionMapper.selectById(id);
    }

    @Override
    public PageResult<EnterpriseEmissionDO> getEnterpriseEmissionPage(EnterpriseEmissionPageReqVO pageReqVO) {
        return enterpriseEmissionMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional
    public Long depositEnterpriseEmission(Long id) {
        DepositCreateReqVO createReqVO = new DepositCreateReqVO();
        EnterpriseEmissionDO enterpriseEmissionDO = validateEnterpriseEmissionExists(id);
        List<EmissionDetailChainDTO> detailsDTOlist = new ArrayList<EmissionDetailChainDTO>();
        EnterpriseEmissionChainDTO enterpriseEmissionChain = BeanUtils.toBean(enterpriseEmissionDO, EnterpriseEmissionChainDTO.class);
        // 获取碳排放明细
        List<EmissionDetailDO> details = emissionDetailService.getEmissionDetailList(enterpriseEmissionDO.getId(), enterpriseEmissionDO.getEnterpriseCode(), CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_ENTERPRISE.getValue());
        details.forEach(emissionDetailDO -> {
            EmissionDetailChainDTO emissionDetailDTO = BeanUtils.toBean(emissionDetailDO, EmissionDetailChainDTO.class);
            // 添加到存证内容WorkshopEmissionDO的details中
            detailsDTOlist.add(emissionDetailDTO);
        });
        enterpriseEmissionChain.setEmissionDetails(detailsDTOlist);
        createReqVO.setBizType(DepositBizTypeEnum.ENTERPRISE_EMISSION.getCode());

        createReqVO.setBizId(String.valueOf(enterpriseEmissionDO.getId()));
        createReqVO.setCreator(enterpriseEmissionDO.getCreator());
        // createReqVO.setTenantId(workshopEmissionDO.getTenantId());
        String content = JsonUtils.toJsonString(enterpriseEmissionChain);
        createReqVO.setContent(content);
        log.info("完成创建企业碳排信息查询: {}, content: {}", enterpriseEmissionChain, content);
        Long depositId = chainService.createDeposit(createReqVO);
        // 更新存证记录信息
        enterpriseEmissionDO.setDepositRecordId(depositId);
        enterpriseEmissionDO.setDepositStatus(DepositStatusEnum.PROCESSING.getCode());
        enterpriseEmissionMapper.updateById(enterpriseEmissionDO);
        return depositId;
    }

    @Override
    @Transactional
    public Integer batchDepositEnterpriseEmission() {
        // 查询所有depositStatus为0（待存证）的数据
        List<EnterpriseEmissionDO> pendingDepositList = enterpriseEmissionMapper.selectListByDepositStatus(DepositStatusEnum.PENDING.getCode());
        
        int successCount = 0;
        for (EnterpriseEmissionDO enterpriseEmissionDO : pendingDepositList) {
            try {
                // 对每条待存证数据执行存证操作
                depositEnterpriseEmission(enterpriseEmissionDO.getId());
                successCount++;
            } catch (Exception e) {
                log.error("批量存证企业碳排放数据失败，ID：{}", enterpriseEmissionDO.getId(), e);
                // 继续处理下一条数据
            }
        }
        
        return successCount;
    }

}
