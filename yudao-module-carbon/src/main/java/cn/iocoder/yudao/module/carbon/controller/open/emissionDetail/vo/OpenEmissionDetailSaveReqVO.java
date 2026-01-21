package cn.iocoder.yudao.module.carbon.controller.open.emissionDetail.vo;

import cn.iocoder.yudao.module.carbon.dal.dataobject.emissionDetail.EmissionDetailDO;
import cn.iocoder.yudao.module.carbon.framework.jackson.FlexibleDateTimeDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "外部接口 - 碳排放明细新增/修改 Request VO")
@Data
public class OpenEmissionDetailSaveReqVO {


    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12367")
    @NotNull(message = "企业ID不能为空")
    private Long enterpriseId;

    @Schema(description = "企业统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "企业统一社会信用代码不能为空")
    private String enterpriseCode;

    @Schema(description = "来源类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotEmpty(message = "来源类型不能为空")
    private String sourceType;

    @Schema(description = "来源ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24330")
    @NotNull(message = "来源ID不能为空")
    private Long sourceId;

    @Schema(description = "来源编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "来源编码不能为空")
    private String sourceCode;

    @Schema(description = "排放类型编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "排放类型编码不能为空")
    private String emissionType;

    @Schema(description = "报告日期，支持格式：yyyy-MM-dd HH:mm:ss 或时间戳(毫秒)")
    @JsonDeserialize(using = FlexibleDateTimeDeserializer.class)
    private LocalDateTime reportDate;

    @Schema(description = "周开始日期，支持格式：yyyy-MM-dd HH:mm:ss 或时间戳(毫秒)")
    @JsonDeserialize(using = FlexibleDateTimeDeserializer.class)
    private LocalDateTime reportStartDate;

    @Schema(description = "周结束日期，支持格式：yyyy-MM-dd HH:mm:ss 或时间戳(毫秒)")
    @JsonDeserialize(using = FlexibleDateTimeDeserializer.class)
    private LocalDateTime reportEndDate;

    @Schema(description = "活动数据")
    private BigDecimal activityData;

    @Schema(description = "活动数据单位")
    private String activityUnit;

    @Schema(description = "排放因子")
    private BigDecimal emissionFactor;

    @Schema(description = "排放量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "排放量不能为空")
    private BigDecimal emissionAmount;

    @Schema(description = "计算方法")
    private String calculationMethod;

    @Schema(description = "数据来源")
    private String dataSource;

    @Schema(description = "数据质量等级: 1-高 2-中 3-低")
    private Integer dataQuality;

    @Schema(description = "核查状态", example = "2")
    private Integer verificationStatus;

    @Schema(description = "数据状态", example = "1")
    private Integer dataStatus;

    @Schema(description = "存证记录ID", example = "32533")
    private Long depositRecordId;

    @Schema(description = "存证状态", example = "2")
    private Integer depositStatus;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "扩展数据")
    private String extData;

    @Schema(description = "创建者")
    private String creator;

}
