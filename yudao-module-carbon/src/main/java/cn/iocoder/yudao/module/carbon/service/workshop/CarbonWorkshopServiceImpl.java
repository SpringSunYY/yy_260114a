package cn.iocoder.yudao.module.carbon.service.workshop;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.carbon.controller.admin.workshop.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.workshop.CarbonWorkshopDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.carbon.dal.mysql.workshop.CarbonWorkshopMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.*;

/**
 * 车间信息 Service 实现类
 *
 * @author 陈虎
 */
@Service
@Validated
public class CarbonWorkshopServiceImpl implements CarbonWorkshopService {

    @Resource
    private CarbonWorkshopMapper workshopMapper;

    @Override
    public Long createWorkshop(CarbonWorkshopSaveReqVO createReqVO) {
        // 插入
        CarbonWorkshopDO workshop = BeanUtils.toBean(createReqVO, CarbonWorkshopDO.class);
        workshopMapper.insert(workshop);

        // 返回
        return workshop.getId();
    }

    @Override
    public void updateWorkshop(CarbonWorkshopSaveReqVO updateReqVO) {
        // 校验存在
        validateWorkshopExists(updateReqVO.getId());
        // 更新
        CarbonWorkshopDO updateObj = BeanUtils.toBean(updateReqVO, CarbonWorkshopDO.class);
        workshopMapper.updateById(updateObj);
    }

    @Override
    public void deleteWorkshop(Long id) {
        // 校验存在
        validateWorkshopExists(id);
        // 删除
        workshopMapper.deleteById(id);
    }

    @Override
        public void deleteWorkshopListByIds(List<Long> ids) {
        // 删除
        workshopMapper.deleteByIds(ids);
        }


    private void validateWorkshopExists(Long id) {
        if (workshopMapper.selectById(id) == null) {
            throw exception(WORKSHOP_NOT_EXISTS);
        }
    }

    @Override
    public CarbonWorkshopDO getWorkshop(Long id) {
        return workshopMapper.selectById(id);
    }

    @Override
    public PageResult<CarbonWorkshopDO> getWorkshopPage(CarbonWorkshopPageReqVO pageReqVO) {
        return workshopMapper.selectPage(pageReqVO);
    }

}