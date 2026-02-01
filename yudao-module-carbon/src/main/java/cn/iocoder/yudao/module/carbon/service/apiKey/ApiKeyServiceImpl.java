package cn.iocoder.yudao.module.carbon.service.apiKey;

import cn.hutool.core.util.IdUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.carbon.controller.admin.apiKey.vo.ApiKeyPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.apiKey.vo.ApiKeyRestSKReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.apiKey.vo.ApiKeySaveReqVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.apiKey.ApiKeyDO;
import cn.iocoder.yudao.module.carbon.dal.mysql.apiKey.ApiKeyMapper;
import cn.iocoder.yudao.module.carbon.enums.CarbonApiKeyStatusEnum;
import cn.iocoder.yudao.module.infra.api.config.ConfigApi;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.API_KEY_NOT_EXISTS;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.API_KEY_STATUS_2;
import static cn.iocoder.yudao.module.system.service.user.AdminUserServiceImpl.USER_INIT_PASSWORD_KEY;

/**
 * APIKEY信息 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
@Slf4j
public class ApiKeyServiceImpl implements ApiKeyService {

    @Resource
    private ApiKeyMapper apiKeyMapper;

    @Resource
    private ConfigApi configApi;

    @Resource
    private PasswordEncoder passwordEncoder;

    /**
     * 对密码进行加密
     *
     * @param password 密码
     * @return 加密后的密码
     */
    private String encodePassword(String password) {
        return passwordEncoder.encode(password);
    }

    @Override
    public Long createApiKey(ApiKeySaveReqVO createReqVO) {
        String key = IdUtil.fastSimpleUUID();
        // 插入
        ApiKeyDO apiKey = BeanUtils.toBean(createReqVO, ApiKeyDO.class);
        apiKey.setAccessKeyId(key);
        String initPassword = configApi.getConfigValueByKey(USER_INIT_PASSWORD_KEY);
        String password = encodePassword(initPassword);
        apiKey.setSecretAccessKey(password);
        apiKeyMapper.insert(apiKey);

        // 返回
        return apiKey.getId();
    }

    @Override
    public void updateApiKey(ApiKeySaveReqVO updateReqVO) {
        // 校验存在
        validateApiKeyExists(updateReqVO.getId());
        // 更新
        ApiKeyDO updateObj = BeanUtils.toBean(updateReqVO, ApiKeyDO.class);
        apiKeyMapper.updateById(updateObj);
    }

    @Override
    public int resetApiKeySK(ApiKeyRestSKReqVO reqVO) {
        // 校验存在
        validateApiKeyExists(reqVO.getId());
        String password = encodePassword(reqVO.getSecretAccessKey());
        reqVO.setSecretAccessKey(password);
        ApiKeyDO apiKey = BeanUtils.toBean(reqVO, ApiKeyDO.class);
        return apiKeyMapper.updateById(apiKey);
    }

    @Override
    public void deleteApiKey(Long id) {
        // 校验存在
        validateApiKeyExists(id);
        // 删除
        apiKeyMapper.deleteById(id);
    }

    @Override
    public void deleteApiKeyListByIds(List<Long> ids) {
        // 删除
        apiKeyMapper.deleteByIds(ids);
    }


    private void validateApiKeyExists(Long id) {
        if (apiKeyMapper.selectById(id) == null) {
            throw exception(API_KEY_NOT_EXISTS);
        }
    }

    @Override
    public ApiKeyDO getApiKey(Long id) {
        return apiKeyMapper.selectById(id);
    }

    @Override
    public PageResult<ApiKeyDO> getApiKeyPage(ApiKeyPageReqVO pageReqVO) {
        return apiKeyMapper.selectPage(pageReqVO);
    }

    @Override
    public ApiKeyDO validateApiKey(String accessKeyId, String secretAccessKey) {
        // 根据AK查询APIKEY信息
        ApiKeyDO apiKey = apiKeyMapper.selectByAccessKeyId(accessKeyId);
        if (apiKey == null) {
            throw exception(API_KEY_NOT_EXISTS);
        }
        //  如果状态禁用，则不允许使用
        if (apiKey.getStatus().equals(CarbonApiKeyStatusEnum.CARBON_API_KEY_STATUS_2.getValue())) {
            throw exception(API_KEY_STATUS_2);
        }
        // 校验SK是否正确
        if (!passwordEncoder.matches(secretAccessKey, apiKey.getSecretAccessKey())) {
            throw exception(API_KEY_NOT_EXISTS);
        }
        return apiKey;
    }

}
