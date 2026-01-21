package cn.iocoder.yudao.module.carbon.service.emissionDetail;

import java.time.LocalDateTime;
import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.carbon.controller.admin.emissionDetail.vo.*;
import cn.iocoder.yudao.module.carbon.controller.open.emissionDetail.vo.OpenEmissionDetailSaveReqVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.emissionDetail.EmissionDetailDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 碳排放明细 Service 接口
 *
 * @author 芋道源码
 */
public interface EmissionDetailService {

    /**
     * 创建碳排放明细
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createEmissionDetail(@Valid EmissionDetailSaveReqVO createReqVO);

    /**
     * 创建碳排放明细外部接口
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createEmissionDetailByOpen(@Valid OpenEmissionDetailSaveReqVO createReqVO);

    /**
     * 更新碳排放明细
     *
     * @param updateReqVO 更新信息
     */
    void updateEmissionDetail(@Valid EmissionDetailSaveReqVO updateReqVO);

    /**
     * 删除碳排放明细
     *
     * @param id 编号
     */
    void deleteEmissionDetail(Long id);

    /**
    * 批量删除碳排放明细
    *
    * @param ids 编号
    */
    void deleteEmissionDetailListByIds(List<Long> ids);

    /**
     * 获得碳排放明细
     *
     * @param id 编号
     * @return 碳排放明细
     */
    EmissionDetailDO getEmissionDetail(Long id);

    /**
     * 获得碳排放明细分页
     *
     * @param pageReqVO 分页查询
     * @return 碳排放明细分页
     */
    PageResult<EmissionDetailDO> getEmissionDetailPage(EmissionDetailPageReqVO pageReqVO);

    void createEmissionDetailList(Long sourceId,
                                  String sourceCode,String sourceType,
                                  LocalDateTime reportStartTime,LocalDateTime reportEndTime,
                                  List<EmissionDetailDO> list);

    void updateEmissionDetailList(Long sourceId, String sourceCode, String sourceType,
                                  LocalDateTime reportStartTime, LocalDateTime reportEndTime,
                                  List<EmissionDetailDO> list);

    void deleteEmissionDetailList(Long sourceId, String sourceCode, String sourceType);
}
