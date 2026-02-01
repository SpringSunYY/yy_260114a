package cn.iocoder.yudao.module.carbon.service.equipmentEmission;

import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo.DepositCreateReqVO;
import cn.iocoder.yudao.module.antchain.service.chain.ChainService;
import cn.iocoder.yudao.module.carbon.controller.admin.equipmentEmission.vo.EquipmentEmissionPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.equipmentEmission.vo.EquipmentEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.api.equipmentEmission.vo.EquipmentEmissionApiReqVO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.CarbonEmissionDetailBaseDTO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.CarbonEmissionDetailDTO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.emissionDetail.EmissionDetailChainDTO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.equipmentEmission.EquipmentEmissionChainDTO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.emissionDetail.EmissionDetailDO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.equipmentEmission.EquipmentEmissionDO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.productEmission.ProductEmissionDO;
import cn.iocoder.yudao.module.carbon.dal.mysql.equipmentEmission.EquipmentEmissionMapper;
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
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.EQUIPMENT_EMISSION_NOT_EXISTS;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.EQUIPMENT_EMISSION_REPORT_DATE_ERROR;

/**
 * 设备碳排放数据 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
@Slf4j
public class EquipmentEmissionServiceImpl implements EquipmentEmissionService {

    @Resource
    private EquipmentEmissionMapper equipmentEmissionMapper;

    @Resource
    private EmissionDetailService emissionDetailService;

    @Resource
    private ChainService chainService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createEquipmentEmission(EquipmentEmissionSaveReqVO createReqVO) {
        // 插入
        EquipmentEmissionDO equipmentEmission = BeanUtils.toBean(createReqVO, EquipmentEmissionDO.class);
        validateBase(equipmentEmission);
        equipmentEmission.setDepositStatus(DepositStatusEnum.PENDING.getCode());
        equipmentEmissionMapper.insert(equipmentEmission);
        // 更新子表
        CarbonEmissionDetailBaseDTO emissionDetailDto = initEmissionDetail(equipmentEmission);

        emissionDetailService.createEmissionDetailList(emissionDetailDto, createReqVO.getEmissionDetails());

        // 返回
        return equipmentEmission.getId();
    }

    private static CarbonEmissionDetailBaseDTO initEmissionDetail(EquipmentEmissionDO emissionDO) {
        CarbonEmissionDetailBaseDTO emissionDetailDTO = new CarbonEmissionDetailBaseDTO();
        emissionDetailDTO.setSourceType(CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_EQUIPMENT.getValue());
        emissionDetailDTO.setSourceId(emissionDO.getId());
        emissionDetailDTO.setSourceCode(emissionDO.getEquipmentCode());
        emissionDetailDTO.setEnterpriseId(emissionDO.getEnterpriseId());
        emissionDetailDTO.setEnterpriseCode(emissionDO.getEnterpriseCode());
        emissionDetailDTO.setReportDate(emissionDO.getReportDate());
        emissionDetailDTO.setReportStartDate(emissionDO.getReportStartDate());
        emissionDetailDTO.setReportEndDate(emissionDO.getReportEndDate());
        return emissionDetailDTO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createEquipmentEmissionByApi(EquipmentEmissionApiReqVO createReqVO) {
        // 插入
        EquipmentEmissionDO equipmentEmission = BeanUtils.toBean(createReqVO, EquipmentEmissionDO.class);
        validateBase(equipmentEmission);
        equipmentEmission.setDepositStatus(DepositStatusEnum.PENDING.getCode());
        equipmentEmissionMapper.insert(equipmentEmission);
        List<CarbonEmissionDetailDTO> detailDTOList = createReqVO.getEmissionDetails().stream().map(
                emissionDetail -> {
                    CarbonEmissionDetailDTO emissionDetailDTO = new CarbonEmissionDetailDTO();
                    BeanUtils.copyProperties(emissionDetail, emissionDetailDTO);
                    emissionDetailDTO.setSourceType(CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_EQUIPMENT.getValue());
                    return emissionDetailDTO;
                }
        ).toList();
        // 更新子表
        emissionDetailService.createEmissionDetailList(initEmissionDetail(equipmentEmission), detailDTOList);

        // 返回
        return equipmentEmission.getId();
    }

    private static void validateBase(EquipmentEmissionDO emissionDO) {
        //基础校验
        if (ObjectUtil.isNotNull(emissionDO.getReportStartDate()) && ObjectUtil.isNotNull(emissionDO.getReportEndDate())) {
            //判断开始时间是否小于结束时间
            if (emissionDO.getReportStartDate().isAfter(emissionDO.getReportEndDate())) {
                throw exception(EQUIPMENT_EMISSION_REPORT_DATE_ERROR);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateEquipmentEmission(EquipmentEmissionSaveReqVO updateReqVO) {
        // 校验存在
        validateEquipmentEmissionExists(updateReqVO.getId());
        // 更新
        EquipmentEmissionDO updateObj = BeanUtils.toBean(updateReqVO, EquipmentEmissionDO.class);
        validateBase(updateObj);
        // 更新子表
        emissionDetailService.updateEmissionDetailList(initEmissionDetail(updateObj), updateReqVO.getEmissionDetails());

        equipmentEmissionMapper.updateById(updateObj);
    }

    @Override
    public void deleteEquipmentEmission(Long id) {
        // 校验存在
        EquipmentEmissionDO equipmentEmissionDO = validateEquipmentEmissionExists(id);
        // 删除
        equipmentEmissionMapper.deleteById(id);
        emissionDetailService.deleteEmissionDetailList(equipmentEmissionDO.getId(), equipmentEmissionDO.getEquipmentCode(), CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_EQUIPMENT.getValue());

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteEquipmentEmissionListByIds(List<Long> ids) {
        ids.forEach(id -> {
            // 校验存在
            EquipmentEmissionDO equipmentEmissionDO = validateEquipmentEmissionExists(id);
            emissionDetailService.deleteEmissionDetailList(equipmentEmissionDO.getId(), equipmentEmissionDO.getEquipmentCode(), CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_EQUIPMENT.getValue());
        });
        // 删除
        equipmentEmissionMapper.deleteByIds(ids);
    }


    private EquipmentEmissionDO validateEquipmentEmissionExists(Long id) {
        EquipmentEmissionDO equipmentEmissionDO = equipmentEmissionMapper.selectById(id);
        if (equipmentEmissionDO == null) {
            throw exception(EQUIPMENT_EMISSION_NOT_EXISTS);
        }
        return equipmentEmissionDO;
    }

    @Override
    public EquipmentEmissionDO getEquipmentEmission(Long id) {
        return equipmentEmissionMapper.selectById(id);
    }

    @Override
    public PageResult<EquipmentEmissionDO> getEquipmentEmissionPage(EquipmentEmissionPageReqVO pageReqVO) {
        return equipmentEmissionMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional
    public Long depositEquipmentEmission(Long id) {
        DepositCreateReqVO createReqVO = new DepositCreateReqVO();
        EquipmentEmissionDO equipmentEmissionDO = validateEquipmentEmissionExists(id);
        List<EmissionDetailChainDTO> detailsDTOlist = new ArrayList<EmissionDetailChainDTO>();
        EquipmentEmissionChainDTO equipmentEmissionChain = BeanUtils.toBean(equipmentEmissionDO, EquipmentEmissionChainDTO.class);
        // 获取碳排放明细
        List<EmissionDetailDO> details = emissionDetailService.getEmissionDetailList(equipmentEmissionDO.getId(), equipmentEmissionDO.getEquipmentCode(), CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_EQUIPMENT.getValue());
        details.forEach(emissionDetailDO -> {
            EmissionDetailChainDTO emissionDetailDTO = BeanUtils.toBean(emissionDetailDO, EmissionDetailChainDTO.class);
            // 添加到存证内容WorkshopEmissionDO的details中
            detailsDTOlist.add(emissionDetailDTO);
        });
        equipmentEmissionChain.setEmissionDetails(detailsDTOlist);
        createReqVO.setBizType(DepositBizTypeEnum.EQUIPMENT_EMISSION.getCode());

        createReqVO.setBizId(String.valueOf(equipmentEmissionDO.getId()));
        createReqVO.setCreator(equipmentEmissionDO.getCreator());
        // createReqVO.setTenantId(workshopEmissionDO.getTenantId());
        String content = JsonUtils.toJsonString(equipmentEmissionChain);
        createReqVO.setContent(content);
        log.info("完成创建设备碳排信息查询: {}, content: {}", equipmentEmissionChain, content);
        Long depositId = chainService.createDeposit(createReqVO);
        // 更新存证记录信息
        equipmentEmissionDO.setDepositRecordId(depositId);
        equipmentEmissionDO.setDepositStatus(DepositStatusEnum.PROCESSING.getCode());
        equipmentEmissionMapper.updateById(equipmentEmissionDO);
        return depositId;
    }

    @Override
    @Transactional
    public Integer batchDepositEquipmentEmission() {
        // 查询所有depositStatus为0（待存证）的数据
        List<EquipmentEmissionDO> pendingDepositList = equipmentEmissionMapper.selectListByDepositStatus(DepositStatusEnum.PENDING.getCode());
        
        int successCount = 0;
        for (EquipmentEmissionDO equipmentEmissionDO : pendingDepositList) {
            try {
                // 对每条待存证数据执行存证操作
                depositEquipmentEmission(equipmentEmissionDO.getId());
                successCount++;
            } catch (Exception e) {
                log.error("批量存证设备碳排放数据失败，ID：{}", equipmentEmissionDO.getId(), e);
                // 继续处理下一条数据
            }
        }
        
        return successCount;
    }

}
