package cn.iocoder.yudao.module.carbon.api.equipmentEmission.vo;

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

@Schema(description = "外部接口 - 设备碳排放数据新增/修改 Request VO")
@Data
public class EquipmentEmissionApiReqVO {


    @Schema(description = "企业ID", example = "12589")
    private Long enterpriseId;

    @Schema(description = "企业统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "企业统一社会信用代码不能为空")
    private String enterpriseCode;

    @Schema(description = "企业名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "企业名称不能为空")
    private String enterpriseName;

    @Schema(description = "车间ID", example = "6062")
    private Long workshopId;

    @Schema(description = "车间编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "车间编码不能为空")
    private String workshopCode;

    @Schema(description = "设备ID", example = "120")
    private Long equipmentId;

    @Schema(description = "设备编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "设备编码不能为空")
    private String equipmentCode;

    @Schema(description = "设备名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "设备名称不能为空")
    private String equipmentName;

    @Schema(description = "设备类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "设备类型不能为空")
    private String equipmentType;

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

    @Schema(description = "额定功率")
    private BigDecimal ratedPower;

    @Schema(description = "实际功率")
    private BigDecimal actualPower;

    @Schema(description = "负载率")
    private BigDecimal loadRate;

    @Schema(description = "运行温度")
    private BigDecimal operatingTemperature;

    @Schema(description = "运行压力")
    private BigDecimal operatingPressure;

    @Schema(description = "流量")
    private BigDecimal flowRate;

    @Schema(description = "振动值")
    private BigDecimal vibration;

    @Schema(description = "噪声值")
    private BigDecimal noiseLevel;

    @Schema(description = "能耗总量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "能耗总量不能为空")
    private BigDecimal energyConsumption;

    @Schema(description = "能耗单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "能耗单位不能为空")
    private String energyUnit;

    @Schema(description = "尖峰时段能耗")
    private BigDecimal peakConsumption;

    @Schema(description = "平时段能耗")
    private BigDecimal flatConsumption;

    @Schema(description = "谷时段能耗")
    private BigDecimal valleyConsumption;

    @Schema(description = "功率因数")
    private BigDecimal powerFactor;

    @Schema(description = "产出数量")
    private BigDecimal outputQuantity;

    @Schema(description = "产出单位")
    private String outputUnit;

    @Schema(description = "良品数量")
    private BigDecimal goodQuantity;

    @Schema(description = "废品数量")
    private BigDecimal rejectQuantity;

    @Schema(description = "生产效率")
    private BigDecimal productionRate;

    @Schema(description = "单位产出能耗")
    private BigDecimal specificEnergyConsumption;

    @Schema(description = "能效比")
    private BigDecimal energyEfficiency;

    @Schema(description = "能源成本")
    private BigDecimal energyCost;

    @Schema(description = "单位产出碳排放")
    private BigDecimal unitEmission;

    @Schema(description = "数据来源")
    private String dataSource;

    @Schema(description = "数据状态", example = "1")
    private Integer dataStatus;

    @Schema(description = "存证记录", example = "6921")
    private Long depositRecordId;

    @Schema(description = "存证状态", example = "1")
    private Integer depositStatus;

    @Schema(description = "备注", example = "随便")
    private String remark;

    @Schema(description = "扩展数据")
    private String extData;

    @Schema(description = "创建者")
    private String creator;

    @Schema(description = "碳排放明细列表")
    private List<EmissionDetailApiReqVO> emissionDetails;

}
