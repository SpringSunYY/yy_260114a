package cn.iocoder.yudao.module.carbon.service.productmaterial;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.carbon.controller.admin.productmaterial.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.productmaterial.CarbonProductMaterialDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 产品-物料关联 Service 接口
 *
 * @author 陈虎
 */
public interface CarbonProductMaterialService {

    /**
     * 创建产品-物料关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductMaterial(@Valid CarbonProductMaterialSaveReqVO createReqVO);

    /**
     * 更新产品-物料关联
     *
     * @param updateReqVO 更新信息
     */
    void updateProductMaterial(@Valid CarbonProductMaterialSaveReqVO updateReqVO);

    /**
     * 删除产品-物料关联
     *
     * @param id 编号
     */
    void deleteProductMaterial(Long id);

    /**
    * 批量删除产品-物料关联
    *
    * @param ids 编号
    */
    void deleteProductMaterialListByIds(List<Long> ids);

    /**
     * 获得产品-物料关联
     *
     * @param id 编号
     * @return 产品-物料关联
     */
    CarbonProductMaterialDO getProductMaterial(Long id);

    /**
     * 获得产品-物料关联分页
     *
     * @param pageReqVO 分页查询
     * @return 产品-物料关联分页
     */
    PageResult<CarbonProductMaterialDO> getProductMaterialPage(CarbonProductMaterialPageReqVO pageReqVO);

}