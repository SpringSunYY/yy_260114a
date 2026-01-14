package cn.iocoder.yudao.module.antchain.service.config;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.antchain.controller.admin.config.vo.AccountConfigPageReqVO;
import cn.iocoder.yudao.module.antchain.dal.dataobject.config.AntchainAccountConfigDO;
import cn.iocoder.yudao.module.antchain.dal.mysql.config.AntchainAccountConfigMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class AntchainAccountConfigServiceImpl implements AntchainAccountConfigService {

    @Autowired
    private AntchainAccountConfigMapper accountConfigMapper;

    /**
     * 获取账户配置
     */
    public AntchainAccountConfigDO getAccountConfig(String accountName, String chainId) {
        return accountConfigMapper.selectByAccountAndChain(accountName, chainId);
    }

    /**
     * 分页查询账户配置
     */
    public PageResult<AntchainAccountConfigDO> getAccountConfigPage(AccountConfigPageReqVO pageReqVO) {
        return accountConfigMapper.selectPage(pageReqVO);
    }

    /**
     * 获取最优账户配置
     */
    public AntchainAccountConfigDO getOptimalAccountConfig(String chainId) {
        // 优先使用成功率高的账户
        AntchainAccountConfigDO config = accountConfigMapper.selectOptimalAccount(chainId, 10);
        if (config == null) {
            // 如果没有使用次数足够的账户，使用任意可用账户
            config = accountConfigMapper.selectAvailableAccount(chainId);
        }
        return config;
    }

    /**
     * 更新账户使用统计
     */
    public void updateAccountUsage(Long accountConfigId, boolean success) {
        int rows = accountConfigMapper.updateAccountUsage(accountConfigId, success);
        if (rows > 0) {
            log.debug("更新账户使用统计成功，ID: {}, 结果: {}", accountConfigId, success ? "成功" : "失败");
        }
    }

    /**
     * 获取账户统计信息
     */
    public Map<String, Object> getAccountStatistics() {
        // 各链账户统计
        List<Map<String, Object>> chainStats = accountConfigMapper.selectChainAccountStats();

        // 配置类型统计
        List<Map<String, Object>> typeStats = accountConfigMapper.selectConfigTypeStats();

        // 账户使用情况
        List<Map<String, Object>> usageStats = accountConfigMapper.selectAccountUsageStats(10);

        // 活跃账户数量（最近7天有使用的）
        Long activeCount = accountConfigMapper.selectActiveAccountCount(
                LocalDateTime.now().minusDays(7)
        );

        return Map.of(
                "chainStats", chainStats,
                "typeStats", typeStats,
                "usageStats", usageStats,
                "activeCount", activeCount != null ? activeCount : 0L
        );
    }

    /**
     * 监控账户健康状态
     */
    public List<AntchainAccountConfigDO> monitorAccountHealth() {
        // 查找成功率低的账户（使用次数超过10次，成功率低于80%）
        List<AntchainAccountConfigDO> lowSuccessRateAccounts =
                accountConfigMapper.selectLowSuccessRateAccounts(10, 80.0);

        // 查找长时间未使用的活跃账户（超过3天未使用）
        List<AntchainAccountConfigDO> inactiveAccounts =
                accountConfigMapper.selectInactiveAccounts(LocalDateTime.now().minusDays(3));

        // 合并结果
        List<AntchainAccountConfigDO> unhealthyAccounts = new ArrayList<>();
        unhealthyAccounts.addAll(lowSuccessRateAccounts);
        unhealthyAccounts.addAll(inactiveAccounts);

        return unhealthyAccounts;
    }

    /**
     * 批量导入账户配置
     */
    @Transactional(rollbackFor = Exception.class)
    public int importAccountConfigs(List<AntchainAccountConfigDO> configs) {
        int successCount = 0;

        for (AntchainAccountConfigDO config : configs) {
            try {
                // 检查是否已存在
                boolean exists = accountConfigMapper.existsByAccountAndChain(
                        config.getAccountName(), config.getChainId()
                );

                if (exists) {
                    log.warn("账户配置已存在，跳过导入: {}/{}",
                            config.getAccountName(), config.getChainId());
                    continue;
                }

                // 设置默认值
                config.setStatus(1);
                config.setDefaultGas(50000L);
                config.setTotalDepositCount(0);
                config.setSuccessDepositCount(0);

                // 插入数据库
                int rows = accountConfigMapper.insert(config);
                if (rows > 0) {
                    successCount++;
                    log.info("导入账户配置成功: {}/{}",
                            config.getAccountName(), config.getChainId());
                }

            } catch (Exception e) {
                log.error("导入账户配置失败: {}/{}",
                        config.getAccountName(), config.getChainId(), e);
            }
        }

        return successCount;
    }

    /**
     * 清理和维护账户配置
     */
    @Scheduled(cron = "0 0 2 * * ?") // 每天凌晨2点执行
    public void cleanAndMaintainAccounts() {
        log.info("开始清理和维护账户配置...");

        try {
            // 1. 清理长时间未使用的账户
            LocalDateTime expireTime = LocalDateTime.now().minusMonths(3);
            int cleanedCount = accountConfigMapper.cleanUnusedAccounts(expireTime);
            log.info("清理长时间未使用账户: {}个", cleanedCount);

            // 2. 归档旧的禁用账户到历史表
            LocalDateTime archiveTime = LocalDateTime.now().minusMonths(6);
            accountConfigMapper.archiveToHistory(archiveTime);

            // 3. 删除已归档的账户
            int deletedCount = accountConfigMapper.deleteArchivedAccounts(archiveTime);
            log.info("删除已归档账户: {}个", deletedCount);

            log.info("账户配置清理和维护完成");

        } catch (Exception e) {
            log.error("账户配置清理和维护失败", e);
        }
    }
}