package cn.iocoder.yudao.module.carbon.service.productEmission;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.carbon.controller.admin.productEmission.vo.ProductEmissionPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.productEmission.vo.ProductEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.controller.open.productEmission.vo.OpenProductEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.EmissionDetailDto;
import cn.iocoder.yudao.module.carbon.dal.dataobject.productEmission.ProductEmissionDO;
import cn.iocoder.yudao.module.carbon.dal.mysql.productEmission.ProductEmissionMapper;
import cn.iocoder.yudao.module.carbon.enums.CarbonEmissionDetailSourceTypeEnum;
import cn.iocoder.yudao.module.carbon.service.emissionDetail.EmissionDetailService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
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

    @Resource
    private EmissionDetailService emissionDetailService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProductEmission(ProductEmissionSaveReqVO createReqVO) {
        // 插入
        ProductEmissionDO productEmission = BeanUtils.toBean(createReqVO, ProductEmissionDO.class);
        productEmissionMapper.insert(productEmission);
        // 更新子表
        emissionDetailService.createEmissionDetailList(initEmissionDetail(productEmission), createReqVO.getEmissionDetails());
        // 返回
        return productEmission.getId();
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProductEmissionByOpen(OpenProductEmissionSaveReqVO createReqVO) {
        // 插入
        ProductEmissionDO productEmission = BeanUtils.toBean(createReqVO, ProductEmissionDO.class);
        productEmissionMapper.insert(productEmission);
        emissionDetailService.createEmissionDetailList(
                initEmissionDetail(productEmission),
                createReqVO.getEmissionDetails());
        // 返回
        return productEmission.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProductEmission(ProductEmissionSaveReqVO updateReqVO) {
        // 校验存在
        validateProductEmissionExists(updateReqVO.getId());
        // 更新
        ProductEmissionDO updateObj = BeanUtils.toBean(updateReqVO, ProductEmissionDO.class);
        productEmissionMapper.updateById(updateObj);
        // 更新子表
        emissionDetailService.updateEmissionDetailList(
                initEmissionDetail(updateObj),
                updateReqVO.getEmissionDetails());
    }

    private static EmissionDetailDto initEmissionDetail(ProductEmissionDO emissionDO) {
        EmissionDetailDto emissionDetailDto = new EmissionDetailDto();
        emissionDetailDto.setSourceType(CarbonEmissionDetailSourceTypeEnum.CARBON_EMISSION_DETAIL_SOURCE_TYPE_PRODUCT.getValue());
        emissionDetailDto.setSourceId(emissionDO.getId());
        emissionDetailDto.setSourceCode(emissionDO.getProductCode());
        emissionDetailDto.setEnterpriseId(emissionDO.getEnterpriseId());
        emissionDetailDto.setEnterpriseCode(emissionDO.getEnterpriseCode());
        emissionDetailDto.setReportDate(emissionDO.getReportDate());
        emissionDetailDto.setReportStartDate(null);
        emissionDetailDto.setReportEndDate(null);
        return emissionDetailDto;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProductEmission(Long id) {
        // 校验存在
        ProductEmissionDO productEmissionDO = validateProductEmissionExists(id);
        // 删除
        productEmissionMapper.deleteById(id);
        //删除子表
        emissionDetailService.deleteEmissionDetailList(productEmissionDO.getId(), productEmissionDO.getProductCode(), CarbonEmissionDetailSourceTypeEnum.CARBON_EMISSION_DETAIL_SOURCE_TYPE_PRODUCT.getValue());
    }

    @Override
    public void deleteProductEmissionListByIds(List<Long> ids) {
        for (Long id : ids) {
            ProductEmissionDO productEmissionDO = validateProductEmissionExists(id);
            emissionDetailService.deleteEmissionDetailList(productEmissionDO.getId(), productEmissionDO.getProductCode(), CarbonEmissionDetailSourceTypeEnum.CARBON_EMISSION_DETAIL_SOURCE_TYPE_PRODUCT.getValue());
        }
        // 删除
        productEmissionMapper.deleteByIds(ids);
    }


    private ProductEmissionDO validateProductEmissionExists(Long id) {
        ProductEmissionDO productEmissionDO = productEmissionMapper.selectById(id);
        if (productEmissionDO == null) {
            throw exception(PRODUCT_EMISSION_NOT_EXISTS);
        }
        return productEmissionDO;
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
