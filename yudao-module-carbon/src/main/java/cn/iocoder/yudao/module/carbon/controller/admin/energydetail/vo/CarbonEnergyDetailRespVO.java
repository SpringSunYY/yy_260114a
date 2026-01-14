package cn.iocoder.yudao.module.carbon.controller.admin.energydetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 能源数据详情 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CarbonEnergyDetailRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19177")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "能源数据主表ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19015")
    @ExcelProperty("能源数据主表ID")
    private Long energyDataId;

    @Schema(description = "能源类型编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("能源类型编码")
    private String energyTypeCode;

    @Schema(description = "能源类型名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("能源类型名称")
    private String energyTypeName;

    @Schema(description = "计量单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("计量单位")
    private String energyUnit;

    @Schema(description = "用量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("用量")
    private BigDecimal usageAmount;

    @Schema(description = "能源成本（元）")
    @ExcelProperty("能源成本（元）")
    private BigDecimal energyCost;

    @Schema(description = "折标系数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("折标系数")
    private BigDecimal standardCoefficient;

    @Schema(description = "折标量（标准煤，吨）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("折标量（标准煤，吨）")
    private BigDecimal standardAmount;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}