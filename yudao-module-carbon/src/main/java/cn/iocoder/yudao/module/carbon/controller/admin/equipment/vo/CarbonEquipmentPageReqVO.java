package cn.iocoder.yudao.module.carbon.controller.admin.equipment.vo;

import lombok.*;

import java.time.LocalDate;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 设备信息分页 Request VO")
@Data
public class CarbonEquipmentPageReqVO extends PageParam {

    @Schema(description = "企业ID", example = "26047")
    private Long enterpriseId;

    @Schema(description = "统一社会信用代码")
    private String enterpriseCode;

    @Schema(description = "所属车间ID", example = "5015")
    private Long workshopId;

    @Schema(description = "车间编码")
    private String workshopCode;

    @Schema(description = "设备编码")
    private String equipmentCode;

    @Schema(description = "设备名称", example = "张三")
    private String equipmentName;

    @Schema(description = "设备类型", example = "1")
    private Integer equipmentType;

    @Schema(description = "是否关键设备")
    private Boolean isKeyEquipment;

    @Schema(description = "状态: 1-正常 2-故障 3-维护 0-停用", example = "1")
    private Integer status;

    @Schema(description = "设备规格")
    private String specifications;

    @Schema(description = "生产厂家")
    private String manufacturer;

    @Schema(description = "设备型号")
    private String model;

    @Schema(description = "额定功率（kW）")
    private BigDecimal power;

    @Schema(description = "安装日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] installDate;

    @Schema(description = "投产日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] commissionDate;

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
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] chainTime;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}