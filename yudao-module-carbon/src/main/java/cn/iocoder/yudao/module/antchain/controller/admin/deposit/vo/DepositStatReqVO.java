package cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Data
@ToString(callSuper = true)
@Schema(description = "管理后台 - 存证统计请求 VO")
public class DepositStatReqVO {

    @Schema(description = "统计开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime startTime;

    @Schema(description = "统计结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime endTime;

    @Schema(description = "统计维度", example = "day", allowableValues = {"hour", "day", "week", "month"})
    private String dimension = "day";

    @Schema(description = "业务类型", example = "contract")
    private String bizType;

    @Schema(description = "账户名", example = "能碳数据可信存证")
    private String account;

    @Schema(description = "是否包含详细数据", example = "false")
    private Boolean includeDetails = false;
}
