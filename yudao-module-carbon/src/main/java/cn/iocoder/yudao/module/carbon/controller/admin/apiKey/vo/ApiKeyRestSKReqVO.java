package cn.iocoder.yudao.module.carbon.controller.admin.apiKey.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;

@Schema(description = "管理后台 - APIKEY信息新增/修改 Request VO")
@Data
public class ApiKeyRestSKReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "16512")
    private Long id;

    @Schema(description = "SK", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456")
    @NotEmpty(message = "SK不能为空")
    @Length(min = 4, max = 16, message = "SK长度为 4-16 位")
    private String secretAccessKey;
}
