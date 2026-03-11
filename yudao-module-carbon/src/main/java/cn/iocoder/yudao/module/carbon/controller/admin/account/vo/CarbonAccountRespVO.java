package cn.iocoder.yudao.module.carbon.controller.admin.account.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

import static cn.iocoder.yudao.module.carbon.enums.DictTypeConstants.CARBON_COMMON_STATUS;

@Schema(description = "管理后台 - 碳排账户配置 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CarbonAccountRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "8890")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "账户名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("账户名称")
    private String accountName;

    @Schema(description = "账户地址", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("账户地址")
    private String account;

    @Schema(description = "链编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "28964")
    @ExcelProperty("链编号")
    private String chainId;

    @Schema(description = "KMS密钥", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("KMS密钥")
    private String kmsId;

    @Schema(description = "访问编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("访问编号")
    private String accessId;

    @Schema(description = "访问密钥路径", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("访问密钥路径")
    private String accessKeyPath;

    @Schema(description = "REST接口地址", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://rest.baas.alipay.com")
    @ExcelProperty("REST接口地址")
    private String restUrl;

    @Schema(description = "状态：0-禁用，1-启用", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "状态：0-禁用，1-启用", converter = DictConvert.class)
    @DictFormat(CARBON_COMMON_STATUS)
    private Integer status;

    @Schema(description = "默认gas值")
    @ExcelProperty("默认gas值")
    private Long defaultGas;

    @Schema(description = "配置类型：KMS密钥托管、SELF非托管", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("配置类型：KMS密钥托管、SELF非托管")
    private String configType;

    @Schema(description = "描述", example = "你猜")
    @ExcelProperty("描述")
    private String description;

    @Schema(description = "扩展配置")
    @ExcelProperty("扩展配置")
    private String metadata;

    @Schema(description = "最后使用时间")
    @ExcelProperty("最后使用时间")
    private LocalDateTime lastUseTime;

    @Schema(description = "总存证次数", example = "13031")
    @ExcelProperty("总存证次数")
    private Integer totalDepositCount;

    @Schema(description = "成功存证次数", example = "24421")
    @ExcelProperty("成功存证次数")
    private Integer successDepositCount;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
