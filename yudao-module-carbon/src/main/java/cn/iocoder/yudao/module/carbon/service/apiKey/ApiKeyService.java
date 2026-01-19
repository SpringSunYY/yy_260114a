package cn.iocoder.yudao.module.carbon.service.apiKey;

import java.util.*;
import javax.validation.*;
import cn.iocoder.yudao.module.carbon.controller.admin.apiKey.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.apiKey.ApiKeyDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * APIKEY信息 Service 接口
 *
 * @author 芋道源码
 */
public interface ApiKeyService {

    /**
     * 创建APIKEY信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createApiKey(@Valid ApiKeySaveReqVO createReqVO);

    /**
     * 更新APIKEY信息
     *
     * @param updateReqVO 更新信息
     */
    void updateApiKey(@Valid ApiKeySaveReqVO updateReqVO);

    /**
     * 删除APIKEY信息
     *
     * @param id 编号
     */
    void deleteApiKey(Long id);

    /**
    * 批量删除APIKEY信息
    *
    * @param ids 编号
    */
    void deleteApiKeyListByIds(List<Long> ids);

    /**
     * 获得APIKEY信息
     *
     * @param id 编号
     * @return APIKEY信息
     */
    ApiKeyDO getApiKey(Long id);

    /**
     * 获得APIKEY信息分页
     *
     * @param pageReqVO 分页查询
     * @return APIKEY信息分页
     */
    PageResult<ApiKeyDO> getApiKeyPage(ApiKeyPageReqVO pageReqVO);

}