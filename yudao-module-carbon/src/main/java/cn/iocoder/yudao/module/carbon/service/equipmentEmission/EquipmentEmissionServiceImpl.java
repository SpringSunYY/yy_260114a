package cn.iocoder.yudao.module.carbon.service.equipmentEmission;

import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.carbon.controller.admin.equipmentEmission.vo.EquipmentEmissionPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.equipmentEmission.vo.EquipmentEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.workshopEmission.vo.WorkshopEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.equipmentEmission.EquipmentEmissionDO;
import cn.iocoder.yudao.module.carbon.dal.mysql.equipmentEmission.EquipmentEmissionMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.EQUIPMENT_EMISSION_NOT_EXISTS;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.WORKSHOP_EMISSION_REPORT_DATE_ERROR;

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

    @Override
    public Long createEquipmentEmission(EquipmentEmissionSaveReqVO createReqVO) {
        validateBase(createReqVO);
        // 插入
        EquipmentEmissionDO equipmentEmission = BeanUtils.toBean(createReqVO, EquipmentEmissionDO.class);
        equipmentEmissionMapper.insert(equipmentEmission);

        // 返回
        return equipmentEmission.getId();
    }

    private static void validateBase(EquipmentEmissionSaveReqVO createReqVO) {
        //基础校验
        if (ObjectUtil.isNotNull(createReqVO.getReportStartDate()) && ObjectUtil.isNotNull(createReqVO.getReportEndDate())) {
            //判断开始时间是否小于结束时间
            if (createReqVO.getReportStartDate().isAfter(createReqVO.getReportEndDate())) {
                throw exception(WORKSHOP_EMISSION_REPORT_DATE_ERROR);
            }
        }
    }

    @Override
    public void updateEquipmentEmission(EquipmentEmissionSaveReqVO updateReqVO) {
        validateBase(updateReqVO);
        // 校验存在
        validateEquipmentEmissionExists(updateReqVO.getId());
        // 更新
        EquipmentEmissionDO updateObj = BeanUtils.toBean(updateReqVO, EquipmentEmissionDO.class);
        equipmentEmissionMapper.updateById(updateObj);
    }

    @Override
    public void deleteEquipmentEmission(Long id) {
        // 校验存在
        validateEquipmentEmissionExists(id);
        // 删除
        equipmentEmissionMapper.deleteById(id);
    }

    @Override
    public void deleteEquipmentEmissionListByIds(List<Long> ids) {
        // 删除
        equipmentEmissionMapper.deleteByIds(ids);
    }


    private void validateEquipmentEmissionExists(Long id) {
        if (equipmentEmissionMapper.selectById(id) == null) {
            throw exception(EQUIPMENT_EMISSION_NOT_EXISTS);
        }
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
