package cn.iocoder.yudao.module.carbon.service.energydata;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.carbon.controller.admin.energydata.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.energydata.CarbonEnergyDataDO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.energydata.CarbonEnergyDetailDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.carbon.dal.mysql.energydata.CarbonEnergyDataMapper;
import cn.iocoder.yudao.module.carbon.dal.mysql.energydata.CarbonEnergyDetailMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.*;

/**
 * 能源数据 Service 实现类
 *
 * @author 陈虎
 */
@Service
@Validated
public class CarbonEnergyDataServiceImpl implements CarbonEnergyDataService {

    @Resource
    private CarbonEnergyDataMapper energyDataMapper;
    @Resource
    private CarbonEnergyDetailMapper energyDetailMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createEnergyData(CarbonEnergyDataSaveReqVO createReqVO) {
        // 插入
        CarbonEnergyDataDO energyData = BeanUtils.toBean(createReqVO, CarbonEnergyDataDO.class);
        energyDataMapper.insert(energyData);


        // 插入子表
        createEnergyDetailList(energyData.getId(), createReqVO.getEnergyDetails());
        // 返回
        return energyData.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateEnergyData(CarbonEnergyDataSaveReqVO updateReqVO) {
        // 校验存在
        validateEnergyDataExists(updateReqVO.getId());
        // 更新
        CarbonEnergyDataDO updateObj = BeanUtils.toBean(updateReqVO, CarbonEnergyDataDO.class);
        energyDataMapper.updateById(updateObj);

        // 更新子表
        updateEnergyDetailList(updateReqVO.getId(), updateReqVO.getEnergyDetails());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteEnergyData(Long id) {
        // 校验存在
        validateEnergyDataExists(id);
        // 删除
        energyDataMapper.deleteById(id);

        // 删除子表
        deleteEnergyDetailByEnergyDataId(id);
    }

    @Override
        @Transactional(rollbackFor = Exception.class)
    public void deleteEnergyDataListByIds(List<Long> ids) {
        // 删除
        energyDataMapper.deleteByIds(ids);
    
    // 删除子表
            deleteEnergyDetailByEnergyDataIds(ids);
    }


    private void validateEnergyDataExists(Long id) {
        if (energyDataMapper.selectById(id) == null) {
            throw exception(ENERGY_DATA_NOT_EXISTS);
        }
    }

    @Override
    public CarbonEnergyDataDO getEnergyData(Long id) {
        return energyDataMapper.selectById(id);
    }

    @Override
    public PageResult<CarbonEnergyDataDO> getEnergyDataPage(CarbonEnergyDataPageReqVO pageReqVO) {
        return energyDataMapper.selectPage(pageReqVO);
    }

    // ==================== 子表（能源数据详情） ====================

    @Override
    public List<CarbonEnergyDetailDO> getEnergyDetailListByEnergyDataId(Long energyDataId) {
        return energyDetailMapper.selectListByEnergyDataId(energyDataId);
    }

    private void createEnergyDetailList(Long energyDataId, List<CarbonEnergyDetailDO> list) {
        list.forEach(o -> o.setEnergyDataId(energyDataId).clean());
        energyDetailMapper.insertBatch(list);
    }

    private void updateEnergyDetailList(Long energyDataId, List<CarbonEnergyDetailDO> list) {
	    list.forEach(o -> o.setEnergyDataId(energyDataId).clean());
	    List<CarbonEnergyDetailDO> oldList = energyDetailMapper.selectListByEnergyDataId(energyDataId);
	    List<List<CarbonEnergyDetailDO>> diffList = diffList(oldList, list, (oldVal, newVal) -> {
            boolean same = ObjectUtil.equal(oldVal.getId(), newVal.getId());
            if (same) {
                newVal.setId(oldVal.getId()).clean(); // 解决更新情况下：updateTime 不更新
            }
            return same;
	    });

	    // 第二步，批量添加、修改、删除
	    if (CollUtil.isNotEmpty(diffList.get(0))) {
	        energyDetailMapper.insertBatch(diffList.get(0));
	    }
	    if (CollUtil.isNotEmpty(diffList.get(1))) {
	        energyDetailMapper.updateBatch(diffList.get(1));
	    }
	    if (CollUtil.isNotEmpty(diffList.get(2))) {
	        energyDetailMapper.deleteByIds(convertList(diffList.get(2), CarbonEnergyDetailDO::getId));
	    }
    }

    private void deleteEnergyDetailByEnergyDataId(Long energyDataId) {
        energyDetailMapper.deleteByEnergyDataId(energyDataId);
    }

	private void deleteEnergyDetailByEnergyDataIds(List<Long> energyDataIds) {
        energyDetailMapper.deleteByEnergyDataIds(energyDataIds);
	}

}