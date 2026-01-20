package cn.iocoder.yudao.module.carbon.service.productEmission;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.carbon.controller.admin.productEmission.vo.ProductEmissionPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.productEmission.vo.ProductEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.controller.open.productEmission.vo.OpenProductEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.productEmission.ProductEmissionDO;
import cn.iocoder.yudao.module.carbon.dal.mysql.productEmission.ProductEmissionMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.PRODUCT_EMISSION_NOT_EXISTS;

/**
 * 产品碳排放数据 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class ProductEmissionServiceImpl implements ProductEmissionService {

    @Resource
    private ProductEmissionMapper productEmissionMapper;

    @Override
    public Long createProductEmission(ProductEmissionSaveReqVO createReqVO) {
        // 插入
        ProductEmissionDO productEmission = BeanUtils.toBean(createReqVO, ProductEmissionDO.class);
        productEmissionMapper.insert(productEmission);

        // 返回
        return productEmission.getId();
    }

    @Override
    public Long createProductEmissionByOpen(OpenProductEmissionSaveReqVO createReqVO) {
        // 插入
        ProductEmissionDO productEmission = BeanUtils.toBean(createReqVO, ProductEmissionDO.class);
        productEmissionMapper.insert(productEmission);

        // 返回
        return productEmission.getId();
    }

    @Override
    public void updateProductEmission(ProductEmissionSaveReqVO updateReqVO) {
        // 校验存在
        validateProductEmissionExists(updateReqVO.getId());
        // 更新
        ProductEmissionDO updateObj = BeanUtils.toBean(updateReqVO, ProductEmissionDO.class);
        productEmissionMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductEmission(Long id) {
        // 校验存在
        validateProductEmissionExists(id);
        // 删除
        productEmissionMapper.deleteById(id);
    }

    @Override
    public void deleteProductEmissionListByIds(List<Long> ids) {
        // 删除
        productEmissionMapper.deleteByIds(ids);
    }


    private void validateProductEmissionExists(Long id) {
        if (productEmissionMapper.selectById(id) == null) {
            throw exception(PRODUCT_EMISSION_NOT_EXISTS);
        }
    }

    @Override
    public ProductEmissionDO getProductEmission(Long id) {
        return productEmissionMapper.selectById(id);
    }

    @Override
    public PageResult<ProductEmissionDO> getProductEmissionPage(ProductEmissionPageReqVO pageReqVO) {
        return productEmissionMapper.selectPage(pageReqVO);
    }

}
