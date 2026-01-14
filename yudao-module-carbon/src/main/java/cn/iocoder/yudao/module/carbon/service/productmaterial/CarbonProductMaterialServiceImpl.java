package cn.iocoder.yudao.module.carbon.service.productmaterial;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.carbon.controller.admin.productmaterial.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.productmaterial.CarbonProductMaterialDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.carbon.dal.mysql.productmaterial.CarbonProductMaterialMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.*;

/**
 * 产品-物料关联 Service 实现类
 *
 * @author 陈虎
 */
@Service
@Validated
public class CarbonProductMaterialServiceImpl implements CarbonProductMaterialService {

    @Resource
    private CarbonProductMaterialMapper productMaterialMapper;

    @Override
    public Long createProductMaterial(CarbonProductMaterialSaveReqVO createReqVO) {
        // 插入
        CarbonProductMaterialDO productMaterial = BeanUtils.toBean(createReqVO, CarbonProductMaterialDO.class);
        productMaterialMapper.insert(productMaterial);

        // 返回
        return productMaterial.getId();
    }

    @Override
    public void updateProductMaterial(CarbonProductMaterialSaveReqVO updateReqVO) {
        // 校验存在
        validateProductMaterialExists(updateReqVO.getId());
        // 更新
        CarbonProductMaterialDO updateObj = BeanUtils.toBean(updateReqVO, CarbonProductMaterialDO.class);
        productMaterialMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductMaterial(Long id) {
        // 校验存在
        validateProductMaterialExists(id);
        // 删除
        productMaterialMapper.deleteById(id);
    }

    @Override
        public void deleteProductMaterialListByIds(List<Long> ids) {
        // 删除
        productMaterialMapper.deleteByIds(ids);
        }


    private void validateProductMaterialExists(Long id) {
        if (productMaterialMapper.selectById(id) == null) {
            throw exception(PRODUCT_MATERIAL_NOT_EXISTS);
        }
    }

    @Override
    public CarbonProductMaterialDO getProductMaterial(Long id) {
        return productMaterialMapper.selectById(id);
    }

    @Override
    public PageResult<CarbonProductMaterialDO> getProductMaterialPage(CarbonProductMaterialPageReqVO pageReqVO) {
        return productMaterialMapper.selectPage(pageReqVO);
    }

}