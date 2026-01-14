package cn.iocoder.yudao.module.carbon.controller.admin.energytype.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 能源类型字典新增/修改 Request VO")
@Data
public class CarbonEnergyTypeSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2052")
    private Long id;

    @Schema(description = "能源类型编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "能源类型编码不能为空")
    private String energyCode;

    @Schema(description = "能源类型名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "能源类型名称不能为空")
    private String energyName;

    @Schema(description = "计量单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "计量单位不能为空")
    private String energyUnit;

    @Schema(description = "能源分类：electricity-电力，water-水，fuel-燃料，renewable-可再生能源")
    private String energyCategory;

    @Schema(description = "转换为标准煤系数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "转换为标准煤系数不能为空")
    private BigDecimal coefficient;

    @Schema(description = "状态：0-停用 1-启用", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "状态：0-停用 1-启用不能为空")
    private Integer status;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}