package cn.iocoder.yudao.module.antchain.dal.dataobject.deposit;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.*;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * 蚂蚁链  存证记录 DO
 *
 * @author ljlleo
 */
@TableName("antchain_deposit_record")
@KeySequence("antchain_deposit_record_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AntchainDepositRecordDO extends BaseDO {

    @TableId
    private Long id;

    // 业务标识
    private String bizType;
    private String bizId;
    private String bizNo;

    // 蚂蚁链标识
    private String orderId;
    private String txHash;
    private String chainId;
    private String tenantId;
    private String account;
    private String kmsId;

    // 存证内容
    private String depositContent;      // 加密存储
    private String contentHash;
    private String fileKey;
    private String fileHash;

    // 状态
    private Integer depositStatus;     // 存证状态枚举
    private Integer verifyStatus;      // 验证状态枚举

    // 交易信息
    private BigInteger blockNumber;
    private LocalDateTime blockTime;
    private BigInteger gasUsed;
    private Integer resultCode;
    private Integer execCode;
    private Boolean txFinish;
    private Boolean txSuccess;
    private String txErrorMsg;

    // 时间
    private LocalDateTime depositTime;
    private LocalDateTime chainTime;
    private LocalDateTime verifyTime;

    // 扩展
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Map<String, Object> metadata;


}
