package cn.iocoder.yudao.module.carbon.controller.admin.energydetail.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 能源数据详情分页 Request VO")
@Data
public class CarbonEnergyDetailPageReqVO extends PageParam {

    @Schema(description = "能源数据主表ID", example = "19015")
    private Long energyDataId;

    @Schema(description = "能源类型编码")
    private String energyTypeCode;

    @Schema(description = "能源类型名称", example = "赵六")
    private String energyTypeName;

    @Schema(description = "计量单位")
    private String energyUnit;

    @Schema(description = "用量")
    private BigDecimal usageAmount;

    @Schema(description = "能源成本（元）")
    private BigDecimal energyCost;

    @Schema(description = "折标系数")
    private BigDecimal standardCoefficient;

    @Schema(description = "折标量（标准煤，吨）")
    private BigDecimal standardAmount;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}