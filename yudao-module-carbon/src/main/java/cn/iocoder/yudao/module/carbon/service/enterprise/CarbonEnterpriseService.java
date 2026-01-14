package cn.iocoder.yudao.module.carbon.service.enterprise;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.carbon.controller.admin.enterprise.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.enterprise.CarbonEnterpriseDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 碳排企业信息 Service 接口
 *
 * @author 陈虎
 */
public interface CarbonEnterpriseService {

    /**
     * 创建碳排企业信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createEnterprise(@Valid CarbonEnterpriseSaveReqVO createReqVO);

    /**
     * 更新碳排企业信息
     *
     * @param updateReqVO 更新信息
     */
    void updateEnterprise(@Valid CarbonEnterpriseSaveReqVO updateReqVO);

    /**
     * 删除碳排企业信息
     *
     * @param id 编号
     */
    void deleteEnterprise(Long id);

    /**
    * 批量删除碳排企业信息
    *
    * @param ids 编号
    */
    void deleteEnterpriseListByIds(List<Long> ids);

    /**
     * 获得碳排企业信息
     *
     * @param id 编号
     * @return 碳排企业信息
     */
    CarbonEnterpriseDO getEnterprise(Long id);

    /**
     * 获得碳排企业信息分页
     *
     * @param pageReqVO 分页查询
     * @return 碳排企业信息分页
     */
    PageResult<CarbonEnterpriseDO> getEnterprisePage(CarbonEnterprisePageReqVO pageReqVO);

}