package cn.iocoder.yudao.module.carbon.service.product;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.carbon.controller.admin.product.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.product.CarbonProductDO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.productmaterial.CarbonProductMaterialDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.carbon.dal.mysql.product.CarbonProductMapper;
import cn.iocoder.yudao.module.carbon.dal.mysql.productmaterial.CarbonProductMaterialMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.*;

/**
 * 产品信息 Service 实现类
 *
 * @author 陈虎
 */
@Service
@Validated
public class CarbonProductServiceImpl implements CarbonProductService {

    @Resource
    private CarbonProductMapper productMapper;
    @Resource
    private CarbonProductMaterialMapper productMaterialMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProduct(CarbonProductSaveReqVO createReqVO) {
        // 插入
        CarbonProductDO product = BeanUtils.toBean(createReqVO, CarbonProductDO.class);
        productMapper.insert(product);


        // 插入子表
        createProductMaterialList(product.getId(), createReqVO.getProductMaterials());
        // 返回
        return product.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProduct(CarbonProductSaveReqVO updateReqVO) {
        // 校验存在
        validateProductExists(updateReqVO.getId());
        // 更新
        CarbonProductDO updateObj = BeanUtils.toBean(updateReqVO, CarbonProductDO.class);
        productMapper.updateById(updateObj);

        // 更新子表
        updateProductMaterialList(updateReqVO.getId(), updateReqVO.getProductMaterials());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProduct(Long id) {
        // 校验存在
        validateProductExists(id);
        // 删除
        productMapper.deleteById(id);

        // 删除子表
        deleteProductMaterialByProductId(id);
    }

    @Override
        @Transactional(rollbackFor = Exception.class)
    public void deleteProductListByIds(List<Long> ids) {
        // 删除
        productMapper.deleteByIds(ids);
    
    // 删除子表
            deleteProductMaterialByProductIds(ids);
    }


    private void validateProductExists(Long id) {
        if (productMapper.selectById(id) == null) {
            throw exception(PRODUCT_NOT_EXISTS);
        }
    }

    @Override
    public CarbonProductDO getProduct(Long id) {
        return productMapper.selectById(id);
    }

    @Override
    public PageResult<CarbonProductDO> getProductPage(CarbonProductPageReqVO pageReqVO) {
        return productMapper.selectPage(pageReqVO);
    }

    // ==================== 子表（产品-物料关联） ====================

    @Override
    public List<CarbonProductMaterialDO> getProductMaterialListByProductId(Long productId) {
        return productMaterialMapper.selectListByProductId(productId);
    }

    private void createProductMaterialList(Long productId, List<CarbonProductMaterialDO> list) {
        list.forEach(o -> o.setProductId(productId).clean());
        productMaterialMapper.insertBatch(list);
    }

    private void updateProductMaterialList(Long productId, List<CarbonProductMaterialDO> list) {
	    list.forEach(o -> o.setProductId(productId).clean());
	    List<CarbonProductMaterialDO> oldList = productMaterialMapper.selectListByProductId(productId);
	    List<List<CarbonProductMaterialDO>> diffList = diffList(oldList, list, (oldVal, newVal) -> {
            boolean same = ObjectUtil.equal(oldVal.getId(), newVal.getId());
            if (same) {
                newVal.setId(oldVal.getId()).clean(); // 解决更新情况下：updateTime 不更新
            }
            return same;
	    });

	    // 第二步，批量添加、修改、删除
	    if (CollUtil.isNotEmpty(diffList.get(0))) {
	        productMaterialMapper.insertBatch(diffList.get(0));
	    }
	    if (CollUtil.isNotEmpty(diffList.get(1))) {
	        productMaterialMapper.updateBatch(diffList.get(1));
	    }
	    if (CollUtil.isNotEmpty(diffList.get(2))) {
	        productMaterialMapper.deleteByIds(convertList(diffList.get(2), CarbonProductMaterialDO::getId));
	    }
    }

    private void deleteProductMaterialByProductId(Long productId) {
        productMaterialMapper.deleteByProductId(productId);
    }

	private void deleteProductMaterialByProductIds(List<Long> productIds) {
        productMaterialMapper.deleteByProductIds(productIds);
	}

}