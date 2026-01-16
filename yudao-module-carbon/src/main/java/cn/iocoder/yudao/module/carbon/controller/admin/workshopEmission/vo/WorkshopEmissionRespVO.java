package cn.iocoder.yudao.module.carbon.controller.admin.workshopEmission.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 车间碳排放汇总 Response VO")
@Data
@ExcelIgnoreUnannotated
public class WorkshopEmissionRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "22704")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "企业ID", example = "12623")
    @ExcelProperty("企业ID")
    private Long enterpriseId;

    @Schema(description = "企业统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("企业统一社会信用代码")
    private String enterpriseCode;

    @Schema(description = "企业名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("企业名称")
    private String enterpriseName;

    @Schema(description = "车间ID", example = "18586")
    @ExcelProperty("车间ID")
    private Long workshopId;

    @Schema(description = "车间编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("车间编码")
    private String workshopCode;

    @Schema(description = "报告日期")
    @ExcelProperty("报告日期")
    private LocalDateTime reportDate;

    @Schema(description = "报告开始日期")
    @ExcelProperty("报告开始日期")
    private LocalDateTime reportStartDate;

    @Schema(description = "报告结束日期")
    @ExcelProperty("报告结束日期")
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

    @Schema(description = "原材料碳排放（吨CO2当量）")
    @ExcelProperty("原材料碳排放（吨CO2当量）")
    private BigDecimal rawMaterialEmission;

    @Schema(description = "辅料碳排放（吨CO2当量）")
    @ExcelProperty("辅料碳排放（吨CO2当量）")
    private BigDecimal auxiliaryMaterialEmission;

    @Schema(description = "过程碳排放（吨CO2当量）")
    @ExcelProperty("过程碳排放（吨CO2当量）")
    private BigDecimal processEmission;

    @Schema(description = "计划产量")
    @ExcelProperty("计划产量")
    private BigDecimal productionPlan;

    @Schema(description = "实际产量")
    @ExcelProperty("实际产量")
    private BigDecimal actualOutput;

    @Schema(description = "计划完成率（%）")
    @ExcelProperty("计划完成率（%）")
    private BigDecimal completionRate;

    @Schema(description = "合格品产量")
    @ExcelProperty("合格品产量")
    private BigDecimal qualifiedOutput;

    @Schema(description = "合格率")
    @ExcelProperty("合格率")
    private BigDecimal qualifiedRate;

    @Schema(description = "停产时间")
    @ExcelProperty("停产时间")
    private BigDecimal downtimeHours;

    @Schema(description = "设备总数", example = "12125")
    @ExcelProperty("设备总数")
    private Integer equipmentCount;

    @Schema(description = "运行设备数")
    @ExcelProperty("运行设备数")
    private Integer runningEquipment;

    @Schema(description = "设备利用率（%）")
    @ExcelProperty("设备利用率（%）")
    private BigDecimal equipmentUtilization;

    @Schema(description = "平均负载率（%）")
    @ExcelProperty("平均负载率（%）")
    private BigDecimal avgLoadRate;

    @Schema(description = "数据来源")
    @ExcelProperty("数据来源")
    private String dataSource;

    @Schema(description = "数据状态", example = "1")
    @ExcelProperty(value = "数据状态", converter = DictConvert.class)
    @DictFormat("carbon_data_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer dataStatus;

    @Schema(description = "存证记录ID", example = "5094")
    @ExcelProperty("存证记录ID")
    private Long depositRecordId;

    @Schema(description = "存证状态", example = "1")
    @ExcelProperty(value = "存证状态", converter = DictConvert.class)
    @DictFormat("chain_deposit_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer depositStatus;

    @Schema(description = "备注", example = "随便")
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
