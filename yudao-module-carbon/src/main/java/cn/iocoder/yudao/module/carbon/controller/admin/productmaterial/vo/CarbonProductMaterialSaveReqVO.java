package cn.iocoder.yudao.module.carbon.controller.admin.productmaterial.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 产品-物料关联新增/修改 Request VO")
@Data
public class CarbonProductMaterialSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25733")
    private Long id;

    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15656")
    @NotNull(message = "企业ID不能为空")
    private Long enterpriseId;

    @Schema(description = "产品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10572")
    @NotNull(message = "产品ID不能为空")
    private Long productId;

    @Schema(description = "物料ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "31330")
    @NotNull(message = "物料ID不能为空")
    private Long materialId;

    @Schema(description = "物料类型: RAW-原材料 AUX-辅料", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotEmpty(message = "物料类型: RAW-原材料 AUX-辅料不能为空")
    private String materialType;

    @Schema(description = "单件产品物料用量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "单件产品物料用量不能为空")
    private BigDecimal materialUsage;

    @Schema(description = "废料率")
    private BigDecimal wasteRate;

    @Schema(description = "是否主要物料")
    private Boolean isMainMaterial;

    @Schema(description = "使用工序阶段")
    private String processStage;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}