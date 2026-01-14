package cn.iocoder.yudao.module.carbon.controller.admin.enterprise.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.module.carbon.framework.operatelog.core.CrmEnterpriseIndustryParseFunction;
import com.mzt.logapi.starter.annotation.DiffLogField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import javax.validation.constraints.*;

import static cn.iocoder.yudao.module.carbon.enums.DictTypeConstants.CARBON_ENTERPRISE_INDUSTRY;
import static cn.iocoder.yudao.module.carbon.enums.DictTypeConstants.CARBON_COMMON_STATUS;

@Schema(description = "管理后台 - 碳排企业信息新增/修改 Request VO")
@Data
public class CarbonEnterpriseSaveReqVO {

    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30990")
    private Long id;

    @Schema(description = "统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "统一社会信用代码不能为空")
    private String code;

    @Schema(description = "企业名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "企业名称不能为空")
    private String name;

    @Schema(description = "所属行业", example = "1")
    @DiffLogField(name = "所属行业", function = CrmEnterpriseIndustryParseFunction.NAME)
    @DictFormat(CARBON_ENTERPRISE_INDUSTRY)
    private String industryCode;

    @Schema(description = "所在地区", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "所在地区（省市县三级）不能为空")
    private Long area;

    @Schema(description = "详细地址")
    private String address;

    @Schema(description = "联系人")
    private String contactPerson;

    @Schema(description = "联系电话")
    private String contactPhone;

    @Schema(description = "邮箱")
    private String email;

    // 状态: 1-正常 0-停用
    @Schema(description = "状态", example = "2")
    @DictFormat(CARBON_COMMON_STATUS)
    private Integer status;

}