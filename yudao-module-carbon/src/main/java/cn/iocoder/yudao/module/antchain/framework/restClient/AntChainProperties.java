package cn.iocoder.yudao.module.antchain.framework.restClient;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 蚂蚁链配置属性
 */
@Data
@Component
@ConfigurationProperties(prefix = "yudao.carbon.antchain")
public class AntChainProperties {

    /**
     * 是否启用
     */
    private Boolean enabled = false;

    /**
     * 链ID
     */
    private String chainId;

    /**
     * REST服务地址
     */
    private String restUrl;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 账户名称
     */
    private String account;

    /**
     * KMS密钥ID
     */
    private String kmsKeyId;

    /**
     * 默认Gas值
     */
    private Long defaultGas = 200000L;

    /**
     * 连接超时（毫秒）
     */
    private Integer connectTimeout = 30000;

    /**
     * 读取超时（毫秒）
     */
    private Integer readTimeout = 120000;

    /**
     * 最大重试次数
     */
    private Integer maxRetries = 3;

    /**
     * 是否启用自动验证
     */
    private Boolean autoVerify = true;

    /**
     * 验证重试次数
     */
    private Integer verifyRetries = 5;

    /**
     * 验证间隔（毫秒）
     */
    private Long verifyInterval = 5000L;
}