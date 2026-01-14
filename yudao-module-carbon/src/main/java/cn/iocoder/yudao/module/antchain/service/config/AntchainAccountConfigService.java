package cn.iocoder.yudao.module.antchain.service.config;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.antchain.controller.admin.config.vo.AccountConfigPageReqVO;
import cn.iocoder.yudao.module.antchain.dal.dataobject.config.AntchainAccountConfigDO;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface AntchainAccountConfigService {

    /**
     * 获取账户配置
     */
    AntchainAccountConfigDO getAccountConfig(String accountName, String chainId);

    /**
     * 分页查询账户配置
     */
    PageResult<AntchainAccountConfigDO> getAccountConfigPage(AccountConfigPageReqVO pageReqVO);

    /**
     * 获取最优账户配置
     */
    AntchainAccountConfigDO getOptimalAccountConfig(String chainId);

    /**
     * 更新账户使用统计
     */
    void updateAccountUsage(Long accountConfigId, boolean success);

    /**
     * 获取账户统计信息
     */
    Map<String, Object> getAccountStatistics();

    /**
     * 监控账户健康状态
     */
    List<AntchainAccountConfigDO> monitorAccountHealth();

    /**
     * 批量导入账户配置
     */
    int importAccountConfigs(List<AntchainAccountConfigDO> configs);

    /**
     * 清理和维护账户配置
     */
    void cleanAndMaintainAccounts();
}