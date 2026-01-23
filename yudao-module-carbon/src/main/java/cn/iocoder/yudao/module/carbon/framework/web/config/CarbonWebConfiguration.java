package cn.iocoder.yudao.module.carbon.framework.web.config;

import cn.iocoder.yudao.framework.swagger.config.YudaoSwaggerAutoConfiguration;
import org.springdoc.core.customizers.OperationCustomizer;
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

    /**
     * Carbon 模块的 Open API 分组（外部接口）
     */
    @Bean
    public GroupedOpenApi carbonOpenGroupedOpenApi() {
        return GroupedOpenApi.builder()
                .group("carbon-open")
                .pathsToMatch("/api/carbon/open/**")
                .addOperationCustomizer(buildOperationIdCustomizer())
                .build();
    }

    /**
     * 核心：自定义OperationId生成规则，组合「类名前缀 + 方法名」
     */
    private static OperationCustomizer buildOperationIdCustomizer() {
        return (operation, handlerMethod) -> {
            // 1. 获取控制器类名（如 UserController）
            String className = handlerMethod.getBeanType().getSimpleName();
            // 2. 提取类名前缀（去除 Controller 后缀，如 UserController -> User）
            String classPrefix = className.replaceAll("Controller$", "");
            // 3. 获取方法名（如 list）
            String methodName = handlerMethod.getMethod().getName();
            // 4. 组合生成 operationId（如 User_list）
            String operationId = classPrefix + "_" + methodName;
            // 5. 设置自定义 operationId
            operation.setOperationId(operationId);
            return operation;
        };
    }

}
