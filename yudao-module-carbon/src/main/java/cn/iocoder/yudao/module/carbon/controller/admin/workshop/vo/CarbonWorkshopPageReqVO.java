package cn.iocoder.yudao.module.carbon.controller.admin.workshop.vo;

import lombok.*;

import java.time.LocalDate;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 车间信息分页 Request VO")
@Data
public class CarbonWorkshopPageReqVO extends PageParam {

    @Schema(description = "企业ID", example = "9482")
    private Long enterpriseId;

    @Schema(description = "统一社会信用代码")
    private String enterpriseCode;

    @Schema(description = "车间编码")
    private String workshopCode;

    @Schema(description = "车间名称", example = "王五")
    private String workshopName;

    @Schema(description = "车间类型", example = "2")
    private String workshopType;

    @Schema(description = "车间面积（平方米）")
    private BigDecimal area;

    @Schema(description = "车间负责人")
    private String manager;

    @Schema(description = "联系电话")
    private String phone;

    @Schema(description = "车间位置")
    private String location;

    @Schema(description = "生产线数量", example = "3927")
    private Integer productionLineCount;

    @Schema(description = "员工数量", example = "29925")
    private Integer employeeCount;

    @Schema(description = "状态: 1-正常 2-停产 3-检修 0-停用", example = "2")
    private Integer status;

    @Schema(description = "投产日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] commissionDate;

    @Schema(description = "车间描述", example = "你猜")
    private String description;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}