package cn.iocoder.yudao.module.carbon.controller.admin.material.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 物料基础信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CarbonMaterialRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "22200")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10474")
    @ExcelProperty("企业ID")
    private Long enterpriseId;

    @Schema(description = "统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("统一社会信用代码")
    private String enterpriseCode;

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "物料名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "物料类型: RAW-原材料 AUX-辅料", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("物料类型: RAW-原材料 AUX-辅料")
    private String materialType;

    @Schema(description = "排放类型编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("排放类型编码")
    private String emissionTypeCode;

    @Schema(description = "物料规格")
    @ExcelProperty("物料规格")
    private String specifications;

    @Schema(description = "计量单位")
    @ExcelProperty("计量单位")
    private String unit;

    @Schema(description = "默认排放因子")
    @ExcelProperty("默认排放因子")
    private BigDecimal defaultEmissionFactor;

    @Schema(description = "供应商")
    @ExcelProperty("供应商")
    private String supplier;

    @Schema(description = "采购价格（元/单位）", example = "22558")
    @ExcelProperty("采购价格（元/单位）")
    private BigDecimal purchasePrice;

    @Schema(description = "存储位置")
    @ExcelProperty("存储位置")
    private String storageLocation;

    @Schema(description = "安全库存")
    @ExcelProperty("安全库存")
    private BigDecimal safetyStock;

    @Schema(description = "状态: 1-正常 0-停用", example = "2")
    @ExcelProperty("状态: 1-正常 0-停用")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
