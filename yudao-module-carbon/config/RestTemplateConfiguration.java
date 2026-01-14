package cn.iocoder.yudao.module.antchain.config;

import lombok.extern.slf4j.Slf4j;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import java.util.concurrent.TimeUnit;

/**
 * RestTemplate 配置
 */
@Configuration
@Slf4j
public class RestTemplateConfiguration {

    @Autowired
    private AntChainProperties antChainProperties;

    /**
     * 连接池管理
     */
    @Bean
    public PoolingHttpClientConnectionManager poolingHttpClientConnectionManager() {
        PoolingHttpClientConnectionManager connectionManager = new PoolingHttpClientConnectionManager();
        // 最大连接数
        connectionManager.setMaxTotal(antChainProperties.getMaxTotal());
        // 每个路由的最大连接数
        connectionManager.setDefaultMaxPerRoute(antChainProperties.getDefaultMaxPerRoute());
        // 在从连接池获取连接时，连接不活跃多长时间后需要进行验证，默认为2s
        connectionManager.setValidateAfterInactivity(antChainProperties.getValidateAfterInactivity());
        return connectionManager;
    }

    /**
     * HttpClient
     */
    @Bean
    public CloseableHttpClient httpClient(PoolingHttpClientConnectionManager connectionManager) {
        RequestConfig requestConfig = RequestConfig.custom()
                .setConnectTimeout(antChainProperties.getConnectTimeout())
                .setSocketTimeout(antChainProperties.getReadTimeout())
                .setConnectionRequestTimeout(5000) // 从连接池获取连接的超时时间
                .build();

        return HttpClientBuilder.create()
                .setConnectionManager(connectionManager)
                .setDefaultRequestConfig(requestConfig)
                .evictIdleConnections(30L, TimeUnit.SECONDS) // 定期清理空闲连接
                .build();
    }

    /**
     * RestTemplate
     */
    @Bean
    public RestTemplate restTemplate(CloseableHttpClient httpClient) {
        HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory();
        requestFactory.setHttpClient(httpClient);

        RestTemplate restTemplate = new RestTemplate(requestFactory);
        log.info("[蚂蚁链] RestTemplate 初始化完成");
        return restTemplate;
    }
}