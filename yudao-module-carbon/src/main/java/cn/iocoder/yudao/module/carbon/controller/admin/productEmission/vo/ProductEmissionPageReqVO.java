package cn.iocoder.yudao.module.carbon.controller.admin.productEmission.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 产品碳排放数据分页 Request VO")
@Data
public class ProductEmissionPageReqVO extends PageParam {

    @Schema(description = "企业名称", example = "王五")
    private String enterpriseName;

    @Schema(description = "产品编码")
    private String productCode;

    @Schema(description = "产品名称", example = "芋艿")
    private String productName;

    @Schema(description = "产品型号")
    private String productModel;

    @Schema(description = "产品类别")
    private String productCategory;

    @Schema(description = "报告日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] reportDate;

    @Schema(description = "报告开始日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] reportStartDate;

    @Schema(description = "报告结束日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] reportEndDate;

    @Schema(description = "生产批次")
    private String productionBatch;

    @Schema(description = "生产日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] productionDate;

    @Schema(description = "重量单位")
    private String weightUnit;

    @Schema(description = "功能单位")
    private String functionalUnit;

    @Schema(description = "生产车间")
    private String productionWorkshop;

    @Schema(description = "创建者")
    private String creator;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "数据状态", example = "1")
    private Integer dataStatus;

    @Schema(description = "存证状态", example = "1")
    private Integer depositStatus;

}
