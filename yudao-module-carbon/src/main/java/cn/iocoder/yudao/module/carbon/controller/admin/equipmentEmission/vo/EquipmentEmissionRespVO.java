package cn.iocoder.yudao.module.carbon.controller.admin.equipmentEmission.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 设备碳排放数据 Response VO")
@Data
@ExcelIgnoreUnannotated
public class EquipmentEmissionRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5728")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "企业ID", example = "12589")
    @ExcelProperty("企业ID")
    private Long enterpriseId;

    @Schema(description = "企业统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("企业统一社会信用代码")
    private String enterpriseCode;

    @Schema(description = "企业名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("企业名称")
    private String enterpriseName;

    @Schema(description = "车间ID", example = "6062")
    @ExcelProperty("车间ID")
    private Long workshopId;

    @Schema(description = "车间编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("车间编码")
    private String workshopCode;

    @Schema(description = "设备ID", example = "120")
    @ExcelProperty("设备ID")
    private Long equipmentId;

    @Schema(description = "设备编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("设备编码")
    private String equipmentCode;

    @Schema(description = "设备名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("设备名称")
    private String equipmentName;

    @Schema(description = "设备类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("设备类型")
    private String equipmentType;

    @Schema(description = "报告日期")
    @ExcelProperty("报告日期")
    private LocalDateTime reportDate;

    @Schema(description = "报告开始日期")
    @ExcelProperty("报告开始日期")
    private LocalDateTime reportStartDate;

    @Schema(description = "报告结束日期")
    @ExcelProperty("报告结束日期")
    private LocalDateTime reportEndDate;

    @Schema(description = "额定功率")
    @ExcelProperty("额定功率")
    private BigDecimal ratedPower;

    @Schema(description = "实际功率")
    @ExcelProperty("实际功率")
    private BigDecimal actualPower;

    @Schema(description = "负载率")
    @ExcelProperty("负载率")
    private BigDecimal loadRate;

    @Schema(description = "运行温度")
    @ExcelProperty("运行温度")
    private BigDecimal operatingTemperature;

    @Schema(description = "运行压力")
    @ExcelProperty("运行压力")
    private BigDecimal operatingPressure;

    @Schema(description = "流量")
    @ExcelProperty("流量")
    private BigDecimal flowRate;

    @Schema(description = "振动值")
    @ExcelProperty("振动值")
    private BigDecimal vibration;

    @Schema(description = "噪声值")
    @ExcelProperty("噪声值")
    private BigDecimal noiseLevel;

    @Schema(description = "能耗总量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("能耗总量")
    private BigDecimal energyConsumption;

    @Schema(description = "能耗单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("能耗单位")
    private String energyUnit;

    @Schema(description = "尖峰时段能耗")
    @ExcelProperty("尖峰时段能耗")
    private BigDecimal peakConsumption;

    @Schema(description = "平时段能耗")
    @ExcelProperty("平时段能耗")
    private BigDecimal flatConsumption;

    @Schema(description = "谷时段能耗")
    @ExcelProperty("谷时段能耗")
    private BigDecimal valleyConsumption;

    @Schema(description = "功率因数")
    @ExcelProperty("功率因数")
    private BigDecimal powerFactor;

    @Schema(description = "产出数量")
    @ExcelProperty("产出数量")
    private BigDecimal outputQuantity;

    @Schema(description = "产出单位")
    @ExcelProperty("产出单位")
    private String outputUnit;

    @Schema(description = "良品数量")
    @ExcelProperty("良品数量")
    private BigDecimal goodQuantity;

    @Schema(description = "废品数量")
    @ExcelProperty("废品数量")
    private BigDecimal rejectQuantity;

    @Schema(description = "生产效率")
    @ExcelProperty("生产效率")
    private BigDecimal productionRate;

    @Schema(description = "单位产出能耗")
    @ExcelProperty("单位产出能耗")
    private BigDecimal specificEnergyConsumption;

    @Schema(description = "能效比")
    @ExcelProperty("能效比")
    private BigDecimal energyEfficiency;

    @Schema(description = "能源成本")
    @ExcelProperty("能源成本")
    private BigDecimal energyCost;

    @Schema(description = "单位产出碳排放")
    @ExcelProperty("单位产出碳排放")
    private BigDecimal unitEmission;

    @Schema(description = "数据来源")
    @ExcelProperty("数据来源")
    private String dataSource;

    @Schema(description = "数据状态", example = "1")
    @ExcelProperty(value = "数据状态", converter = DictConvert.class)
    @DictFormat("carbon_data_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer dataStatus;

    @Schema(description = "存证记录", example = "6921")
    @ExcelProperty("存证记录")
    private Long depositRecordId;

    @Schema(description = "存证状态", example = "1")
    @ExcelProperty(value = "存证状态", converter = DictConvert.class)
    @DictFormat("chain_deposit_verify_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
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
