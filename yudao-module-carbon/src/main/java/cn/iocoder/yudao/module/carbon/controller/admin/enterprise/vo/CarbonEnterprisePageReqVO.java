package cn.iocoder.yudao.module.carbon.controller.admin.enterprise.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 碳排企业信息分页 Request VO")
@Data
public class CarbonEnterprisePageReqVO extends PageParam {

    @Schema(description = "统一社会信用代码")
    private String code;

    @Schema(description = "企业名称", example = "赵六")
    private String name;

    @Schema(description = "行业代码")
    private String industryCode;

    @Schema(description = "所在地区（省市县三级）")
    private Long area;

    @Schema(description = "详细地址")
    private String address;

    @Schema(description = "联系人")
    private String contactPerson;

    @Schema(description = "联系电话")
    private String contactPhone;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "状态: 1-正常 0-停用", example = "2")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}