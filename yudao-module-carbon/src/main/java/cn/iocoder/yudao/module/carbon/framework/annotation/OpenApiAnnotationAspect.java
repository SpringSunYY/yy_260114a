package cn.iocoder.yudao.module.carbon.framework.annotation;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.module.carbon.dal.dataobject.apiKey.ApiKeyDO;
import cn.iocoder.yudao.module.carbon.service.apiKey.ApiKeyService;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.API_KEY_NOT_EXISTS;

/**
 * 外部接口api校验注解切面
 *
 * @Project: carbon
 * @Author: YY
 * @CreateTime: 2026-01-19  16:54
 * @Version: 1.0
 */
@Component
@Aspect
public class OpenApiAnnotationAspect {

    @Resource
    private ApiKeyService apiKeyService;

    @Pointcut("@annotation(openApiAnnotation)")
    public void openApiAnnotationPointcut(OpenApiAnnotation openApiAnnotation) {}

    @Before("openApiAnnotationPointcut(openApiAnnotation)")
    public void validateApiKey(JoinPoint joinPoint, OpenApiAnnotation openApiAnnotation) {
        // 检查注解是否启用
        if (!openApiAnnotation.enable()) {
            return;
        }

        // 获取当前请求
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
        HttpServletRequest request = attributes.getRequest();

        System.out.println("检测到 @OpenApiAnnotation 注解，开始校验: " +
            joinPoint.getSignature().getDeclaringTypeName() + "." + joinPoint.getSignature().getName());

        // 从请求头获取AK和SK
        String accessKeyId = request.getHeader("X-ak");
        String secretAccessKey = request.getHeader("X-sk");

        // 如果请求头中没有，则尝试从查询参数获取
        if (StrUtil.isBlank(accessKeyId)) {
            accessKeyId = request.getParameter("ak");
        }
        if (StrUtil.isBlank(secretAccessKey)) {
            secretAccessKey = request.getParameter("sk");
        }

        // 校验参数是否存在
        if (StrUtil.isBlank(accessKeyId) || StrUtil.isBlank(secretAccessKey)) {
            throw exception(API_KEY_NOT_EXISTS);
        }

        // 校验AK和SK
        ApiKeyDO apiKey = apiKeyService.validateApiKey(accessKeyId, secretAccessKey);
        if (apiKey == null) {
            throw exception(API_KEY_NOT_EXISTS);
        }
    }

}
