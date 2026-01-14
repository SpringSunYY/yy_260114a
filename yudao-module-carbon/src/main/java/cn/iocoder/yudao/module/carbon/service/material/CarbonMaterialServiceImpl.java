package cn.iocoder.yudao.module.carbon.service.material;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.carbon.controller.admin.material.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.material.CarbonMaterialDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.carbon.dal.mysql.material.CarbonMaterialMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.*;

/**
 * 物料基础信息 Service 实现类
 *
 * @author 陈虎
 */
@Service
@Validated
public class CarbonMaterialServiceImpl implements CarbonMaterialService {

    @Resource
    private CarbonMaterialMapper materialMapper;

    @Override
    public Long createMaterial(CarbonMaterialSaveReqVO createReqVO) {
        // 插入
        CarbonMaterialDO material = BeanUtils.toBean(createReqVO, CarbonMaterialDO.class);
        materialMapper.insert(material);

        // 返回
        return material.getId();
    }

    @Override
    public void updateMaterial(CarbonMaterialSaveReqVO updateReqVO) {
        // 校验存在
        validateMaterialExists(updateReqVO.getId());
        // 更新
        CarbonMaterialDO updateObj = BeanUtils.toBean(updateReqVO, CarbonMaterialDO.class);
        materialMapper.updateById(updateObj);
    }

    @Override
    public void deleteMaterial(Long id) {
        // 校验存在
        validateMaterialExists(id);
        // 删除
        materialMapper.deleteById(id);
    }

    @Override
        public void deleteMaterialListByIds(List<Long> ids) {
        // 删除
        materialMapper.deleteByIds(ids);
        }


    private void validateMaterialExists(Long id) {
        if (materialMapper.selectById(id) == null) {
            throw exception(MATERIAL_NOT_EXISTS);
        }
    }

    @Override
    public CarbonMaterialDO getMaterial(Long id) {
        return materialMapper.selectById(id);
    }

    @Override
    public PageResult<CarbonMaterialDO> getMaterialPage(CarbonMaterialPageReqVO pageReqVO) {
        return materialMapper.selectPage(pageReqVO);
    }

}