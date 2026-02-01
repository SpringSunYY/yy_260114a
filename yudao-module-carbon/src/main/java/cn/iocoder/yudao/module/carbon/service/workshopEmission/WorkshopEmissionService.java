package cn.iocoder.yudao.module.carbon.service.workshopEmission;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.carbon.controller.admin.workshopEmission.vo.WorkshopEmissionPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.workshopEmission.vo.WorkshopEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.api.workshopEmission.vo.WorkshopEmissionApiSaveReqVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.workshopEmission.WorkshopEmissionDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 车间碳排放汇总 Service 接口
 *
 * @author 芋道源码
 */
public interface WorkshopEmissionService {

    /**
     * 创建车间碳排放汇总
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createWorkshopEmission(@Valid WorkshopEmissionSaveReqVO createReqVO);

    /**
     * 创建车间碳排放汇总-外部接口
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createWorkshopEmissionByApi(@Valid WorkshopEmissionApiSaveReqVO createReqVO);

    /**
     * 更新车间碳排放汇总
     *
     * @param updateReqVO 更新信息
     */
    void updateWorkshopEmission(@Valid WorkshopEmissionSaveReqVO updateReqVO);

    /**
     * 删除车间碳排放汇总
     *
     * @param id 编号
     */
    void deleteWorkshopEmission(Long id);

    /**
     * 批量删除车间碳排放汇总
     *
     * @param ids 编号
     */
    void deleteWorkshopEmissionListByIds(List<Long> ids);

    /**
     * 获得车间碳排放汇总
     *
     * @param id 编号
     * @return 车间碳排放汇总
     */
    WorkshopEmissionDO getWorkshopEmission(Long id);

    /**
     * 获得车间碳排放汇总分页
     *
     * @param pageReqVO 分页查询
     * @return 车间碳排放汇总分页
     */
    PageResult<WorkshopEmissionDO> getWorkshopEmissionPage(WorkshopEmissionPageReqVO pageReqVO);

    /**
     * 存证车间碳排放汇总
     *
     * @param id
     * @return
     */
    Long depositWorkshopEmission(Long id);

    /**
     * 批量存证车间碳排放汇总（处理depositStatus为0的数据）
     *
     * @return 成功存证的数量
     */
    Integer batchDepositWorkshopEmission();

}