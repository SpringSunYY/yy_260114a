package cn.iocoder.yudao.module.carbon.controller.admin.enterpriseEmission.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 企业碳排放数据 Response VO")
@Data
@ExcelIgnoreUnannotated
public class EnterpriseEmissionRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2127")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "企业ID", example = "1414")
    @ExcelProperty("企业ID")
    private Long enterpriseId;

    @Schema(description = "企业统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("企业统一社会信用代码")
    private String enterpriseCode;

    @Schema(description = "企业名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("企业名称")
    private String enterpriseName;

    @Schema(description = "报告日期")
    @ExcelProperty("报告日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime reportDate;

    @Schema(description = "报告开始日期")
    @ExcelProperty("报告开始日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime reportStartDate;

    @Schema(description = "报告结束日期")
    @ExcelProperty("报告结束日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime reportEndDate;

    @Schema(description = "总碳排放", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("总碳排放")
    private BigDecimal totalEmission;

    @Schema(description = "能源碳排放（吨CO2当量）")
    @ExcelProperty("能源碳排放（吨CO2当量）")
    private BigDecimal energyEmission;

    @Schema(description = "物料碳排放（吨CO2当量）")
    @ExcelProperty("物料碳排放（吨CO2当量）")
    private BigDecimal materialEmission;

    @Schema(description = "原材料碳排放")
    @ExcelProperty("原材料碳排放")
    private BigDecimal rawMaterialEmission;

    @Schema(description = "辅料碳排放")
    @ExcelProperty("辅料碳排放")
    private BigDecimal auxiliaryMaterialEmission;

    @Schema(description = "过程碳排放（吨CO2当量）")
    @ExcelProperty("过程碳排放（吨CO2当量）")
    private BigDecimal processEmission;

    @Schema(description = "计算方法")
    @ExcelProperty("计算方法")
    private String calculationMethod;

    @Schema(description = "工业总产值（万元）")
    @ExcelProperty("工业总产值（万元）")
    private BigDecimal totalOutputValue;

    @Schema(description = "工业增加值（万元）")
    @ExcelProperty("工业增加值（万元）")
    private BigDecimal addedValue;

    @Schema(description = "职工总数")
    @ExcelProperty("职工总数")
    private Integer totalEmployees;

    @Schema(description = "建筑面积")
    @ExcelProperty("建筑面积")
    private BigDecimal totalFloorArea;

    @Schema(description = "配额分配量")
    @ExcelProperty("配额分配量")
    private BigDecimal quotaAllocation;

    @Schema(description = "配额消耗量")
    @ExcelProperty("配额消耗量")
    private BigDecimal quotaConsumption;

    @Schema(description = "配额结余")
    @ExcelProperty("配额结余")
    private BigDecimal quotaBalance;

    @Schema(description = "数据来源")
    @ExcelProperty("数据来源")
    private String dataSource;

    @Schema(description = "数据质量等级: 1-高 2-中 3-低")
    @ExcelProperty(value = "数据质量等级: 1-高 2-中 3-低", converter = DictConvert.class)
    @DictFormat("carbon_data_quality") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer dataQuality;

    @Schema(description = "数据状态", example = "1")
    @ExcelProperty(value = "数据状态", converter = DictConvert.class)
    @DictFormat("carbon_data_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer dataStatus;

    @Schema(description = "存证记录ID", example = "5689")
    @ExcelProperty("存证记录ID")
    private Long depositRecordId;

    @Schema(description = "存证状态", example = "1")
    @ExcelProperty(value = "存证状态", converter = DictConvert.class)
    @DictFormat("chain_deposit_verify_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer depositStatus;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "扩展数据")
    @ExcelProperty("扩展数据")
    private String extData;

    @Schema(description = "创建者")
    @ExcelProperty("创建者")
    private String creator;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
