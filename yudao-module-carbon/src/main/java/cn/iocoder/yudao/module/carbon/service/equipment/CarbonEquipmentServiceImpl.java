package cn.iocoder.yudao.module.carbon.service.equipment;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.time.LocalDateTime;
import cn.iocoder.yudao.module.carbon.controller.admin.equipment.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.equipment.CarbonEquipmentDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.carbon.dal.mysql.equipment.CarbonEquipmentMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.*;

/**
 * 设备信息 Service 实现类
 *
 * @author 陈虎
 */
@Service
@Validated
public class CarbonEquipmentServiceImpl implements CarbonEquipmentService {

    @Resource
    private CarbonEquipmentMapper equipmentMapper;

    @Override
    public Long createEquipment(CarbonEquipmentSaveReqVO createReqVO) {
        // 插入
        CarbonEquipmentDO equipment = BeanUtils.toBean(createReqVO, CarbonEquipmentDO.class);
        equipmentMapper.insert(equipment);

        // 返回
        return equipment.getId();
    }

    @Override
    public void updateEquipment(CarbonEquipmentSaveReqVO updateReqVO) {
        // 校验存在
        validateEquipmentExists(updateReqVO.getId());
        // 更新
        CarbonEquipmentDO updateObj = BeanUtils.toBean(updateReqVO, CarbonEquipmentDO.class);
        equipmentMapper.updateById(updateObj);
    }

    @Override
    public void deleteEquipment(Long id) {
        // 校验存在
        validateEquipmentExists(id);
        // 删除
        equipmentMapper.deleteById(id);
    }

    @Override
        public void deleteEquipmentListByIds(List<Long> ids) {
        // 删除
        equipmentMapper.deleteByIds(ids);
        }


    private void validateEquipmentExists(Long id) {
        if (equipmentMapper.selectById(id) == null) {
            throw exception(EQUIPMENT_NOT_EXISTS);
        }
    }

    @Override
    public CarbonEquipmentDO getEquipment(Long id) {
        return equipmentMapper.selectById(id);
    }

    @Override
    public PageResult<CarbonEquipmentDO> getEquipmentPage(CarbonEquipmentPageReqVO pageReqVO) {
        return equipmentMapper.selectPage(pageReqVO);
    }

   // ----------------- 复合更新与查询 -----------------

    @Override
    public void updateChainInfo(CarbonEquipmentChainUpdateReqVO reqVO) {
        validateEquipmentExists(reqVO.getId());
        CarbonEquipmentDO updateObj = CarbonEquipmentDO.builder().build();
        BeanUtils.toBean(updateObj, CarbonEquipmentChainUpdateReqVO.class);
        equipmentMapper.updateById(updateObj);
    }

    @Override
    public CarbonEquipmentChainInfoRespVO getChainInfo(Long id) {
        CarbonEquipmentDO equipment = equipmentMapper.selectById(id);
        if (equipment == null) {
            throw exception(EQUIPMENT_NOT_EXISTS);
        }
        CarbonEquipmentChainInfoRespVO resp = new CarbonEquipmentChainInfoRespVO();
        resp.setId(equipment.getId());
        resp.setDataSource(equipment.getDataSource());
        resp.setBlockHash(equipment.getBlockHash());
        resp.setChainStatus(equipment.getChainStatus());
        resp.setChainTransactionId(equipment.getChainTransactionId());
        resp.setChainTime(equipment.getChainTime());
        return resp;
    }

}