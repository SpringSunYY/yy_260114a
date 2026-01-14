package cn.iocoder.yudao.module.antchain.config;

import com.antfinancial.mychain.baas.tool.restclient.RestClientProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * RestClientProperties 配置
 */
@Configuration
@Slf4j
public class RestClientPropertiesConfiguration {

    @Autowired
    private AntChainProperties antChainProperties;

    @Bean
    public RestClientProperties restClientProperties() {
        RestClientProperties restClientProperties = new RestClientProperties();

        // 链配置
        restClientProperties.setBizid(antChainProperties.getBizid());
        restClientProperties.setCipherSuit(antChainProperties.getCipherSuit());
        restClientProperties.setRestUrl(antChainProperties.getRestUrl());

        // REST身份认证
        restClientProperties.setAccessId(antChainProperties.getAccessId());
        restClientProperties.setAccessSecret(antChainProperties.getAccessSecret());

        // 托管账户配置
        restClientProperties.setAccount(antChainProperties.getAccount());
        restClientProperties.setKmsId(antChainProperties.getKmsId());

        // 非托管账户配置
        restClientProperties.setDefaultAccount(antChainProperties.getDefaultAccount());
        restClientProperties.setDefaultAccountKey(antChainProperties.getDefaultAccountKey());
        restClientProperties.setDefaultAccountPwd(antChainProperties.getDefaultAccountPwd());

        // 租户配置
        restClientProperties.setTenantid(antChainProperties.getTenantid());
        restClientProperties.setReadFileFromExt(antChainProperties.getReadFileFromExt());

        log.info("[蚂蚁链] RestClientProperties 初始化完成: bizid={}, restUrl={}",
                antChainProperties.getBizid(), antChainProperties.getRestUrl());

        return restClientProperties;
    }
}