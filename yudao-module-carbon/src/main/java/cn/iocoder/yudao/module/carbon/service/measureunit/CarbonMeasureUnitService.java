package cn.iocoder.yudao.module.carbon.service.measureunit;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.carbon.controller.admin.measureunit.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.measureunit.CarbonMeasureUnitDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 计量单位 Service 接口
 *
 * @author 陈虎
 */
public interface CarbonMeasureUnitService {

    /**
     * 创建计量单位
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createMeasureUnit(@Valid CarbonMeasureUnitSaveReqVO createReqVO);

    /**
     * 更新计量单位
     *
     * @param updateReqVO 更新信息
     */
    void updateMeasureUnit(@Valid CarbonMeasureUnitSaveReqVO updateReqVO);

    /**
     * 删除计量单位
     *
     * @param id 编号
     */
    void deleteMeasureUnit(Long id);

    /**
    * 批量删除计量单位
    *
    * @param ids 编号
    */
    void deleteMeasureUnitListByIds(List<Long> ids);

    /**
     * 获得计量单位
     *
     * @param id 编号
     * @return 计量单位
     */
    CarbonMeasureUnitDO getMeasureUnit(Long id);

    /**
     * 获得计量单位分页
     *
     * @param pageReqVO 分页查询
     * @return 计量单位分页
     */
    PageResult<CarbonMeasureUnitDO> getMeasureUnitPage(CarbonMeasureUnitPageReqVO pageReqVO);

}