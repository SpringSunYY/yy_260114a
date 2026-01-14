package cn.iocoder.yudao.module.carbon.controller.admin.equipment.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

import static cn.iocoder.yudao.module.carbon.enums.DictTypeConstants.CARBON_EQUIPMENT_TYPE;

@Schema(description = "管理后台 - 设备信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CarbonEquipmentRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19476")
    @ExcelProperty("主键ID")
    private Long id;



    @Schema(description = "设备编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("设备编码")
    private String equipmentCode;

    @Schema(description = "设备名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("设备名称")
    private String equipmentName;

    @Schema(description = "设备类型", example = "1")
    @ExcelProperty("设备类型")
    @DictFormat(CARBON_EQUIPMENT_TYPE)
    private Integer equipmentType;

    @Schema(description = "是否关键设备")
    @ExcelProperty("是否关键设备")
    private Boolean isKeyEquipment;

    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "26047")
    @ExcelProperty("企业ID")
    private Long enterpriseId;

    @Schema(description = "统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("统一社会信用代码")
    private String enterpriseCode;

    @Schema(description = "所属车间ID", example = "5015")
    @ExcelProperty("所属车间ID")
    private Long workshopId;

    @Schema(description = "车间编码")
    @ExcelProperty("车间编码")
    private String workshopCode;

    @Schema(description = "车间名称")
    @ExcelProperty("车间名称")
    private String workshopName;


    @Schema(description = "设备规格")
    @ExcelProperty("设备规格")
    private String specifications;

    @Schema(description = "生产厂家")
    @ExcelProperty("生产厂家")
    private String manufacturer;

    @Schema(description = "设备型号")
    @ExcelProperty("设备型号")
    private String model;

    @Schema(description = "额定功率（kW）")
    @ExcelProperty("额定功率（kW）")
    private BigDecimal power;

    @Schema(description = "安装日期")
    @ExcelProperty("安装日期")
    private LocalDate installDate;

    @Schema(description = "投产日期")
    @ExcelProperty("投产日期")
    private LocalDate commissionDate;

    @Schema(description = "年运行小时数（h）")
    @ExcelProperty("年运行小时数（h）")
    private BigDecimal annualRunningHours;

    @Schema(description = "碳排放因子（tCO₂e/kWh）")
    @ExcelProperty("碳排放因子（tCO₂e/kWh）")
    private BigDecimal carbonEmissionFactor;

    @Schema(description = "数据来源")
    @ExcelProperty("数据来源")
    private String dataSource;

    @Schema(description = "上链哈希值")
    @ExcelProperty("上链哈希值")
    private String blockHash;

    @Schema(description = "上链状态：0-未上链 1-已上链 2-上链失败", example = "1")
    @ExcelProperty("上链状态")
    private Integer chainStatus;

    @Schema(description = "链上交易ID", example = "693")
    @ExcelProperty("链上交易ID")
    private String chainTransactionId;

    @Schema(description = "上链时间")
    @ExcelProperty("上链时间")
    private LocalDateTime chainTime;

    @Schema(description = "状态: 1-正常 2-故障 3-维护 0-停用", example = "1")
    @ExcelProperty("状态")
    private Integer status;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
