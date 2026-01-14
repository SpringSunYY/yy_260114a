package cn.iocoder.yudao.module.antchain.dal.mysql.config;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.antchain.controller.admin.config.vo.AccountConfigExportReqVO;
import cn.iocoder.yudao.module.antchain.controller.admin.config.vo.AccountConfigPageReqVO;
import cn.iocoder.yudao.module.antchain.dal.dataobject.config.AntchainAccountConfigDO;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 蚂蚁链账户配置 Mapper 接口
 */
@Mapper
public interface AntchainAccountConfigMapper extends BaseMapperX<AntchainAccountConfigDO> {

    // ========== 基础查询方法 ==========

    /**
     * 根据账户名和链ID查询
     */
    default AntchainAccountConfigDO selectByAccountAndChain(String accountName, String chainId) {
        return selectOne(new LambdaQueryWrapper<AntchainAccountConfigDO>()
                .eq(AntchainAccountConfigDO::getAccountName, accountName)
                .eq(AntchainAccountConfigDO::getChainId, chainId));
    }

    /**
     * 根据链ID查询账户列表
     */
    default List<AntchainAccountConfigDO> selectByChainId(String chainId) {
        return selectList(AntchainAccountConfigDO::getChainId, chainId);
    }

    /**
     * 根据账户名查询
     */
    default List<AntchainAccountConfigDO> selectByAccountName(String accountName) {
        return selectList(AntchainAccountConfigDO::getAccountName, accountName);
    }

    /**
     * 根据配置类型查询
     */
    default List<AntchainAccountConfigDO> selectByConfigType(String configType) {
        return selectList(AntchainAccountConfigDO::getConfigType, configType);
    }

    /**
     * 根据状态查询
     */
    default List<AntchainAccountConfigDO> selectByStatus(Integer status) {
        return selectList(AntchainAccountConfigDO::getStatus, status);
    }

    // ========== 分页查询方法 ==========

    /**
     * 分页查询账户配置
     */
    default PageResult<AntchainAccountConfigDO> selectPage(AccountConfigPageReqVO reqVO) {
        LambdaQueryWrapperX<AntchainAccountConfigDO> query = new LambdaQueryWrapperX<AntchainAccountConfigDO>()
                .eqIfPresent(AntchainAccountConfigDO::getAccountName, reqVO.getAccountName())
                .eqIfPresent(AntchainAccountConfigDO::getChainId, reqVO.getChainId())
                .eqIfPresent(AntchainAccountConfigDO::getConfigType, reqVO.getConfigType())
                .eqIfPresent(AntchainAccountConfigDO::getStatus, reqVO.getStatus())
                .likeIfPresent(AntchainAccountConfigDO::getDescription, reqVO.getDescription())
                .betweenIfPresent(AntchainAccountConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AntchainAccountConfigDO::getCreateTime);

        return selectPage(reqVO, query);
    }

    // ========== 统计查询方法 ==========

    /**
     * 统计各链的账户数量
     */
    @Select("SELECT chain_id as chainId, COUNT(*) as count, " +
            "SUM(CASE WHEN status = 1 THEN 1 ELSE 0 END) as enabledCount " +
            "FROM antchain_account_config " +
            "GROUP BY chain_id")
    List<Map<String, Object>> selectChainAccountStats();

    /**
     * 统计各配置类型的账户数量
     */
    @Select("SELECT config_type as configType, COUNT(*) as count " +
            "FROM antchain_account_config " +
            "GROUP BY config_type")
    List<Map<String, Object>> selectConfigTypeStats();

    /**
     * 统计账户使用情况
     */
    @Select("SELECT account_name as accountName, " +
            "total_deposit_count as totalCount, " +
            "success_deposit_count as successCount, " +
            "CASE WHEN total_deposit_count > 0 THEN " +
            "  ROUND(success_deposit_count * 100.0 / total_deposit_count, 2) " +
            "ELSE 0 END as successRate " +
            "FROM antchain_account_config " +
            "WHERE status = 1 " +
            "ORDER BY total_deposit_count DESC " +
            "LIMIT #{limit}")
    List<Map<String, Object>> selectAccountUsageStats(@Param("limit") int limit);

    /**
     * 统计活跃账户（最近有使用的账户）
     */
    @Select("SELECT COUNT(*) as activeCount " +
            "FROM antchain_account_config " +
            "WHERE status = 1 " +
            "AND last_use_time > #{lastUseTime}")
    Long selectActiveAccountCount(@Param("lastUseTime") LocalDateTime lastUseTime);

    // ========== 更新操作方法 ==========

    /**
     * 更新账户使用统计
     */
    @Select("UPDATE antchain_account_config " +
            "SET last_use_time = NOW(), " +
            "    total_deposit_count = total_deposit_count + 1, " +
            "    success_deposit_count = success_deposit_count + CASE WHEN #{success} THEN 1 ELSE 0 END, " +
            "    update_time = NOW() " +
            "WHERE id = #{id}")
    int updateAccountUsage(@Param("id") Long id, @Param("success") boolean success);

