package cn.iocoder.yudao.module.carbon.framework.annotation;

import java.lang.annotation.*;

/**
 * 外部接口api校验注解
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface OpenApiAnnotation {
    /**
     * 当前类或方法是否开启数据权限
     * 即使不添加 @OpenApiAnnotation 注解，默认是开启状态
     * 可通过设置 enable 为 false 禁用
     */
    boolean enable() default true;

    /**
     * 是否需要初始化字段
     */
    boolean init() default true;

    /**
     * 需要初始化字段
     */
    String initField() default "creator";
}
