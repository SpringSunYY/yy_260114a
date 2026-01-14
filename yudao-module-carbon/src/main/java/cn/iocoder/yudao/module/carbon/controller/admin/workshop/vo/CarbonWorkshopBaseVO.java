package cn.iocoder.yudao.module.carbon.controller.admin.workshop.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

/**
 * 车间信息 Base VO，提供给添加、修改、详细的子 VO 使用
 */
@Data
public class CarbonWorkshopBaseVO {

    @Schema(description = "企业ID", example = "1024")
    private Long enterpriseId;

    @Schema(description = "统一社会信用代码", example = "913100001000000000")
    @Size(max = 50, message = "统一社会信用代码长度不能超过50个字符")
    private String enterpriseCode;

    @Schema(description = "车间编码", example = "WS001")
    @Size(max = 50, message = "车间编码长度不能超过50个字符")
    private String workshopCode;

    @Schema(description = "车间名称", example = "一号车间")
    @Size(max = 200, message = "车间名称长度不能超过200个字符")
    private String workshopName;

    @Schema(description = "车间类型", example = "生产车间")
    @Size(max = 50, message = "车间类型长度不能超过50个字符")
    private String workshopType;

    @Schema(description = "车间面积（平方米）", example = "1000.00")
    private BigDecimal area;

    @Schema(description = "车间负责人", example = "李四")
    @Size(max = 100, message = "车间负责人长度不能超过100个字符")
    private String manager;

    @Schema(description = "联系电话", example = "13800138001")
    @Size(max = 20, message = "联系电话长度不能超过20个字符")
    private String phone;

    @Schema(description = "车间位置", example = "厂区东侧")
    @Size(max = 500, message = "车间位置长度不能超过500个字符")
    private String location;

    @Schema(description = "生产线数量", example = "5")
    private Integer productionLineCount;

    @Schema(description = "员工数量", example = "50")
    private Integer employeeCount;

    @Schema(description = "状态: 1-正常 2-停产 3-检修 0-停用", example = "1")
    private Integer status;

    @Schema(description = "投产日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDateTime commissionDate;

    @Schema(description = "车间描述", example = "主要负责产品生产")
    private String description;

    @Schema(description = "租户ID", example = "1")
    private Long tenantId;

}