package cn.iocoder.yudao.module.carbon.service.energydetail;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.carbon.controller.admin.energydetail.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.energydata.CarbonEnergyDetailDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.carbon.dal.mysql.energydata.CarbonEnergyDetailMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.*;

/**
 * 能源数据详情 Service 实现类
 *
 * @author 陈虎
 */
@Service
@Validated
public class CarbonEnergyDetailServiceImpl implements CarbonEnergyDetailService {

    @Resource
    private CarbonEnergyDetailMapper energyDetailMapper;

    @Override
    public Long createEnergyDetail(CarbonEnergyDetailSaveReqVO createReqVO) {
        // 插入
        CarbonEnergyDetailDO energyDetail = BeanUtils.toBean(createReqVO, CarbonEnergyDetailDO.class);
        energyDetailMapper.insert(energyDetail);

        // 返回
        return energyDetail.getId();
    }

    @Override
    public void updateEnergyDetail(CarbonEnergyDetailSaveReqVO updateReqVO) {
        // 校验存在
        validateEnergyDetailExists(updateReqVO.getId());
        // 更新
        CarbonEnergyDetailDO updateObj = BeanUtils.toBean(updateReqVO, CarbonEnergyDetailDO.class);
        energyDetailMapper.updateById(updateObj);
    }

    @Override
    public void deleteEnergyDetail(Long id) {
        // 校验存在
        validateEnergyDetailExists(id);
        // 删除
        energyDetailMapper.deleteById(id);
    }

    @Override
        public void deleteEnergyDetailListByIds(List<Long> ids) {
        // 删除
        energyDetailMapper.deleteByIds(ids);
        }


    private void validateEnergyDetailExists(Long id) {
        if (energyDetailMapper.selectById(id) == null) {
            throw exception(ENERGY_DETAIL_NOT_EXISTS);
        }
    }

    @Override
    public CarbonEnergyDetailDO getEnergyDetail(Long id) {
        return energyDetailMapper.selectById(id);
    }

    @Override
    public PageResult<CarbonEnergyDetailDO> getEnergyDetailPage(CarbonEnergyDetailPageReqVO pageReqVO) {
        return energyDetailMapper.selectPage(pageReqVO);
    }

}