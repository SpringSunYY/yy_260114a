package cn.iocoder.yudao.module.antchain.config;

import com.antfinancial.mychain.baas.tool.restclient.RestClient;
import com.antfinancial.mychain.baas.tool.restclient.RestClientProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.retry.annotation.EnableRetry;
import org.springframework.web.client.RestTemplate;

import javax.annotation.PostConstruct;
import java.io.IOException;

/**
 * 蚂蚁链 RestClient 配置
 */
@Configuration
@EnableRetry
@Slf4j
public class AntChainRestClientConfiguration {

    @Autowired
    private AntChainProperties antChainProperties;

    /**
     * 创建 RestClient Bean
     * 处理构造函数可能抛出的 IOException
     */
    @Bean
    public RestClient restClient(RestTemplate restTemplate, RestClientProperties restClientProperties) {
        try {
            log.info("[蚂蚁链] 开始初始化 RestClient...");

            // 使用正确的构造函数
            RestClient restClient = new RestClient(restTemplate, restClientProperties);

            log.info("[蚂蚁链] RestClient 初始化成功, bizid: {}, restUrl: {}",
                    antChainProperties.getBizid(), antChainProperties.getRestUrl());
            return restClient;

        } catch (IOException e) {
            log.error("[蚂蚁链] RestClient 初始化失败 - IOException", e);
            throw new RuntimeException("蚂蚁链 RestClient 初始化失败: " + e.getMessage(), e);
        } catch (Exception e) {
            log.error("[蚂蚁链] RestClient 初始化失败", e);
            throw new RuntimeException("蚂蚁链 RestClient 初始化失败", e);
        }
    }

    @PostConstruct
    public void init() {
        log.info("[蚂蚁链] 配置加载完成: bizid={}, restUrl={}, account={}",
                antChainProperties.getBizid(),
                antChainProperties.getRestUrl(),
                antChainProperties.getAccount());

        // 设置系统超时属性
        System.setProperty("sun.net.client.defaultConnectTimeout",
                String.valueOf(antChainProperties.getConnectTimeout()));
        System.setProperty("sun.net.client.defaultReadTimeout",
                String.valueOf(antChainProperties.getReadTimeout()));
    }
}