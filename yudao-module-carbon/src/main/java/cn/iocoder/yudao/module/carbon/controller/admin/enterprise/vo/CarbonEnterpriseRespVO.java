package cn.iocoder.yudao.module.carbon.controller.admin.enterprise.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.module.carbon.enums.DictTypeConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 碳排企业信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CarbonEnterpriseRespVO {

    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30990")
    @ExcelProperty("企业ID")
    private Long id;

    @Schema(description = "统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("统一社会信用代码")
    private String code;

    @Schema(description = "企业名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("企业名称")
    private String name;

    @Schema(description = "行业代码")
    @ExcelProperty("行业代码")
    @DictFormat(DictTypeConstants.CARBON_ENTERPRISE_INDUSTRY)
    private String industryCode;

    @Schema(description = "所在地区", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("所在地区")
    private Integer area;

    @Schema(description = "所在地区", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("所在地区")
    private String areaName;

    @Schema(description = "详细地址")
    @ExcelProperty("详细地址")
    private String address;

    @Schema(description = "联系人")
    @ExcelProperty("联系人")
    private String contactPerson;

    @Schema(description = "联系电话")
    @ExcelProperty("联系电话")
    private String contactPhone;

    @Schema(description = "邮箱")
    @ExcelProperty("邮箱")
    private String email;

    @Schema(description = "状态: 1-正常 0-停用", example = "2")
    @ExcelProperty("状态: 1-正常 0-停用")
    @DictFormat(DictTypeConstants.CARBON_COMMON_STATUS)
    private Integer status;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
