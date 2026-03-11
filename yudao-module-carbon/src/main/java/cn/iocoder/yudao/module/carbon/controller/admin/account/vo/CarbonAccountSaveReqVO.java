package cn.iocoder.yudao.module.carbon.controller.admin.account.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.module.carbon.enums.DictTypeConstants.CARBON_COMMON_STATUS;

@Schema(description = "管理后台 - 碳排账户配置新增/修改 Request VO")
@Data
public class CarbonAccountSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "8890")
    private Long id;

    @Schema(description = "账户名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "账户名称不能为空")
    private String accountName;

    @Schema(description = "账户地址", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "账户地址不能为空")
    private String account;

    @Schema(description = "链编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "28964")
    @NotEmpty(message = "链编号不能为空")
    private String chainId;

    @Schema(description = "KMS密钥", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "KMS密钥不能为空")
    private String kmsId;

    @Schema(description = "访问编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "访问编号不能为空")
    private String accessId;

    @Schema(description = "访问密钥路径", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "访问密钥路径不能为空")
    private String accessKeyPath;

    @Schema(description = "REST接口地址", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://rest.baas.alipay.com")
    @NotEmpty(message = "REST接口地址不能为空")
    private String restUrl;

    @Schema(description = "默认gas值")
    private Long defaultGas;

    @Schema(description = "配置类型：KMS密钥托管、SELF非托管", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "配置类型：KMS密钥托管、SELF非托管不能为空")
    private String configType;

    @Schema(description = "描述", example = "你猜")
    private String description;

    @Schema(description = "扩展配置")
    private String metadata;

    @Schema(description = "最后使用时间")
    private LocalDateTime lastUseTime;

    @Schema(description = "总存证次数", example = "13031")
    private Integer totalDepositCount;

    @Schema(description = "成功存证次数", example = "24421")
    private Integer successDepositCount;

    @Schema(description = "状态", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "状态不能为空")
    @DictFormat(CARBON_COMMON_STATUS)
    private Integer status;

}