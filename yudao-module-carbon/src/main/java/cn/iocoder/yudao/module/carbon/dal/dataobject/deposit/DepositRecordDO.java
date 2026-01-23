package cn.iocoder.yudao.module.carbon.dal.dataobject.deposit;

import lombok.*;

import java.math.BigInteger;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 蚂蚁链存证记录 DO
 *
 * @author 陈虎
 */
@TableName("antchain_deposit_record")
@KeySequence("antchain_deposit_record_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DepositRecordDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 业务类型：CONTRACT合同、INVOICE发票、CERTIFICATE证书等
     */
    private String bizType;
    /**
     * 业务编号
     */
    private String bizId;
    /**
     * 业务流水号
     */
    private String bizNo;
    /**
     * 蚂蚁链订单ID，唯一索引
     */
    private String orderId;
    /**
     * 交易哈希
     */
    private String txHash;
    /**
     * 链ID
     */
    private String chainId;
    /**
     * 账户名
     */
    private String account;
    /**
     * KMS密钥ID
     */
    private String kmsId;
    /**
     * 原始存证内容（加密存储）
     */
    private String depositContent;
    /**
     * 内容哈希值，用于校验
     */
    private String contentHash;
    /**
     * 文件存储路径/键（如OSS key）
     */
    private String fileKey;
    /**
     * 文件哈希值
     */
    private String fileHash;
    /**
     * 存证状态：0-待存证，1-存证中，2-存证成功，3-存证失败
     */
    private Integer depositStatus;
    /**
     * 验证状态：0-未验证，1-验证通过，2-验证失败
     */
    private Integer verifyStatus;
    /**
     * 区块高度
     */
    private BigInteger blockNumber;
    /**
     * 区块时间
     */
    private LocalDateTime blockTime;
    /**
     * gas消耗
     */
    private BigInteger gasUsed;
    /**
     * 结果码
     */
    private Integer resultCode;
    /**
     * 执行代码
     */
    private Integer execCode;
    /**
     * 交易是否完成
     */
    private Boolean txFinish;
    /**
     * 交易是否成功
     */
    private Boolean txSuccess;
    /**
     * 交易错误信息
     */
    private String txErrorMsg;
    /**
     * 存证时间（业务时间）
     */
    private LocalDateTime depositTime;
    /**
     * 上链时间
     */
    private LocalDateTime chainTime;
    /**
     * 验证时间
     */
    private LocalDateTime verifyTime;
    /**
     * 扩展元数据
     */
    private String metadata;

    /**
     * 租户编号
     */
    private String tenantId;

}
