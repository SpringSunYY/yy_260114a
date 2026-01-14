package cn.iocoder.yudao.module.carbon.controller.admin.workshop.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 车间信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CarbonWorkshopRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6827")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "车间编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("车间编码")
    private String workshopCode;

    @Schema(description = "车间名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("车间名称")
    private String workshopName;

    @Schema(description = "车间类型", example = "2")
    @ExcelProperty("车间类型")
    private String workshopType;

    @Schema(description = "车间面积（平方米）")
    @ExcelProperty("车间面积（平方米）")
    private BigDecimal area;

    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "9482")
    @ExcelProperty("企业ID")
    @ExcelIgnore
    private Long enterpriseId;

    @Schema(description = "企业名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "9482")
    @ExcelProperty("企业名称")
    private String enterpriseName;

    @Schema(description = "统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("统一社会信用代码")
    private String enterpriseCode;

    @Schema(description = "车间负责人")
    @ExcelProperty("车间负责人")
    private String manager;

    @Schema(description = "联系电话")
    @ExcelProperty("联系电话")
    private String phone;

    @Schema(description = "车间位置")
    @ExcelProperty("车间位置")
    private String location;

    @Schema(description = "生产线数量", example = "3927")
    @ExcelProperty("生产线数量")
    private Integer productionLineCount;

    @Schema(description = "员工数量", example = "29925")
    @ExcelProperty("员工数量")
    private Integer employeeCount;

    @Schema(description = "状态: 1-正常 2-停产 3-检修 0-停用", example = "2")
    @ExcelProperty("状态")
    private Integer status;

    @Schema(description = "投产日期")
    @ExcelProperty("投产日期")
    private LocalDateTime commissionDate;

    @Schema(description = "车间描述", example = "你猜")
    @ExcelProperty("车间描述")
    private String description;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
