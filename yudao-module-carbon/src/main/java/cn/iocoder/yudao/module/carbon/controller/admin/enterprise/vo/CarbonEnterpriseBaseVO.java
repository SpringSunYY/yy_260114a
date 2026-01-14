package cn.iocoder.yudao.module.carbon.controller.admin.enterprise.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.Email;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 碳排企业信息 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class CarbonEnterpriseBaseVO {

    @Schema(description = "统一社会信用代码", example = "913100001000000000")
    @Size(max = 50, message = "统一社会信用代码长度不能超过50个字符")
    private String code;

    @Schema(description = "企业名称", example = "某某科技有限公司")
    @Size(max = 200, message = "企业名称长度不能超过200个字符")
    private String name;

    @Schema(description = "行业代码", example = "C26")
    @Size(max = 20, message = "行业代码长度不能超过20个字符")
    private String industryCode;

    @Schema(description = "所在地区（省市县三级）", example = "10086")
    private Long area;

    @Schema(description = "详细地址", example = "上海市浦东新区张江高科技园区")
    @Size(max = 500, message = "详细地址长度不能超过500个字符")
    private String address;

    @Schema(description = "联系人", example = "张三")
    @Size(max = 100, message = "联系人长度不能超过100个字符")
    private String contactPerson;

    @Schema(description = "联系电话", example = "13800138000")
    @Size(max = 20, message = "联系电话长度不能超过20个字符")
    private String contactPhone;

    @Schema(description = "邮箱", example = "contact@example.com")
    @Email(message = "邮箱格式不正确")
    @Size(max = 100, message = "邮箱长度不能超过100个字符")
    private String email;

    @Schema(description = "状态: 1-正常 0-停用", example = "1")
    private Integer status;

    @Schema(description = "租户ID", example = "1")
    private Long tenantId;

    @Schema(description = "创建时间", example = "2023-01-01 00:00:00")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime createTime;

    @Schema(description = "更新时间", example = "2023-01-01 00:00:00")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime updateTime;

}