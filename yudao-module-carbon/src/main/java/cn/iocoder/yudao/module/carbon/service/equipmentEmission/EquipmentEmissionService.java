package cn.iocoder.yudao.module.carbon.service.equipmentEmission;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.carbon.controller.admin.equipmentEmission.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.equipmentEmission.EquipmentEmissionDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 设备碳排放数据 Service 接口
 *
 * @author 芋道源码
 */
public interface EquipmentEmissionService {

    /**
     * 创建设备碳排放数据
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createEquipmentEmission(@Valid EquipmentEmissionSaveReqVO createReqVO);

    /**
     * 更新设备碳排放数据
     *
     * @param updateReqVO 更新信息
     */
    void updateEquipmentEmission(@Valid EquipmentEmissionSaveReqVO updateReqVO);

    /**
     * 删除设备碳排放数据
     *
     * @param id 编号
     */
    void deleteEquipmentEmission(Long id);

    /**
    * 批量删除设备碳排放数据
    *
    * @param ids 编号
    */
    void deleteEquipmentEmissionListByIds(List<Long> ids);

    /**
     * 获得设备碳排放数据
     *
     * @param id 编号
     * @return 设备碳排放数据
     */
    EquipmentEmissionDO getEquipmentEmission(Long id);

    /**
     * 获得设备碳排放数据分页
     *
     * @param pageReqVO 分页查询
     * @return 设备碳排放数据分页
     */
    PageResult<EquipmentEmissionDO> getEquipmentEmissionPage(EquipmentEmissionPageReqVO pageReqVO);

}