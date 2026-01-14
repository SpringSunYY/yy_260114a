package cn.iocoder.yudao.module.carbon.service.energytype;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.carbon.controller.admin.energytype.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.energytype.CarbonEnergyTypeDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 能源类型字典 Service 接口
 *
 * @author 陈虎
 */
public interface CarbonEnergyTypeService {

    /**
     * 创建能源类型字典
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createEnergyType(@Valid CarbonEnergyTypeSaveReqVO createReqVO);

    /**
     * 更新能源类型字典
     *
     * @param updateReqVO 更新信息
     */
    void updateEnergyType(@Valid CarbonEnergyTypeSaveReqVO updateReqVO);

    /**
     * 删除能源类型字典
     *
     * @param id 编号
     */
    void deleteEnergyType(Long id);

    /**
    * 批量删除能源类型字典
    *
    * @param ids 编号
    */
    void deleteEnergyTypeListByIds(List<Long> ids);

    /**
     * 获得能源类型字典
     *
     * @param id 编号
     * @return 能源类型字典
     */
    CarbonEnergyTypeDO getEnergyType(Long id);

    /**
     * 获得能源类型字典分页
     *
     * @param pageReqVO 分页查询
     * @return 能源类型字典分页
     */
    PageResult<CarbonEnergyTypeDO> getEnergyTypePage(CarbonEnergyTypePageReqVO pageReqVO);

}