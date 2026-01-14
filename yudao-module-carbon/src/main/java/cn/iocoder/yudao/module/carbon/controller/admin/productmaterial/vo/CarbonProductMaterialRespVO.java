package cn.iocoder.yudao.module.carbon.controller.admin.productmaterial.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 产品-物料关联 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CarbonProductMaterialRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25733")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15656")
    @ExcelProperty("企业ID")
    private Long enterpriseId;

    @Schema(description = "产品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10572")
    @ExcelProperty("产品ID")
    private Long productId;

    @Schema(description = "物料ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "31330")
    @ExcelProperty("物料ID")
    private Long materialId;

    @Schema(description = "物料类型: RAW-原材料 AUX-辅料", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("物料类型: RAW-原材料 AUX-辅料")
    private String materialType;

    @Schema(description = "单件产品物料用量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("单件产品物料用量")
    private BigDecimal materialUsage;

    @Schema(description = "废料率")
    @ExcelProperty("废料率")
    private BigDecimal wasteRate;

    @Schema(description = "是否主要物料")
    @ExcelProperty("是否主要物料")
    private Boolean isMainMaterial;

    @Schema(description = "使用工序阶段")
    @ExcelProperty("使用工序阶段")
    private String processStage;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}