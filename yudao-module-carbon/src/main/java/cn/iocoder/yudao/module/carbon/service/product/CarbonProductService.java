package cn.iocoder.yudao.module.carbon.service.product;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.carbon.controller.admin.product.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.product.CarbonProductDO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.productmaterial.CarbonProductMaterialDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 产品信息 Service 接口
 *
 * @author 陈虎
 */
public interface CarbonProductService {

    /**
     * 创建产品信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProduct(@Valid CarbonProductSaveReqVO createReqVO);

    /**
     * 更新产品信息
     *
     * @param updateReqVO 更新信息
     */
    void updateProduct(@Valid CarbonProductSaveReqVO updateReqVO);

    /**
     * 删除产品信息
     *
     * @param id 编号
     */
    void deleteProduct(Long id);

    /**
    * 批量删除产品信息
    *
    * @param ids 编号
    */
    void deleteProductListByIds(List<Long> ids);

    /**
     * 获得产品信息
     *
     * @param id 编号
     * @return 产品信息
     */
    CarbonProductDO getProduct(Long id);

    /**
     * 获得产品信息分页
     *
     * @param pageReqVO 分页查询
     * @return 产品信息分页
     */
    PageResult<CarbonProductDO> getProductPage(CarbonProductPageReqVO pageReqVO);

    // ==================== 子表（产品-物料关联） ====================

    /**
     * 获得产品-物料关联列表
     *
     * @param productId 产品ID
     * @return 产品-物料关联列表
     */
    List<CarbonProductMaterialDO> getProductMaterialListByProductId(Long productId);

}