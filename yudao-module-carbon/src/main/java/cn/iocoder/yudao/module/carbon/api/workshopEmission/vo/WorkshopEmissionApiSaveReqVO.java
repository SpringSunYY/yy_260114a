package cn.iocoder.yudao.module.carbon.api.workshopEmission.vo;

import cn.iocoder.yudao.module.carbon.api.emissionDetail.vo.EmissionDetailApiReqVO;
import cn.iocoder.yudao.module.carbon.framework.jackson.FlexibleDateTimeDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 车间碳排放汇总新增/修改 Request VO")
@Data
public class WorkshopEmissionApiSaveReqVO {


//    @Schema(description = "企业ID", example = "12623")
//    private Long enterpriseId;



//    @Schema(description = "车间ID", example = "18586")
//    private Long workshopId;

    @Schema(description = "车间编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "车间编码不能为空")
    private String workshopCode;

    @Schema(description = "企业统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "企业统一社会信用代码不能为空")
    private String enterpriseCode;

    @Schema(description = "企业名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "企业名称不能为空")
    private String enterpriseName;

    @Schema(description = "上报日期（默认当前日期），支持格式：yyyy-MM-dd HH:mm:ss")
    @JsonDeserialize(using = FlexibleDateTimeDeserializer.class)
    private LocalDateTime reportDate;

    @Schema(description = "报告开始日期，支持格式：yyyy-MM-dd HH:mm:ss")
    @JsonDeserialize(using = FlexibleDateTimeDeserializer.class)
    @NotEmpty(message = "报告开始日期不能为空")
    private LocalDateTime reportStartDate;

    @Schema(description = "报告结束日期，支持格式：yyyy-MM-dd HH:mm:ss")
    @JsonDeserialize(using = FlexibleDateTimeDeserializer.class)
    @NotEmpty(message = "报告结束日期不能为空")
    private LocalDateTime reportEndDate;

    @Schema(description = "总碳排放", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "总碳排放不能为空")
    private BigDecimal totalEmission;

    @Schema(description = "能源碳排放（吨CO2当量）")
    private BigDecimal energyEmission;

    @Schema(description = "物料碳排放（吨CO2当量）")
    private BigDecimal materialEmission;

    @Schema(description = "原材料碳排放（吨CO2当量）")
    private BigDecimal rawMaterialEmission;

    @Schema(description = "辅料碳排放（吨CO2当量）")
    private BigDecimal auxiliaryMaterialEmission;

    @Schema(description = "过程碳排放（吨CO2当量）")
    private BigDecimal processEmission;

    @Schema(description = "计划产量")
    private BigDecimal productionPlan;

    @Schema(description = "实际产量")
    private BigDecimal actualOutput;

    @Schema(description = "计划完成率（%）")
    private BigDecimal completionRate;

    @Schema(description = "合格品产量")
    private BigDecimal qualifiedOutput;

    @Schema(description = "合格率")
    private BigDecimal qualifiedRate;

    @Schema(description = "停产时间")
    private BigDecimal downtimeHours;

    @Schema(description = "设备总数", example = "12125")
    private Integer equipmentCount;

    @Schema(description = "运行设备数")
    private Integer runningEquipment;

    @Schema(description = "设备利用率（%）")
    private BigDecimal equipmentUtilization;

    @Schema(description = "平均负载率（%）")
    private BigDecimal avgLoadRate;

    @Schema(description = "备注", example = "随便")
    private String remark;

    @Schema(description = "扩展数据")
    private String extData;

    @Schema(description = "创建者")
    private String creator;

    @Schema(description = "碳排放明细列表")
    private List<EmissionDetailApiReqVO> emissionDetails;

    //    @Schema(description = "数据来源")
//    private String dataSource;
//
//    @Schema(description = "数据状态", example = "1")
//    private Integer dataStatus;
//
//    @Schema(description = "存证记录ID", example = "5094")
//    private Long depositRecordId;
//
//    @Schema(description = "存证状态", example = "1")
//    private Integer depositStatus;

}
