package cn.iocoder.yudao.module.carbon.service.emissionType;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.carbon.controller.admin.emissionType.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.emissionType.EmissionTypeDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 碳排放类型配置 Service 接口
 *
 * @author 芋道源码
 */
public interface EmissionTypeService {

    /**
     * 创建碳排放类型配置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createEmissionType(@Valid EmissionTypeSaveReqVO createReqVO);

    /**
     * 更新碳排放类型配置
     *
     * @param updateReqVO 更新信息
     */
    void updateEmissionType(@Valid EmissionTypeSaveReqVO updateReqVO);

    /**
     * 删除碳排放类型配置
     *
     * @param id 编号
     */
    void deleteEmissionType(Long id);

    /**
    * 批量删除碳排放类型配置
    *
    * @param ids 编号
    */
    void deleteEmissionTypeListByIds(List<Long> ids);

    /**
     * 获得碳排放类型配置
     *
     * @param id 编号
     * @return 碳排放类型配置
     */
    EmissionTypeDO getEmissionType(Long id);

    /**
     * 获得碳排放类型配置分页
     *
     * @param pageReqVO 分页查询
     * @return 碳排放类型配置分页
     */
    PageResult<EmissionTypeDO> getEmissionTypePage(EmissionTypePageReqVO pageReqVO);

}
