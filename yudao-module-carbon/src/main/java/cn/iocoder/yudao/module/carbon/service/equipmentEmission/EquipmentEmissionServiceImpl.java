package cn.iocoder.yudao.module.carbon.service.equipmentEmission;

import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.carbon.controller.admin.equipmentEmission.vo.EquipmentEmissionPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.equipmentEmission.vo.EquipmentEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.controller.open.equipmentEmission.vo.OpenEquipmentEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.EmissionDetailDto;
import cn.iocoder.yudao.module.carbon.dal.dataobject.equipmentEmission.EquipmentEmissionDO;
import cn.iocoder.yudao.module.carbon.dal.mysql.equipmentEmission.EquipmentEmissionMapper;
import cn.iocoder.yudao.module.carbon.enums.CarbonEmissionDetailSourceTypeEnum;
import cn.iocoder.yudao.module.carbon.service.emissionDetail.EmissionDetailService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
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
public class EquipmentEmissionServiceImpl implements EquipmentEmissionService {

    @Resource
    private EquipmentEmissionMapper equipmentEmissionMapper;

    @Resource
    private EmissionDetailService emissionDetailService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createEquipmentEmission(EquipmentEmissionSaveReqVO createReqVO) {
        // 插入
        EquipmentEmissionDO equipmentEmission = BeanUtils.toBean(createReqVO, EquipmentEmissionDO.class);
        validateBase(equipmentEmission);
        equipmentEmissionMapper.insert(equipmentEmission);
        // 更新子表
        EmissionDetailDto emissionDetailDto = initEmissionDetail(equipmentEmission);
        emissionDetailService.createEmissionDetailList(emissionDetailDto, createReqVO.getEmissionDetails());

        // 返回
        return equipmentEmission.getId();
    }

    private static EmissionDetailDto initEmissionDetail(EquipmentEmissionDO emissionDO) {
        EmissionDetailDto emissionDetailDto = new EmissionDetailDto();
        emissionDetailDto.setSourceType(CarbonEmissionDetailSourceTypeEnum.CARBON_EMISSION_DETAIL_SOURCE_TYPE_EQUIPMENT.getValue());
        emissionDetailDto.setSourceId(emissionDO.getId());
        emissionDetailDto.setSourceCode(emissionDO.getEquipmentCode());
        emissionDetailDto.setEnterpriseId(emissionDO.getEnterpriseId());
        emissionDetailDto.setEnterpriseCode(emissionDO.getEnterpriseCode());
        emissionDetailDto.setReportDate(emissionDO.getReportDate());
        emissionDetailDto.setReportStartDate(emissionDO.getReportStartDate());
        emissionDetailDto.setReportEndDate(emissionDO.getReportEndDate());
        return emissionDetailDto;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createEquipmentEmissionByOpen(OpenEquipmentEmissionSaveReqVO createReqVO) {
        // 插入
        EquipmentEmissionDO equipmentEmission = BeanUtils.toBean(createReqVO, EquipmentEmissionDO.class);
        validateBase(equipmentEmission);
        equipmentEmissionMapper.insert(equipmentEmission);
        // 更新子表
        emissionDetailService.createEmissionDetailList(initEmissionDetail(equipmentEmission), createReqVO.getEmissionDetails());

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
        emissionDetailService.deleteEmissionDetailList(equipmentEmissionDO.getId(), equipmentEmissionDO.getEquipmentCode(), CarbonEmissionDetailSourceTypeEnum.CARBON_EMISSION_DETAIL_SOURCE_TYPE_EQUIPMENT.getValue());

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteEquipmentEmissionListByIds(List<Long> ids) {
        ids.forEach(id -> {
            // 校验存在
            EquipmentEmissionDO equipmentEmissionDO = validateEquipmentEmissionExists(id);
            emissionDetailService.deleteEmissionDetailList(equipmentEmissionDO.getId(), equipmentEmissionDO.getEquipmentCode(), CarbonEmissionDetailSourceTypeEnum.CARBON_EMISSION_DETAIL_SOURCE_TYPE_EQUIPMENT.getValue());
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

}
