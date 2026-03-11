package cn.iocoder.yudao.module.carbon.controller.admin.account.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 碳排账户配置分页 Request VO")
@Data
public class CarbonAccountPageReqVO extends PageParam {

    @Schema(description = "AK", example = "5690")
    private String accessKeyId;

    @Schema(description = "账户名称", example = "赵六")
    private String accountName;

    @Schema(description = "链编号", example = "28964")
    private String chainId;

    @Schema(description = "KMS密钥")
    private String kmsId;

    @Schema(description = "访问编号")
    private String accessId;

    @Schema(description = "访问密钥路径")
    private String accessKeyPath;

    @Schema(description = "REST接口地址", example = "https://rest.baas.alipay.com")
    private String restUrl;

    @Schema(description = "状态：0-禁用，1-启用")
    private Integer status;

    @Schema(description = "默认gas值")
    private Long defaultGas;

    @Schema(description = "配置类型：KMS密钥托管、SELF非托管", example = "1")
    private String configType;

    @Schema(description = "描述", example = "你猜")
    private String description;

    @Schema(description = "扩展配置")
    private String metadata;

    @Schema(description = "最后使用时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] lastUseTime;

    @Schema(description = "总存证次数")
    private Integer totalDepositCount;

    @Schema(description = "成功存证次数", example = "24421")
    private Integer successDepositCount;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}