    /**
     * 批量更新账户状态
     */
    @Select("<script>" +
            "UPDATE antchain_account_config " +
            "SET status = #{status}, " +
            "    update_time = NOW(), " +
            "    update_by = #{updateBy} " +
            "WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    int batchUpdateStatus(@Param("ids") List<Long> ids,
                          @Param("status") Integer status,
                          @Param("updateBy") String updateBy);

    /**
     * 更新账户配置
     */
    @Select("UPDATE antchain_account_config " +
            "SET account_name = #{accountName}, " +
            "    chain_id = #{chainId}, " +
            "    tenant_id = #{tenantId}, " +
            "    kms_id = #{kmsId}, " +
            "    access_id = #{accessId}, " +
            "    access_key_path = #{accessKeyPath}, " +
            "    rest_url = #{restUrl}, " +
            "    default_gas = #{defaultGas}, " +
            "    config_type = #{configType}, " +
            "    description = #{description}, " +
            "    metadata = #{metadata}, " +
            "    update_time = NOW(), " +
            "    update_by = #{updateBy} " +
            "WHERE id = #{id}")
    int updateAccountConfig(AntchainAccountConfigDO config);

    // ========== 业务查询方法 ==========

    /**
     * 查询可用的账户配置（按使用频率排序）
     */
    @Select("SELECT * FROM antchain_account_config " +
            "WHERE status = 1 " +
            "AND chain_id = #{chainId} " +
            "ORDER BY success_deposit_count DESC, total_deposit_count DESC " +
            "LIMIT 1")
    AntchainAccountConfigDO selectAvailableAccount(@Param("chainId") String chainId);

    /**
     * 查询最优账户配置（基于成功率）
     */
    @Select("SELECT * FROM antchain_account_config " +
            "WHERE status = 1 " +
            "AND chain_id = #{chainId} " +
            "AND total_deposit_count >= #{minUsageCount} " +
            "ORDER BY CASE WHEN total_deposit_count > 0 THEN " +
            "  success_deposit_count * 100.0 / total_deposit_count " +
            "ELSE 0 END DESC " +
            "LIMIT 1")
    AntchainAccountConfigDO selectOptimalAccount(@Param("chainId") String chainId,
                                                 @Param("minUsageCount") int minUsageCount);

    /**
     * 查询最少使用的账户（用于负载均衡）
     */
    @Select("SELECT * FROM antchain_account_config " +
            "WHERE status = 1 " +
            "AND chain_id = #{chainId} " +
            "ORDER BY total_deposit_count ASC, last_use_time ASC " +
            "LIMIT 1")
    AntchainAccountConfigDO selectLeastUsedAccount(@Param("chainId") String chainId);

    /**
     * 检查账户配置是否存在
     */
    @Select("SELECT COUNT(*) > 0 FROM antchain_account_config " +
            "WHERE account_name = #{accountName} " +
            "AND chain_id = #{chainId}")
    boolean existsByAccountAndChain(@Param("accountName") String accountName,
                                    @Param("chainId") String chainId);

    // ========== 清理和维护方法 ==========

    /**
     * 清理长时间未使用的账户配置
     */
    @Select("UPDATE antchain_account_config " +
            "SET status = 0, " +
            "    update_time = NOW(), " +
            "    update_by = 'system' " +
            "WHERE status = 1 " +
            "AND last_use_time < #{expireTime} " +
            "AND total_deposit_count = 0")
    int cleanUnusedAccounts(@Param("expireTime") LocalDateTime expireTime);

    /**
     * 重置账户统计信息
     */
    @Select("UPDATE antchain_account_config " +
            "SET total_deposit_count = 0, " +
            "    success_deposit_count = 0, " +
            "    last_use_time = NULL, " +
            "    update_time = NOW(), " +
            "    update_by = #{updateBy} " +
            "WHERE id = #{id}")
    int resetAccountStatistics(@Param("id") Long id, @Param("updateBy") String updateBy);

