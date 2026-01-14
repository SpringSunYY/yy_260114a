package cn.iocoder.yudao.module.carbon.service.measureunit;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.carbon.controller.admin.measureunit.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.measureunit.CarbonMeasureUnitDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.carbon.dal.mysql.measureunit.CarbonMeasureUnitMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.*;

/**
 * 计量单位 Service 实现类
 *
 * @author 陈虎
 */
@Service
@Validated
public class CarbonMeasureUnitServiceImpl implements CarbonMeasureUnitService {

    @Resource
    private CarbonMeasureUnitMapper measureUnitMapper;

    @Override
    public Long createMeasureUnit(CarbonMeasureUnitSaveReqVO createReqVO) {
        // 插入
        CarbonMeasureUnitDO measureUnit = BeanUtils.toBean(createReqVO, CarbonMeasureUnitDO.class);
        measureUnitMapper.insert(measureUnit);

        // 返回
        return measureUnit.getId();
    }

    @Override
    public void updateMeasureUnit(CarbonMeasureUnitSaveReqVO updateReqVO) {
        // 校验存在
        validateMeasureUnitExists(updateReqVO.getId());
        // 更新
        CarbonMeasureUnitDO updateObj = BeanUtils.toBean(updateReqVO, CarbonMeasureUnitDO.class);
        measureUnitMapper.updateById(updateObj);
    }

    @Override
    public void deleteMeasureUnit(Long id) {
        // 校验存在
        validateMeasureUnitExists(id);
        // 删除
        measureUnitMapper.deleteById(id);
    }

    @Override
        public void deleteMeasureUnitListByIds(List<Long> ids) {
        // 删除
        measureUnitMapper.deleteByIds(ids);
        }


    private void validateMeasureUnitExists(Long id) {
        if (measureUnitMapper.selectById(id) == null) {
            throw exception(MEASURE_UNIT_NOT_EXISTS);
        }
    }

    @Override
    public CarbonMeasureUnitDO getMeasureUnit(Long id) {
        return measureUnitMapper.selectById(id);
    }

    @Override
    public PageResult<CarbonMeasureUnitDO> getMeasureUnitPage(CarbonMeasureUnitPageReqVO pageReqVO) {
        return measureUnitMapper.selectPage(pageReqVO);
    }

}