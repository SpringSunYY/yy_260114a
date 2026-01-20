package cn.iocoder.yudao.module.carbon.framework.annotation;

import cn.hutool.core.util.ReflectUtil;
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

    @Pointcut("@annotation(cn.iocoder.yudao.module.carbon.framework.annotation.OpenApiAnnotation)")
    public void openApiAnnotationPointcut() {}

    @Before("openApiAnnotationPointcut()")
    public void validateApiKey(JoinPoint joinPoint) {
        // 获取方法上的注解
        OpenApiAnnotation openApiAnnotation = getAnnotation(joinPoint);

        // 检查注解是否启用
        if (!openApiAnnotation.enable()) {
            return;
        }

        // 获取当前请求
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
        HttpServletRequest request = attributes.getRequest();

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

        // 初始化数据
        if (openApiAnnotation.init()) {
            initRequestData(joinPoint, openApiAnnotation.initField(), apiKey.getName());
        }

    }

    /**
     * 初始化请求数据
     *
     * @param joinPoint 连接点
     * @param fieldName 字段名
     * @param fieldValue 字段值
     */
    private void initRequestData(JoinPoint joinPoint, String fieldName, String fieldValue) {
        Object[] args = joinPoint.getArgs();
        if (args != null) {
            // 找到第一个非基本类型的参数
            for (Object arg : args) {
                if (arg != null && !isPrimitiveOrWrapper(arg.getClass())) {
                    try {
                        ReflectUtil.setFieldValue(arg, fieldName, fieldValue);
                    } catch (Exception e) {
                        // 忽略设置失败的情况，比如字段不存在
                    }
                    break;
                }
            }
        }
    }

    /**
     * 获取方法上的注解
     *
     * @param joinPoint 连接点
     * @return 注解实例
     */
    private OpenApiAnnotation getAnnotation(JoinPoint joinPoint) {
        try {
            return ((org.aspectj.lang.reflect.MethodSignature) joinPoint.getSignature())
                    .getMethod()
                    .getAnnotation(OpenApiAnnotation.class);
        } catch (Exception e) {
            // 如果上面的方法失败，尝试另一种方式
            try {
                Class<?> targetClass = joinPoint.getTarget().getClass();
                String methodName = joinPoint.getSignature().getName();
                Class<?>[] parameterTypes = ((org.aspectj.lang.reflect.MethodSignature) joinPoint.getSignature()).getParameterTypes();

                java.lang.reflect.Method method = targetClass.getMethod(methodName, parameterTypes);
                return method.getAnnotation(OpenApiAnnotation.class);
            } catch (Exception ex) {
                // 如果都失败了，返回默认注解
                return new OpenApiAnnotation() {
                    @Override
                    public Class<? extends java.lang.annotation.Annotation> annotationType() {
                        return OpenApiAnnotation.class;
                    }

                    @Override
                    public boolean enable() {
                        return true;
                    }

                    @Override
                    public boolean init() {
                        return true;
                    }

                    @Override
                    public String initField() {
                        return "creator";
                    }
                };
            }
        }
    }

    /**
     * 判断是否为基本类型或包装类型
     *
     * @param clazz 类
     * @return 是否为基本类型或包装类型
     */
    private boolean isPrimitiveOrWrapper(Class<?> clazz) {
        return clazz.isPrimitive() ||
               clazz == String.class ||
               clazz == Integer.class ||
               clazz == Long.class ||
               clazz == Double.class ||
               clazz == Float.class ||
               clazz == Boolean.class ||
               clazz == Character.class ||
               clazz == Byte.class ||
               clazz == Short.class;
    }

}