    /**
     * 批量重置账户统计信息
     */
    @Select("<script>" +
            "UPDATE antchain_account_config " +
            "SET total_deposit_count = 0, " +
            "    success_deposit_count = 0, " +
            "    last_use_time = NULL, " +
            "    update_time = NOW(), " +
            "    update_by = #{updateBy} " +
            "WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    int batchResetAccountStatistics(@Param("ids") List<Long> ids, @Param("updateBy") String updateBy);

    // ========== 导出相关方法 ==========

    /**
     * 查询所有账户配置（用于导出）
     */
    default List<AntchainAccountConfigDO> selectListForExport() {
        return selectList(new LambdaQueryWrapper<AntchainAccountConfigDO>()
                .orderByDesc(AntchainAccountConfigDO::getCreateTime));
    }

    /**
     * 查询符合条件的账户配置（用于导出）
     */
    default List<AntchainAccountConfigDO> selectListForExport(AccountConfigExportReqVO reqVO) {
        LambdaQueryWrapperX<AntchainAccountConfigDO> query = new LambdaQueryWrapperX<AntchainAccountConfigDO>()
                .eqIfPresent(AntchainAccountConfigDO::getAccountName, reqVO.getAccountName())
                .eqIfPresent(AntchainAccountConfigDO::getChainId, reqVO.getChainId())
                .eqIfPresent(AntchainAccountConfigDO::getConfigType, reqVO.getConfigType())
                .eqIfPresent(AntchainAccountConfigDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(AntchainAccountConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AntchainAccountConfigDO::getCreateTime);

        return selectList(query);
    }

    // ========== 监控和告警相关方法 ==========

    /**
     * 查询成功率低的账户
     */
    @Select("SELECT * FROM antchain_account_config " +
            "WHERE status = 1 " +
            "AND total_deposit_count >= #{minUsageCount} " +
            "AND success_deposit_count * 100.0 / total_deposit_count < #{minSuccessRate} " +
            "ORDER BY success_deposit_count * 100.0 / total_deposit_count ASC")
    List<AntchainAccountConfigDO> selectLowSuccessRateAccounts(@Param("minUsageCount") int minUsageCount,
                                                               @Param("minSuccessRate") double minSuccessRate);

    /**
     * 查询长时间未使用的活跃账户
     */
    @Select("SELECT * FROM antchain_account_config " +
            "WHERE status = 1 " +
            "AND total_deposit_count > 0 " +
            "AND last_use_time < #{lastUseTime} " +
            "ORDER BY last_use_time ASC")
    List<AntchainAccountConfigDO> selectInactiveAccounts(@Param("lastUseTime") LocalDateTime lastUseTime);

    // ========== 锁相关方法 ==========

    /**
     * 加锁查询账户配置（防止并发操作）
     */
    @Select("SELECT * FROM antchain_account_config " +
            "WHERE id = #{id} FOR UPDATE")
    AntchainAccountConfigDO selectForUpdate(@Param("id") Long id);

    /**
     * 根据账户名和链ID加锁查询
     */
    @Select("SELECT * FROM antchain_account_config " +
            "WHERE account_name = #{accountName} " +
            "AND chain_id = #{chainId} FOR UPDATE")
    AntchainAccountConfigDO selectByAccountAndChainForUpdate(@Param("accountName") String accountName,
                                                             @Param("chainId") String chainId);

    // ========== 批量操作方法 ==========

    /**
     * 批量插入账户配置
     */
    @Select("<script>" +
            "INSERT INTO antchain_account_config (" +
            "    account_name, chain_id, tenant_id, kms_id, access_id, " +
            "    access_key_path, rest_url, status, default_gas, config_type, " +
            "    description, metadata, create_by, update_by, create_time, update_time" +
            ") VALUES " +
            "<foreach collection='list' item='item' separator=','>" +
            "(" +
            "    #{item.accountName}, #{item.chainId}, #{item.tenantId}, #{item.kmsId}, " +
            "    #{item.accessId}, #{item.accessKeyPath}, #{item.restUrl}, #{item.status}, " +
            "    #{item.defaultGas}, #{item.configType}, #{item.description}, " +
            "    #{item.metadata}, #{item.createBy}, #{item.updateBy}, NOW(), NOW()" +
            ")" +
            "</foreach>" +
            "</script>")
    int batchInsert(@Param("list") List<AntchainAccountConfigDO> list);

    /**
     * 批量更新账户配置
     */
    @Select("<script>" +
            "<foreach collection='list' item='item' separator=';'>" +
            "UPDATE antchain_account_config " +
            "SET account_name = #{item.accountName}, " +
            "    chain_id = #{item.chainId}, " +
            "    tenant_id = #{item.tenantId}, " +
            "    kms_id = #{item.kmsId}, " +
            "    access_id = #{item.accessId}, " +
            "    access_key_path = #{item.accessKeyPath}, " +
            "    rest_url = #{item.restUrl}, " +
            "    default_gas = #{item.defaultGas}, " +
            "    config_type = #{item.configType}, " +
            "    description = #{item.description}, " +
            "    metadata = #{item.metadata}, " +
            "    update_time = NOW(), " +
            "    update_by = #{item.updateBy} " +
            "WHERE id = #{item.id}" +
            "</foreach>" +
            "</script>")
    int batchUpdate(@Param("list") List<AntchainAccountConfigDO> list);

    /**
     * 归档旧的账户配置到历史表
     */
    void archiveToHistory(@Param("archiveTime") LocalDateTime archiveTime);

    /**
     * 删除已归档的账户配置
     * @param archiveTime
     * @return
     */
    int deleteArchivedAccounts(@Param("archiveTime") LocalDateTime archiveTime);
}