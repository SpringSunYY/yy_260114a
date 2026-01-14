package cn.iocoder.yudao.module.carbon.framework.web.config;

import cn.iocoder.yudao.framework.swagger.config.YudaoSwaggerAutoConfiguration;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * antChain 模块的 web 组件的 Configuration
 *
 * @author 芋道源码
 */

/**
 * Carbon 模块的 web 组件的 Configuration
 *
 * @author 陈虎
 */
@Configuration(proxyBeanMethods = false)
public class CarbonWebConfiguration {

    /**
     * Carbon 模块的 API 分组
     */
    @Bean
    public GroupedOpenApi carbonGroupedOpenApi() {
        return YudaoSwaggerAutoConfiguration.buildGroupedOpenApi("carbon");
    }

}
