package cn.iocoder.yudao.module.carbon.service.energydata;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.carbon.controller.admin.energydata.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.energydata.CarbonEnergyDataDO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.energydata.CarbonEnergyDetailDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 能源数据 Service 接口
 *
 * @author 陈虎
 */
public interface CarbonEnergyDataService {

    /**
     * 创建能源数据
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createEnergyData(@Valid CarbonEnergyDataSaveReqVO createReqVO);

    /**
     * 更新能源数据
     *
     * @param updateReqVO 更新信息
     */
    void updateEnergyData(@Valid CarbonEnergyDataSaveReqVO updateReqVO);

    /**
     * 删除能源数据
     *
     * @param id 编号
     */
    void deleteEnergyData(Long id);

    /**
    * 批量删除能源数据
    *
    * @param ids 编号
    */
    void deleteEnergyDataListByIds(List<Long> ids);

    /**
     * 获得能源数据
     *
     * @param id 编号
     * @return 能源数据
     */
    CarbonEnergyDataDO getEnergyData(Long id);

    /**
     * 获得能源数据分页
     *
     * @param pageReqVO 分页查询
     * @return 能源数据分页
     */
    PageResult<CarbonEnergyDataDO> getEnergyDataPage(CarbonEnergyDataPageReqVO pageReqVO);

    // ==================== 子表（能源数据详情） ====================

    /**
     * 获得能源数据详情列表
     *
     * @param energyDataId 能源数据主表ID
     * @return 能源数据详情列表
     */
    List<CarbonEnergyDetailDO> getEnergyDetailListByEnergyDataId(Long energyDataId);

}