package cn.iocoder.yudao.module.carbon.controller.admin.equipmentEmission.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 设备碳排放数据分页 Request VO")
@Data
public class EquipmentEmissionPageReqVO extends PageParam {

    @Schema(description = "企业名称", example = "张三")
    private String enterpriseName;

    @Schema(description = "车间编码")
    private String workshopCode;

    @Schema(description = "设备编码")
    private String equipmentCode;

    @Schema(description = "设备名称", example = "张三")
    private String equipmentName;

    @Schema(description = "设备类型", example = "1")
    private String equipmentType;

    @Schema(description = "报告日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] reportDate;

    @Schema(description = "报告开始日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] reportStartDate;

    @Schema(description = "报告结束日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] reportEndDate;

    @Schema(description = "能耗单位")
    private String energyUnit;

    @Schema(description = "产出单位")
    private String outputUnit;

    @Schema(description = "数据状态", example = "1")
    private Integer dataStatus;

    @Schema(description = "存证状态", example = "1")
    private Integer depositStatus;

    @Schema(description = "创建者")
    private String creator;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
