package cn.iocoder.yudao.module.carbon.controller.admin.energydetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 能源数据详情新增/修改 Request VO")
@Data
public class CarbonEnergyDetailSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19177")
    private Long id;

    @Schema(description = "能源数据主表ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19015")
    @NotNull(message = "能源数据主表ID不能为空")
    private Long energyDataId;

    @Schema(description = "能源类型编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "能源类型编码不能为空")
    private String energyTypeCode;

    @Schema(description = "能源类型名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "能源类型名称不能为空")
    private String energyTypeName;

    @Schema(description = "计量单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "计量单位不能为空")
    private String energyUnit;

    @Schema(description = "用量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "用量不能为空")
    private BigDecimal usageAmount;

    @Schema(description = "能源成本（元）")
    private BigDecimal energyCost;

    @Schema(description = "折标系数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "折标系数不能为空")
    private BigDecimal standardCoefficient;

    @Schema(description = "折标量（标准煤，吨）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "折标量（标准煤，吨）不能为空")
    private BigDecimal standardAmount;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}