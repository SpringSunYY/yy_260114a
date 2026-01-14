package cn.iocoder.yudao.module.carbon.service.workshop;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.carbon.controller.admin.workshop.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.workshop.CarbonWorkshopDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 车间信息 Service 接口
 *
 * @author 陈虎
 */
public interface CarbonWorkshopService {

    /**
     * 创建车间信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createWorkshop(@Valid CarbonWorkshopSaveReqVO createReqVO);

    /**
     * 更新车间信息
     *
     * @param updateReqVO 更新信息
     */
    void updateWorkshop(@Valid CarbonWorkshopSaveReqVO updateReqVO);

    /**
     * 删除车间信息
     *
     * @param id 编号
     */
    void deleteWorkshop(Long id);

    /**
    * 批量删除车间信息
    *
    * @param ids 编号
    */
    void deleteWorkshopListByIds(List<Long> ids);

    /**
     * 获得车间信息
     *
     * @param id 编号
     * @return 车间信息
     */
    CarbonWorkshopDO getWorkshop(Long id);

    /**
     * 获得车间信息分页
     *
     * @param pageReqVO 分页查询
     * @return 车间信息分页
     */
    PageResult<CarbonWorkshopDO> getWorkshopPage(CarbonWorkshopPageReqVO pageReqVO);

}