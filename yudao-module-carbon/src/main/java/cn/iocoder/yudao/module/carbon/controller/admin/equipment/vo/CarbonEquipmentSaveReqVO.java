package cn.iocoder.yudao.module.carbon.controller.admin.equipment.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import javax.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.module.carbon.enums.DictTypeConstants.CARBON_EQUIPMENT_STATUS;
import static cn.iocoder.yudao.module.carbon.enums.DictTypeConstants.CARBON_EQUIPMENT_TYPE;

@Schema(description = "管理后台 - 设备信息新增/修改 Request VO")
@Data
public class CarbonEquipmentSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19476")
    private Long id;

    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "26047")
    @NotNull(message = "企业不能为空")
    private Long enterpriseId;

    @Schema(description = "统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "统一社会信用代码不能为空")
    private String enterpriseCode;

    @Schema(description = "所属车间", example = "5015")
    private Long workshopId;

    @Schema(description = "车间编码")
    private String workshopCode;

    @Schema(description = "设备编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "设备编码不能为空")
    private String equipmentCode;

    @Schema(description = "设备名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "设备名称不能为空")
    private String equipmentName;

    @Schema(description = "设备类型", example = "1")
    @DictFormat(CARBON_EQUIPMENT_TYPE)
    private Integer equipmentType;

    @Schema(description = "是否关键设备")
    private Boolean isKeyEquipment;

    @Schema(description = "设备规格")
    private String specifications;

    @Schema(description = "生产厂家")
    private String manufacturer;

    @Schema(description = "设备型号")
    private String model;

    @Schema(description = "额定功率（kW）")
    private BigDecimal power;

    @Schema(description = "安装日期")
    private LocalDate installDate;

    @Schema(description = "投产日期")
    private LocalDate commissionDate;

    @Schema(description = "年运行小时数（h）")
    private BigDecimal annualRunningHours;

    @Schema(description = "碳排放因子（tCO₂e/kWh）")
    private BigDecimal carbonEmissionFactor;

    @Schema(description = "数据来源")
    private String dataSource;

    @Schema(description = "上链哈希值")
    private String blockHash;

    @Schema(description = "上链状态：0-未上链 1-已上链 2-上链失败", example = "1")
    private Integer chainStatus;

    @Schema(description = "链上交易ID", example = "693")
    private String chainTransactionId;

    @Schema(description = "上链时间")
    private LocalDateTime chainTime;

    @Schema(description = "状态: 1-正常 2-故障 3-维护 0-停用", example = "1")
    @DictFormat(CARBON_EQUIPMENT_STATUS)
    private Integer status;

}