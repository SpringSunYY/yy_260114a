package cn.iocoder.yudao.module.carbon.controller.admin.emissionDetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 碳排放明细 Response VO")
@Data
@ExcelIgnoreUnannotated
public class EmissionDetailRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30402")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12367")
    @ExcelProperty("企业ID")
    private Long enterpriseId;

    @Schema(description = "企业统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("企业统一社会信用代码")
    private String enterpriseCode;

    @Schema(description = "来源类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty(value = "来源类型", converter = DictConvert.class)
    @DictFormat("carbon_emission_detail_source_type") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String sourceType;

    @Schema(description = "来源ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24330")
    @ExcelProperty("来源ID")
    private Long sourceId;

    @Schema(description = "来源编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("来源编码")
    private String sourceCode;

    @Schema(description = "排放类型编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("排放类型编码")
    private String emissionType;

    @Schema(description = "报告日期")
    @ExcelProperty("报告日期")
    private LocalDateTime reportDate;

    @Schema(description = "周开始日期（冗余来源表）")
    @ExcelProperty("周开始日期（冗余来源表）")
    private LocalDateTime reportStartDate;

    @Schema(description = "周结束日期（冗余来源表）")
    @ExcelProperty("周结束日期（冗余来源表）")
    private LocalDateTime reportEndDate;

    @Schema(description = "活动数据")
    @ExcelProperty("活动数据")
    private BigDecimal activityData;

    @Schema(description = "活动数据单位")
    @ExcelProperty("活动数据单位")
    private String activityUnit;

    @Schema(description = "排放因子")
    @ExcelProperty("排放因子")
    private BigDecimal emissionFactor;

    @Schema(description = "排放量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("排放量")
    private BigDecimal emissionAmount;

    @Schema(description = "计算方法")
    @ExcelProperty("计算方法")
    private String calculationMethod;

    @Schema(description = "数据来源")
    @ExcelProperty("数据来源")
    private String dataSource;

    @Schema(description = "数据质量等级: 1-高 2-中 3-低")
    @ExcelProperty(value = "数据质量等级: 1-高 2-中 3-低", converter = DictConvert.class)
    @DictFormat("carbon_data_quality") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer dataQuality;

    @Schema(description = "核查状态", example = "2")
    @ExcelProperty(value = "核查状态", converter = DictConvert.class)
    @DictFormat("carbon_carbon_enterprise") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer verificationStatus;

    @Schema(description = "数据状态", example = "1")
    @ExcelProperty(value = "数据状态", converter = DictConvert.class)
    @DictFormat("carbon_data_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer dataStatus;

    @Schema(description = "存证记录ID", example = "32533")
    @ExcelProperty("存证记录ID")
    private Long depositRecordId;

    @Schema(description = "存证状态", example = "2")
    @ExcelProperty(value = "存证状态", converter = DictConvert.class)
    @DictFormat("chain_deposit_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer depositStatus;

    @Schema(description = "备注", example = "你说的对")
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
