package cn.iocoder.yudao.module.carbon.service.energytype;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.carbon.controller.admin.energytype.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.energytype.CarbonEnergyTypeDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.carbon.dal.mysql.energytype.CarbonEnergyTypeMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.*;

/**
 * 能源类型字典 Service 实现类
 *
 * @author 陈虎
 */
@Service
@Validated
public class CarbonEnergyTypeServiceImpl implements CarbonEnergyTypeService {

    @Resource
    private CarbonEnergyTypeMapper energyTypeMapper;

    @Override
    public Long createEnergyType(CarbonEnergyTypeSaveReqVO createReqVO) {
        // 插入
        CarbonEnergyTypeDO energyType = BeanUtils.toBean(createReqVO, CarbonEnergyTypeDO.class);
        energyTypeMapper.insert(energyType);

        // 返回
        return energyType.getId();
    }

    @Override
    public void updateEnergyType(CarbonEnergyTypeSaveReqVO updateReqVO) {
        // 校验存在
        validateEnergyTypeExists(updateReqVO.getId());
        // 更新
        CarbonEnergyTypeDO updateObj = BeanUtils.toBean(updateReqVO, CarbonEnergyTypeDO.class);
        energyTypeMapper.updateById(updateObj);
    }

    @Override
    public void deleteEnergyType(Long id) {
        // 校验存在
        validateEnergyTypeExists(id);
        // 删除
        energyTypeMapper.deleteById(id);
    }

    @Override
        public void deleteEnergyTypeListByIds(List<Long> ids) {
        // 删除
        energyTypeMapper.deleteByIds(ids);
        }


    private void validateEnergyTypeExists(Long id) {
        if (energyTypeMapper.selectById(id) == null) {
            throw exception(ENERGY_TYPE_NOT_EXISTS);
        }
    }

    @Override
    public CarbonEnergyTypeDO getEnergyType(Long id) {
        return energyTypeMapper.selectById(id);
    }

    @Override
    public PageResult<CarbonEnergyTypeDO> getEnergyTypePage(CarbonEnergyTypePageReqVO pageReqVO) {
        return energyTypeMapper.selectPage(pageReqVO);
    }

}