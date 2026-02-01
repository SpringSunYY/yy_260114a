package cn.iocoder.yudao.module.carbon.controller.admin.productEmission.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 产品碳排放数据 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProductEmissionRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12747")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "企业ID", example = "14763")
    @ExcelProperty("企业ID")
    private Long enterpriseId;

    @Schema(description = "企业统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("企业统一社会信用代码")
    private String enterpriseCode;

    @Schema(description = "企业名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("企业名称")
    private String enterpriseName;

    @Schema(description = "产品ID", example = "19592")
    @ExcelProperty("产品ID")
    private Long productId;

    @Schema(description = "产品编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("产品编码")
    private String productCode;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("产品名称")
    private String productName;

    @Schema(description = "产品规格")
    @ExcelProperty("产品规格")
    private String productSpec;

    @Schema(description = "产品型号")
    @ExcelProperty("产品型号")
    private String productModel;

    @Schema(description = "产品类别")
    @ExcelProperty("产品类别")
    private String productCategory;

    @Schema(description = "报告日期")
    @ExcelProperty("报告日期")
    private LocalDateTime reportDate;

    @Schema(description = "报告开始日期")
    @ExcelProperty("报告开始日期")
    private LocalDateTime reportStartDate;

    @Schema(description = "报告结束日期")
    @ExcelProperty("报告结束日期")
    private LocalDateTime reportEndDate;

    @Schema(description = "生产批次")
    @ExcelProperty("生产批次")
    private String productionBatch;

    @Schema(description = "生产日期")
    @ExcelProperty("生产日期")
    private LocalDateTime productionDate;

    @Schema(description = "原材料阶段排放")
    @ExcelProperty("原材料阶段排放")
    private BigDecimal rawMaterialEmission;

    @Schema(description = "生产阶段排放")
    @ExcelProperty("生产阶段排放")
    private BigDecimal productionEmission;

    @Schema(description = "运输阶段排放")
    @ExcelProperty("运输阶段排放")
    private BigDecimal transportEmission;

    @Schema(description = "使用阶段排放")
    @ExcelProperty("使用阶段排放")
    private BigDecimal usePhaseEmission;

    @Schema(description = "废弃处置排放")
    @ExcelProperty("废弃处置排放")
    private BigDecimal endOfLifeEmission;

    @Schema(description = "材料碳排放")
    @ExcelProperty("材料碳排放")
    private BigDecimal materialEmission;

    @Schema(description = "能源碳排放")
    @ExcelProperty("能源碳排放")
    private BigDecimal energyEmission;

    @Schema(description = "过程碳排放")
    @ExcelProperty("过程碳排放")
    private BigDecimal processEmission;

    @Schema(description = "运输碳排放")
    @ExcelProperty("运输碳排放")
    private BigDecimal transportationEmission;

    @Schema(description = "包装碳排放")
    @ExcelProperty("包装碳排放")
    private BigDecimal packagingEmission;

    @Schema(description = "废弃物处理排放")
    @ExcelProperty("废弃物处理排放")
    private BigDecimal wasteEmission;

    @Schema(description = "产品重量（kg）")
    @ExcelProperty("产品重量（kg）")
    private BigDecimal productWeight;

    @Schema(description = "重量单位")
    @ExcelProperty("重量单位")
    private String weightUnit;

    @Schema(description = "产品体积（m³）")
    @ExcelProperty("产品体积（m³）")
    private BigDecimal productVolume;

    @Schema(description = "使用寿命（年）")
    @ExcelProperty("使用寿命（年）")
    private Integer serviceLife;

    @Schema(description = "功能单位")
    @ExcelProperty("功能单位")
    private String functionalUnit;

    @Schema(description = "功能单位数量")
    @ExcelProperty("功能单位数量")
    private BigDecimal functionalQuantity;

    @Schema(description = "生产数量")
    @ExcelProperty("生产数量")
    private BigDecimal productionQuantity;

    @Schema(description = "合格品数量")
    @ExcelProperty("合格品数量")
    private BigDecimal qualifiedQuantity;

    @Schema(description = "生产时长（小时）")
    @ExcelProperty("生产时长（小时）")
    private BigDecimal productionDuration;

    @Schema(description = "生产车间")
    @ExcelProperty("生产车间")
    private String productionWorkshop;

    @Schema(description = "生产线")
    @ExcelProperty("生产线")
    private String productionLine;

    @Schema(description = "计算方法")
    @ExcelProperty("计算方法")
    private String calculationMethod;

    @Schema(description = "计算标准")
    @ExcelProperty("计算标准")
    private String calculationStandard;

    @Schema(description = "数据取舍规则")
    @ExcelProperty("数据取舍规则")
    private String dataCutoff;

    @Schema(description = "分配方法")
    @ExcelProperty("分配方法")
    private String allocationMethod;

    @Schema(description = "系统边界描述")
    @ExcelProperty("系统边界描述")
    private String systemBoundary;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建者")
    @ExcelProperty("创建者")
    private String creator;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "数据状态", example = "1")
    @ExcelProperty("数据状态")
    private Integer dataStatus;

    @Schema(description = "存证状态", example = "1")
    @ExcelProperty("存证状态")
    private Integer depositStatus;

    @Schema(description = "存证记录ID", example = "12345")
    @ExcelProperty("存证记录ID")
    private Long depositRecordId;

}
