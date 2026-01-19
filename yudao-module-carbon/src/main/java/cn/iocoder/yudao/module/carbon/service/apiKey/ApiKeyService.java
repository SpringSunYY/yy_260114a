package cn.iocoder.yudao.module.carbon.service.apiKey;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.carbon.controller.admin.apiKey.vo.ApiKeyPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.apiKey.vo.ApiKeyRestSKReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.apiKey.vo.ApiKeySaveReqVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.apiKey.ApiKeyDO;

import javax.validation.Valid;
import java.util.List;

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
     * 重置APIKEY信息
     *
     * @param reqVO 重置信息
     * @return 编号
     */
    int resetApiKeySK(@Valid ApiKeyRestSKReqVO reqVO);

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

    /**
     * 验证APIKEY信息
     *
     * @param accessKeyId AK
     * @param secretAccessKey SK
     * @return APIKEY信息
     */
    ApiKeyDO validateApiKey(String accessKeyId, String secretAccessKey);

}
