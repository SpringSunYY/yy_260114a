package cn.iocoder.yudao.module.carbon.controller.admin.energydata.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 能源数据分页 Request VO")
@Data
public class CarbonEnergyDataPageReqVO extends PageParam {

    @Schema(description = "企业ID", example = "17063")
    private Long enterpriseId;

    @Schema(description = "企业统一社会信用代码")
    private String enterpriseCode;

    @Schema(description = "数据范围：enterprise-企业，workshop-车间，equipment-设备，product-产品")
    private String dataScope;

    @Schema(description = "数据业务ID", example = "8308")
    private Long dataBusinessId;

    @Schema(description = "报告日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] reportDate;

    @Schema(description = "总能耗（标准煤，吨）")
    private BigDecimal totalEnergy;

    @Schema(description = "总能源成本（元）")
    private BigDecimal totalCost;

    @Schema(description = "总用量（原始单位）")
    private BigDecimal totalUsage;

    @Schema(description = "数据来源")
    private String dataSource;

    @Schema(description = "数据质量等级: 1-高 2-中 3-低")
    private Integer dataQuality;

    @Schema(description = "数据状态: 0-草稿 1-提交 2-审核通过 3-审核驳回", example = "1")
    private Integer dataStatus;

    @Schema(description = "存证记录ID", example = "19909")
    private Long depositRecordId;

    @Schema(description = "存证状态: 0-未存证 1-存证中 2-存证成功 3-存证失败", example = "2")
    private Integer depositStatus;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "扩展数据")
    private String extData;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}