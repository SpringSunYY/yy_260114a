package cn.iocoder.yudao.module.carbon.controller.admin.enterprise.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 碳排企业信息更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonEnterpriseUpdateReqVO extends CarbonEnterpriseBaseVO {

    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "企业ID不能为空")
    private Long id;

    @Schema(description = "统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED, example = "913100001000000000")
    @NotEmpty(message = "统一社会信用代码不能为空")
    private String code;

    @Schema(description = "企业名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "某某有限公司")
    @NotEmpty(message = "企业名称不能为空")
    private String name;

}