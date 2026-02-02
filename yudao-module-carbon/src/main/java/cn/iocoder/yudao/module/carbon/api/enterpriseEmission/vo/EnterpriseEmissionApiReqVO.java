package cn.iocoder.yudao.module.carbon.api.enterpriseEmission.vo;

import cn.iocoder.yudao.module.carbon.api.emissionDetail.vo.EmissionDetailApiReqVO;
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

@Schema(description = "外部接口 - 企业碳排放数据保存 Request VO")
@Data
public class EnterpriseEmissionApiReqVO {

    @Schema(description = "企业ID", example = "1")
    private Long enterpriseId;

    @Schema(description = "企业统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "企业统一社会信用代码不能为空")
    private String enterpriseCode;

    @Schema(description = "企业名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "xxxx有限公司")
    @NotEmpty(message = "企业名称不能为空")
    private String enterpriseName;

    @Schema(description = "上报日期（默认当前日期），格式：yyyy-MM-dd HH:mm:ss")
    @JsonDeserialize(using = FlexibleDateTimeDeserializer.class)
    private LocalDateTime reportDate;

    @Schema(description = "报告开始日期，格式：yyyy-MM-dd HH:mm:ss")
    @JsonDeserialize(using = FlexibleDateTimeDeserializer.class)
    @NotNull(message = "报告开始日期不能为空")
    private LocalDateTime reportStartDate;

    @Schema(description = "报告结束日期，格式：yyyy-MM-dd HH:mm:ss")
    @JsonDeserialize(using = FlexibleDateTimeDeserializer.class)
    @NotNull(message = "报告结束日期不能为空")
    private LocalDateTime reportEndDate;

    @Schema(description = "总碳排放", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "总碳排放不能为空")
    private BigDecimal totalEmission;

    @Schema(description = "能源碳排放（吨CO2当量）")
    private BigDecimal energyEmission;

    @Schema(description = "物料碳排放（吨CO2当量）")
    private BigDecimal materialEmission;

    @Schema(description = "原材料碳排放")
    private BigDecimal rawMaterialEmission;

    @Schema(description = "辅料碳排放")
    private BigDecimal auxiliaryMaterialEmission;

    @Schema(description = "过程碳排放（吨CO2当量）")
    private BigDecimal processEmission;

    @Schema(description = "计算方法")
    private String calculationMethod;

    @Schema(description = "工业总产值（万元）")
    private BigDecimal totalOutputValue;

    @Schema(description = "工业增加值（万元）")
    private BigDecimal addedValue;

    @Schema(description = "职工总数")
    private Integer totalEmployees;

    @Schema(description = "建筑面积")
    private BigDecimal totalFloorArea;

    @Schema(description = "配额分配量")
    private BigDecimal quotaAllocation;

    @Schema(description = "配额消耗量")
    private BigDecimal quotaConsumption;

    @Schema(description = "配额结余")
    private BigDecimal quotaBalance;

//    @Schema(description = "数据来源")
//    private String dataSource;
//
//    @Schema(description = "数据质量等级: 1-高 2-中 3-低")
//    private Integer dataQuality;
//
//    @Schema(description = "数据状态", example = "1")
//    private Integer dataStatus;
//
//    @Schema(description = "存证记录ID", example = "5689")
//    private Long depositRecordId;
//
//    @Schema(description = "存证状态", example = "1")
//    private Integer depositStatus;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "扩展数据")
    private String extData;

//    @Schema(description = "创建者")
//    private String creator;

    @Schema(description = "碳排放明细列表")
    private List<EmissionDetailApiReqVO> emissionDetails;

}
