package cn.iocoder.yudao.module.carbon.dal.dataobject.account;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 碳排账户配置 DO
 *
 * @author 陈虎
 */
@TableName("carbon_account")
@KeySequence("carbon_account_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonAccountDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 账户名称
     */
    private String accountName;
    /**
     * 账户地址
     */
    private String account;
    /**
     * 链编号
     */
    private String chainId;
    /**
     * KMS密钥
     */
    private String kmsId;
    /**
     * 访问编号
     */
    private String accessId;
    /**
     * 访问密钥路径
     */
    private String accessKeyPath;
    /**
     * REST接口地址
     */
    private String restUrl;
    /**
     * 状态：0-禁用，1-启用
     *
     * 枚举
     */
    private Integer status;
    /**
     * 默认gas值
     */
    private Long defaultGas;
    /**
     * 配置类型：KMS密钥托管、SELF非托管
     */
    private String configType;
    /**
     * 描述
     */
    private String description;
    /**
     * 扩展配置
     */
    private String metadata;
    /**
     * 最后使用时间
     */
    private LocalDateTime lastUseTime;
    /**
     * 总存证次数
     */
    private Integer totalDepositCount;
    /**
     * 成功存证次数
     */
    private Integer successDepositCount;


}
