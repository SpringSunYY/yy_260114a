package cn.iocoder.yudao.module.carbon.service.energydetail;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.carbon.controller.admin.energydetail.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.energydata.CarbonEnergyDetailDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 能源数据详情 Service 接口
 *
 * @author 陈虎
 */
public interface CarbonEnergyDetailService {

    /**
     * 创建能源数据详情
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createEnergyDetail(@Valid CarbonEnergyDetailSaveReqVO createReqVO);

    /**
     * 更新能源数据详情
     *
     * @param updateReqVO 更新信息
     */
    void updateEnergyDetail(@Valid CarbonEnergyDetailSaveReqVO updateReqVO);

    /**
     * 删除能源数据详情
     *
     * @param id 编号
     */
    void deleteEnergyDetail(Long id);

    /**
    * 批量删除能源数据详情
    *
    * @param ids 编号
    */
    void deleteEnergyDetailListByIds(List<Long> ids);

    /**
     * 获得能源数据详情
     *
     * @param id 编号
     * @return 能源数据详情
     */
    CarbonEnergyDetailDO getEnergyDetail(Long id);

    /**
     * 获得能源数据详情分页
     *
     * @param pageReqVO 分页查询
     * @return 能源数据详情分页
     */
    PageResult<CarbonEnergyDetailDO> getEnergyDetailPage(CarbonEnergyDetailPageReqVO pageReqVO);

}