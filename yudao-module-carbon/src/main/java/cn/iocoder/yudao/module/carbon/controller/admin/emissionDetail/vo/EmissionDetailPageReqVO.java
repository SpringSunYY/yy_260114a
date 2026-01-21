package cn.iocoder.yudao.module.carbon.controller.admin.emissionDetail.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 碳排放明细分页 Request VO")
@Data
public class EmissionDetailPageReqVO extends PageParam {

    @Schema(description = "企业ID", example = "12367")
    private Long enterpriseId;

    @Schema(description = "企业统一社会信用代码")
    private String enterpriseCode;

    @Schema(description = "来源ID", example = "12367")
    private String sourceId;

    @Schema(description = "来源类型", example = "2")
    private String sourceType;

    @Schema(description = "来源编码")
    private String sourceCode;

    @Schema(description = "排放类型编码", example = "1")
    private String emissionType;

    @Schema(description = "报告日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] reportDate;

    @Schema(description = "周开始日期（冗余来源表）")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] reportStartDate;

    @Schema(description = "周结束日期（冗余来源表）")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] reportEndDate;

    @Schema(description = "活动数据单位")
    private String activityUnit;

    @Schema(description = "数据质量等级: 1-高 2-中 3-低")
    private Integer dataQuality;

    @Schema(description = "核查状态", example = "2")
    private Integer verificationStatus;

    @Schema(description = "数据状态", example = "1")
    private Integer dataStatus;

    @Schema(description = "存证状态", example = "2")
    private Integer depositStatus;

    @Schema(description = "创建者")
    private String creator;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
