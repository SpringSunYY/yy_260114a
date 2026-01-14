package cn.iocoder.yudao.module.carbon.service.material;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.carbon.controller.admin.material.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.material.CarbonMaterialDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 物料基础信息 Service 接口
 *
 * @author 陈虎
 */
public interface CarbonMaterialService {

    /**
     * 创建物料基础信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createMaterial(@Valid CarbonMaterialSaveReqVO createReqVO);

    /**
     * 更新物料基础信息
     *
     * @param updateReqVO 更新信息
     */
    void updateMaterial(@Valid CarbonMaterialSaveReqVO updateReqVO);

    /**
     * 删除物料基础信息
     *
     * @param id 编号
     */
    void deleteMaterial(Long id);

    /**
    * 批量删除物料基础信息
    *
    * @param ids 编号
    */
    void deleteMaterialListByIds(List<Long> ids);

    /**
     * 获得物料基础信息
     *
     * @param id 编号
     * @return 物料基础信息
     */
    CarbonMaterialDO getMaterial(Long id);

    /**
     * 获得物料基础信息分页
     *
     * @param pageReqVO 分页查询
     * @return 物料基础信息分页
     */
    PageResult<CarbonMaterialDO> getMaterialPage(CarbonMaterialPageReqVO pageReqVO);

}