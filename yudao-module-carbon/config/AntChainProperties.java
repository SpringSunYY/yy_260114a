package cn.iocoder.yudao.module.antchain.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 蚂蚁链配置属性
 * 对应 mychain.rest 配置前缀
 */
@Data
@Component
@ConfigurationProperties(prefix = "mychain.rest")
public class AntChainProperties {

    // 链配置
    private String bizid;
    private String cipherSuit;
    private String restUrl;

    // REST身份认证
    private String accessId;
    private String accessSecret;

    // 托管账户配置
    private String account;
    private String kmsId;

    // 非托管账户配置
    private String defaultAccount;
    private String defaultAccountKey;
    private String defaultAccountPwd;

    // 租户配置
    private String tenantid;
    private Boolean readFileFromExt;

    // 网络配置
    private Integer connectTimeout = 10000;
    private Integer readTimeout = 30000;

    // RestTemplate 配置
    private Integer maxTotal = 200;
    private Integer defaultMaxPerRoute = 50;
    private Integer validateAfterInactivity = 2000;
}