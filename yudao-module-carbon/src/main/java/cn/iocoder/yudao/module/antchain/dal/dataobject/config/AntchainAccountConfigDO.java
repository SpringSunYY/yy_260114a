package cn.iocoder.yudao.module.antchain.dal.dataobject.config;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 蚂蚁链  存证记录 DO
 *
 * @author ljlleo
 */
@TableName("antchain_account_config")
@KeySequence("antchain_account_config_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AntchainAccountConfigDO extends BaseDO {

    @TableId
    private Long id;

    private String accountName;
    private String chainId;
    private String tenantId;
    private String kmsId;
    private String accessId;
    private String restUrl;
    private String configType;
    private Integer status;
    private Long defaultGas;
    private String description;
    private Integer totalDepositCount;
    private Integer successDepositCount;
    private String accessSecret;
    private String accessKeyPath;
    private LocalDateTime lastUseTime;
}
