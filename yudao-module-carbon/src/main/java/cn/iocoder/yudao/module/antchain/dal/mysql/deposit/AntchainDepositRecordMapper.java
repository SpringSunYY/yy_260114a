package cn.iocoder.yudao.module.antchain.dal.mysql.deposit;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo.DepositExportReqVO;
import cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo.DepositPageReqVO;
import cn.iocoder.yudao.module.antchain.dal.dataobject.deposit.AntchainDepositRecordDO;
import cn.iocoder.yudao.module.antchain.enums.AntchainDepositEnums;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 蚂蚁链存证记录 Mapper
 */
@Mapper
public interface AntchainDepositRecordMapper extends BaseMapperX<AntchainDepositRecordDO> {

    // ========== 基础查询方法 ==========

    /**
     * 根据订单ID查询
     */
    default AntchainDepositRecordDO selectByOrderId(String orderId) {
        return selectOne(AntchainDepositRecordDO::getOrderId, orderId);
    }

    /**
     * 根据交易哈希查询
     */
    default AntchainDepositRecordDO selectByTxHash(String txHash) {
        return selectOne(AntchainDepositRecordDO::getTxHash, txHash);
    }

    /**
     * 根据业务ID查询
     */
    default AntchainDepositRecordDO selectByBizId(String bizType, String bizId) {
        return selectOne(new LambdaQueryWrapper<AntchainDepositRecordDO>()
                .eq(AntchainDepositRecordDO::getBizType, bizType)
                .eq(AntchainDepositRecordDO::getBizId, bizId));
    }

    /**
     * 根据内容哈希查询
     */
    default AntchainDepositRecordDO selectByContentHash(String contentHash) {
        return selectOne(AntchainDepositRecordDO::getContentHash, contentHash);
    }

    // ========== 复杂查询方法 ==========

