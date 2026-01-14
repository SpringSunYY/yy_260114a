package cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Data
@ToString(callSuper = true)
@Schema(description = "管理后台 - 验证存证请求 VO")
public class DepositVerifyReqVO {

    @Schema(description = "存证记录ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "存证记录ID不能为空")
    private Long id;

    @Schema(description = "原始内容（用于对比验证）", requiredMode = Schema.RequiredMode.REQUIRED,
            example = "合同编号：CT20231201001，签约方：xxx，签约时间：2023-12-01")
    @NotBlank(message = "原始内容不能为空")
    private String originalContent;

    @Schema(description = "验证类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "content")
    @NotBlank(message = "验证类型不能为空")
    @Size(max = 50, message = "验证类型长度不能超过50个字符")
    private String verifyType;

    @Schema(description = "验证方法", example = "hash_compare")
    @Size(max = 100, message = "验证方法长度不能超过100个字符")
    private String verifyMethod;

    @Schema(description = "是否同步验证链上状态", example = "true")
    private Boolean syncChainStatus = true;

    @Schema(description = "验证备注", example = "合同审核时验证")
    @Size(max = 500, message = "验证备注长度不能超过500个字符")
    private String remark;
}
