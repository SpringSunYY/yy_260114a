package cn.iocoder.yudao.module.carbon.service.productEmission;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.carbon.controller.admin.productEmission.vo.*;
import cn.iocoder.yudao.module.carbon.controller.open.productEmission.vo.OpenProductEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.productEmission.ProductEmissionDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 产品碳排放数据 Service 接口
 *
 * @author 芋道源码
 */
public interface ProductEmissionService {

    /**
     * 创建产品碳排放数据
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductEmission(@Valid ProductEmissionSaveReqVO createReqVO);

    /**
     * 创建产品碳排放数据 外部接口
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductEmissionByOpen(@Valid OpenProductEmissionSaveReqVO createReqVO);

    /**
     * 更新产品碳排放数据
     *
     * @param updateReqVO 更新信息
     */
    void updateProductEmission(@Valid ProductEmissionSaveReqVO updateReqVO);

    /**
     * 删除产品碳排放数据
     *
     * @param id 编号
     */
    void deleteProductEmission(Long id);

    /**
    * 批量删除产品碳排放数据
    *
    * @param ids 编号
    */
    void deleteProductEmissionListByIds(List<Long> ids);

    /**
     * 获得产品碳排放数据
     *
     * @param id 编号
     * @return 产品碳排放数据
     */
    ProductEmissionDO getProductEmission(Long id);

    /**
     * 获得产品碳排放数据分页
     *
     * @param pageReqVO 分页查询
     * @return 产品碳排放数据分页
     */
    PageResult<ProductEmissionDO> getProductEmissionPage(ProductEmissionPageReqVO pageReqVO);

}