    /**
     * 分页查询存证记录
     */
    default PageResult<AntchainDepositRecordDO> selectPage(DepositPageReqVO reqVO) {
        LambdaQueryWrapperX<AntchainDepositRecordDO> query = new LambdaQueryWrapperX<AntchainDepositRecordDO>()
                .eqIfPresent(AntchainDepositRecordDO::getBizType, reqVO.getBizType())
                .likeIfPresent(AntchainDepositRecordDO::getBizId, reqVO.getBizId())
                .eqIfPresent(AntchainDepositRecordDO::getOrderId, reqVO.getOrderId())
                .eqIfPresent(AntchainDepositRecordDO::getTxHash, reqVO.getTxHash())
                .eqIfPresent(AntchainDepositRecordDO::getAccount, reqVO.getAccount())
                .inIfPresent(AntchainDepositRecordDO::getDepositStatus, reqVO.getDepositStatus())
                .inIfPresent(AntchainDepositRecordDO::getVerifyStatus, reqVO.getVerifyStatus())
                .eqIfPresent(AntchainDepositRecordDO::getTxSuccess, reqVO.getTxSuccess())
                .betweenIfPresent(AntchainDepositRecordDO::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(AntchainDepositRecordDO::getDepositTime, reqVO.getDepositTime())
                .betweenIfPresent(AntchainDepositRecordDO::getChainTime, reqVO.getChainTime());


        // 排序
          String orderDirection = reqVO.getOrderDirection() != null ? reqVO.getOrderDirection() : "desc";


        return selectPage(reqVO, query);
    }

    /**
     * 查询待处理的存证记录
     */
    default List<AntchainDepositRecordDO> selectPendingRecords(LocalDateTime beforeTime) {
        return selectList(new LambdaQueryWrapper<AntchainDepositRecordDO>()
                .in(AntchainDepositRecordDO::getDepositStatus,
                        AntchainDepositEnums.DepositStatus.PENDING.getCode(),
                        AntchainDepositEnums.DepositStatus.PROCESSING.getCode())
                .le(AntchainDepositRecordDO::getCreateTime, beforeTime)
                .orderByAsc(AntchainDepositRecordDO::getCreateTime)
                .last("LIMIT 100")); // 限制每次处理的记录数
    }

    /**
     * 查询需要同步状态的存证记录
     */
    default List<AntchainDepositRecordDO> selectNeedSyncRecords() {
        return selectList(new LambdaQueryWrapper<AntchainDepositRecordDO>()
                .eq(AntchainDepositRecordDO::getDepositStatus,
                        AntchainDepositEnums.DepositStatus.PROCESSING.getCode())
                .le(AntchainDepositRecordDO::getCreateTime,
                        LocalDateTime.now().minusMinutes(5)) // 5分钟前的处理中记录
                .orderByAsc(AntchainDepositRecordDO::getCreateTime)
                .last("LIMIT 50"));
    }

    // ========== 统计查询方法 ==========

    /**
     * 统计各业务类型的存证数量
     */
    @Select("SELECT biz_type as bizType, COUNT(*) as count, " +
            "SUM(CASE WHEN deposit_status = 2 THEN 1 ELSE 0 END) as successCount, " +
            "SUM(CASE WHEN deposit_status = 3 THEN 1 ELSE 0 END) as failureCount " +
            "FROM antchain_deposit_record " +
            "WHERE create_time BETWEEN #{startTime} AND #{endTime} " +
            "GROUP BY biz_type")
    List<Map<String, Object>> selectBizTypeStat(@Param("startTime") LocalDateTime startTime,
                                                @Param("endTime") LocalDateTime endTime);

    /**
     * 统计各账户的存证情况
     */
    @Select("SELECT account, COUNT(*) as count, " +
            "SUM(CASE WHEN deposit_status = 2 THEN 1 ELSE 0 END) as successCount, " +
            "AVG(gas_used) as avgGasUsed " +
            "FROM antchain_deposit_record " +
            "WHERE create_time BETWEEN #{startTime} AND #{endTime} " +
            "GROUP BY account")
    List<Map<String, Object>> selectAccountStat(@Param("startTime") LocalDateTime startTime,
                                                @Param("endTime") LocalDateTime endTime);

    /**
     * 按时间统计存证数量
     */
    @Select("SELECT DATE_FORMAT(create_time, #{format}) as timePoint, " +
            "COUNT(*) as count, AVG(gas_used) as avgGasUsed " +
            "FROM antchain_deposit_record " +
            "WHERE create_time BETWEEN #{startTime} AND #{endTime} " +
            "GROUP BY DATE_FORMAT(create_time, #{format}) " +
            "ORDER BY timePoint")
    List<Map<String, Object>> selectTimeStat(@Param("startTime") LocalDateTime startTime,
                                             @Param("endTime") LocalDateTime endTime,
                                             @Param("format") String format);

    /**
     * 错误统计
     */
    @Select("SELECT result_code as errorCode, COUNT(*) as count " +
            "FROM antchain_deposit_record " +
            "WHERE deposit_status = 3 " +
            "AND create_time BETWEEN #{startTime} AND #{endTime} " +
            "GROUP BY result_code " +
            "ORDER BY count DESC")
    List<Map<String, Object>> selectErrorStat(@Param("startTime") LocalDateTime startTime,
                                              @Param("endTime") LocalDateTime endTime);

    /**
     * 获取存证总量统计
     */
    @Select("SELECT COUNT(*) as totalCount, " +
            "SUM(CASE WHEN deposit_status = 2 THEN 1 ELSE 0 END) as successCount, " +
            "SUM(CASE WHEN deposit_status = 3 THEN 1 ELSE 0 END) as failureCount, " +
            "AVG(gas_used) as avgGasUsed " +
            "FROM antchain_deposit_record " +
            "WHERE create_time BETWEEN #{startTime} AND #{endTime}")
    Map<String, Object> selectTotalStat(@Param("startTime") LocalDateTime startTime,
                                        @Param("endTime") LocalDateTime endTime);

    // ========== 批量操作方法 ==========

    /**
     * 批量更新存证状态
     */
    @Select("<script>" +
            "UPDATE antchain_deposit_record " +
            "SET deposit_status = #{depositStatus}, " +
            "update_time = NOW() " +
            "WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    int batchUpdateStatus(@Param("ids") List<Long> ids,
                          @Param("depositStatus") Integer depositStatus);

    /**
     * 批量更新验证状态
     */
    @Select("<script>" +
            "UPDATE antchain_deposit_record " +
            "SET verify_status = #{verifyStatus}, " +
            "verify_time = NOW() " +
            "WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    int batchUpdateVerifyStatus(@Param("ids") List<Long> ids,
                                @Param("verifyStatus") Integer verifyStatus);

    // ========== 导出查询方法 ==========

    /**
     * 查询导出数据
     */
    default List<AntchainDepositRecordDO> selectListForExport(DepositExportReqVO reqVO) {
        LambdaQueryWrapperX<AntchainDepositRecordDO> query = new LambdaQueryWrapperX<AntchainDepositRecordDO>()
                .eqIfPresent(AntchainDepositRecordDO::getBizType, reqVO.getBizType())
                .inIfPresent(AntchainDepositRecordDO::getDepositStatus, reqVO.getDepositStatus())
                .betweenIfPresent(AntchainDepositRecordDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AntchainDepositRecordDO::getCreateTime);

        return selectList(query);
    }

    // ========== 归档和清理方法 ==========

    /**
     * 查询需要归档的旧记录
     */
    @Select("SELECT * FROM antchain_deposit_record " +
            "WHERE create_time < #{archiveTime} " +
            "AND deposit_status = 2 " + // 只归档成功的记录
            "ORDER BY create_time ASC " +
            "LIMIT #{limit}")
    List<AntchainDepositRecordDO> selectRecordsForArchive(@Param("archiveTime") LocalDateTime archiveTime,
                                                          @Param("limit") Integer limit);

    /**
     * 删除旧记录
     */
    @Select("DELETE FROM antchain_deposit_record " +
            "WHERE create_time < #{expireTime} " +
            "AND deposit_status = 3") // 只删除失败的记录
    int deleteExpiredRecords(@Param("expireTime") LocalDateTime expireTime);

    // ========== 锁相关方法 ==========

    /**
     * 加锁查询（用于防止并发操作）
     */
    @Select("SELECT * FROM antchain_deposit_record " +
            "WHERE id = #{id} FOR UPDATE")
    AntchainDepositRecordDO selectForUpdate(@Param("id") Long id);

    /**
     * 乐观锁更新
     */
    default boolean updateWithOptimisticLock(AntchainDepositRecordDO record) {
        int result = update(record, new LambdaQueryWrapper<AntchainDepositRecordDO>()
                .eq(AntchainDepositRecordDO::getId, record.getId())
                .eq(AntchainDepositRecordDO::getUpdateTime, record.getUpdateTime()));
        return result > 0;
    }
}
