package cn.iocoder.yudao.module.carbon.api.productEmission.vo;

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

@Schema(description = "外部接口 - 产品碳排放数据新增/修改 Request VO")
@Data
public class ProductEmissionApiReqVO {

    @Schema(description = "产品ID", example = "19592")
    private Long productId;

    @Schema(description = "产品编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "产品编码不能为空")
    private String productCode;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "产品1")
    @NotEmpty(message = "产品名称不能为空")
    private String productName;

    @Schema(description = "产品规格")
    private String productSpec;

    @Schema(description = "产品型号")
    private String productModel;

    @Schema(description = "产品类别")
    private String productCategory;

    //    @Schema(description = "企业ID", example = "14763")
//    private Long enterpriseId;

    @Schema(description = "企业统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "企业统一社会信用代码不能为空")
    private String enterpriseCode;

    @Schema(description = "企业名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "XXX有限公司")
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

    @Schema(description = "生产批次")
    private String productionBatch;

    @Schema(description = "生产日期。格式：yyyy-MM-dd HH:mm:ss")
    @JsonDeserialize(using = FlexibleDateTimeDeserializer.class)
    private LocalDateTime productionDate;

    @Schema(description = "原材料阶段排放")
    private BigDecimal rawMaterialEmission;

    @Schema(description = "生产阶段排放")
    private BigDecimal productionEmission;

    @Schema(description = "运输阶段排放")
    private BigDecimal transportEmission;

    @Schema(description = "使用阶段排放")
    private BigDecimal usePhaseEmission;

    @Schema(description = "废弃处置排放")
    private BigDecimal endOfLifeEmission;

    @Schema(description = "材料碳排放")
    private BigDecimal materialEmission;

    @Schema(description = "能源碳排放")
    private BigDecimal energyEmission;

    @Schema(description = "过程碳排放")
    private BigDecimal processEmission;

    @Schema(description = "运输碳排放")
    private BigDecimal transportationEmission;

    @Schema(description = "包装碳排放")
    private BigDecimal packagingEmission;

    @Schema(description = "废弃物处理排放")
    private BigDecimal wasteEmission;

    @Schema(description = "产品重量（kg）")
    private BigDecimal productWeight;

    @Schema(description = "重量单位")
    private String weightUnit;

    @Schema(description = "产品体积（m³）")
    private BigDecimal productVolume;

    @Schema(description = "使用寿命（年）")
    private Integer serviceLife;

    @Schema(description = "功能单位")
    private String functionalUnit;

    @Schema(description = "功能单位数量")
    private BigDecimal functionalQuantity;

    @Schema(description = "生产数量")
    private BigDecimal productionQuantity;

    @Schema(description = "合格品数量")
    private BigDecimal qualifiedQuantity;

    @Schema(description = "生产时长（小时）")
    private BigDecimal productionDuration;

    @Schema(description = "生产车间")
    private String productionWorkshop;

    @Schema(description = "生产线")
    private String productionLine;

    @Schema(description = "计算方法")
    private String calculationMethod;

    @Schema(description = "计算标准")
    private String calculationStandard;

    @Schema(description = "数据取舍规则")
    private String dataCutoff;

    @Schema(description = "分配方法")
    private String allocationMethod;

    @Schema(description = "系统边界描述")
    private String systemBoundary;

    @Schema(description = "备注")
    private String remark;

//    @Schema(description = "创建者")
//    private String creator;

    @Schema(description = "碳排放明细列表")
    private List<EmissionDetailApiReqVO> emissionDetails;

}
