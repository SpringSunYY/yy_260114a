package cn.iocoder.yudao.module.carbon.service.enterpriseEmission;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.carbon.controller.admin.enterpriseEmission.vo.EnterpriseEmissionPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.enterpriseEmission.vo.EnterpriseEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.api.enterpriseEmission.vo.EnterpriseEmissionApiReqVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.enterpriseEmission.EnterpriseEmissionDO;

import javax.validation.Valid;
import java.util.List;

/**
 * 企业碳排放数据 Service 接口
 *
 * @author 芋道源码
 */
public interface EnterpriseEmissionService {

    /**
     * 创建企业碳排放数据
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createEnterpriseEmission(@Valid EnterpriseEmissionSaveReqVO createReqVO);

    /**
     * 创建企业碳排放数据-外部接口
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createEnterpriseEmissionByApi(@Valid EnterpriseEmissionApiReqVO createReqVO);

    /**
     * 更新企业碳排放数据
     *
     * @param updateReqVO 更新信息
     */
    void updateEnterpriseEmission(@Valid EnterpriseEmissionSaveReqVO updateReqVO);

    /**
     * 删除企业碳排放数据
     *
     * @param id 编号
     */
    void deleteEnterpriseEmission(Long id);

    /**
     * 批量删除企业碳排放数据
     *
     * @param ids 编号
     */
    void deleteEnterpriseEmissionListByIds(List<Long> ids);

    /**
     * 获得企业碳排放数据
     *
     * @param id 编号
     * @return 企业碳排放数据
     */
    EnterpriseEmissionDO getEnterpriseEmission(Long id);

    /**
     * 获得企业碳排放数据分页
     *
     * @param pageReqVO 分页查询
     * @return 企业碳排放数据分页
     */
    PageResult<EnterpriseEmissionDO> getEnterpriseEmissionPage(EnterpriseEmissionPageReqVO pageReqVO);

    /**
     * 存证企业碳排放汇总
     *
     * @param id
     * @return
     */
    Long depositEnterpriseEmission(Long id);

    /**
     * 批量存证企业碳排放数据（处理depositStatus为0的数据）
     *
     * @return 成功存证的数量
     */
    Integer batchDepositEnterpriseEmission();

}
