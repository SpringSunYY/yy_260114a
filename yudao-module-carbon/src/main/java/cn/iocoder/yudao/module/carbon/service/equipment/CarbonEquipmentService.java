package cn.iocoder.yudao.module.carbon.service.equipment;

import java.util.*;
import java.time.LocalDateTime;
import javax.validation.*;
import cn.iocoder.yudao.module.carbon.controller.admin.equipment.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.equipment.CarbonEquipmentDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 设备信息 Service 接口
 *
 * @author 陈虎
 */
public interface CarbonEquipmentService {

    /**
     * 创建设备信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createEquipment(@Valid CarbonEquipmentSaveReqVO createReqVO);

    /**
     * 更新设备信息
     *
     * @param updateReqVO 更新信息
     */
    void updateEquipment(@Valid CarbonEquipmentSaveReqVO updateReqVO);

    /**
     * 删除设备信息
     *
     * @param id 编号
     */
    void deleteEquipment(Long id);

    /**
    * 批量删除设备信息
    *
    * @param ids 编号
    */
    void deleteEquipmentListByIds(List<Long> ids);

    /**
     * 获得设备信息
     *
     * @param id 编号
     * @return 设备信息
     */
    CarbonEquipmentDO getEquipment(Long id);

    /**
     * 获得设备信息分页
     *
     * @param pageReqVO 分页查询
     * @return 设备信息分页
     */
    PageResult<CarbonEquipmentDO> getEquipmentPage(CarbonEquipmentPageReqVO pageReqVO);

    // ----------------- 复合更新与查询 -----------------

    /**
     * 同时更新链上信息
     *
     * @param reqVO 数据来源
     */
    void updateChainInfo(CarbonEquipmentChainUpdateReqVO reqVO);

    /**
     * 查询设备的链上相关信息
     *
     * @param id 设备 id
     * @return 链上信息 VO
     */
    CarbonEquipmentChainInfoRespVO getChainInfo(Long id);

}