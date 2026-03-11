package cn.iocoder.yudao.module.carbon.service.account;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.carbon.controller.admin.account.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.account.CarbonAccountDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 碳排账户配置 Service 接口
 *
 * @author 陈虎
 */
public interface CarbonAccountService {

    /**
     * 创建碳排账户配置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAccount(@Valid CarbonAccountSaveReqVO createReqVO);

    /**
     * 更新碳排账户配置
     *
     * @param updateReqVO 更新信息
     */
    void updateAccount(@Valid CarbonAccountSaveReqVO updateReqVO);

    /**
     * 删除碳排账户配置
     *
     * @param id 编号
     */
    void deleteAccount(Long id);

    /**
    * 批量删除碳排账户配置
    *
    * @param ids 编号
    */
    void deleteAccountListByIds(List<Long> ids);

    /**
     * 获得碳排账户配置
     *
     * @param id 编号
     * @return 碳排账户配置
     */
    CarbonAccountDO getAccount(Long id);

    /**
     * 获得碳排账户配置分页
     *
     * @param pageReqVO 分页查询
     * @return 碳排账户配置分页
     */
    PageResult<CarbonAccountDO> getAccountPage(CarbonAccountPageReqVO pageReqVO);

}