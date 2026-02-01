package cn.iocoder.yudao.module.carbon.core.biz.dto.equipmentEmission;

import cn.iocoder.yudao.framework.common.util.json.databind.NullToEmptyStringSerializer;
import cn.iocoder.yudao.module.carbon.core.biz.dto.emissionDetail.EmissionDetailChainDTO;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 设备碳排放链式 DTO
 *
 * @Project: carbon
 * @Author: YY
 * @CreateTime: 2026-01-31
 * @Version: 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL) // 序列化时忽略null值
public class EquipmentEmissionChainDTO {

    /**
     * 企业ID
     */
    private Long enterpriseId;
    /**
     * 企业统一社会信用代码
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String enterpriseCode;
    /**
     * 企业名称
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String enterpriseName;
    /**
     * 车间ID
     */
    private Long workshopId;
    /**
     * 车间编码
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String workshopCode;
    /**
     * 设备ID
     */
    private Long equipmentId;
    /**
     * 设备编码
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String equipmentCode;
    /**
     * 设备名称
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String equipmentName;
    /**
     * 设备类型
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String equipmentType;
    /**
     * 报告日期
     */
    private LocalDateTime reportDate;
    /**
     * 报告开始日期
     */
    private LocalDateTime reportStartDate;
    /**
     * 报告结束日期
     */
    private LocalDateTime reportEndDate;
    /**
     * 额定功率
     */
    private BigDecimal ratedPower;
    /**
     * 实际功率
     */
    private BigDecimal actualPower;
    /**
     * 负载率
     */
    private BigDecimal loadRate;
    /**
     * 运行温度
     */
    private BigDecimal operatingTemperature;
    /**
     * 运行压力
     */
    private BigDecimal operatingPressure;
    /**
     * 流量
     */
    private BigDecimal flowRate;
    /**
     * 振动值
     */
    private BigDecimal vibration;
    /**
     * 噪声值
     */
    private BigDecimal noiseLevel;
    /**
     * 能耗总量
     */
    private BigDecimal energyConsumption;
    /**
     * 能耗单位
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String energyUnit;
    /**
     * 尖峰时段能耗
     */
    private BigDecimal peakConsumption;
    /**
     * 平时段能耗
     */
    private BigDecimal flatConsumption;
    /**
     * 谷时段能耗
     */
    private BigDecimal valleyConsumption;
    /**
     * 功率因数
     */
    private BigDecimal powerFactor;
    /**
     * 产出数量
     */
    private BigDecimal outputQuantity;
    /**
     * 产出单位
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String outputUnit;
    /**
     * 良品数量
     */
    private BigDecimal goodQuantity;
    /**
     * 废品数量
     */
    private BigDecimal rejectQuantity;
    /**
     * 生产效率
     */
    private BigDecimal productionRate;
    /**
     * 单位产出能耗
     */
    private BigDecimal specificEnergyConsumption;
    /**
     * 能效比
     */
    private BigDecimal energyEfficiency;
    /**
     * 能源成本
     */
    private BigDecimal energyCost;
    /**
     * 单位产出碳排放
     */
    private BigDecimal unitEmission;
    /**
     * 数据来源
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String dataSource;
    /**
     * 数据状态
     */
    private Integer dataStatus;
    /**
     * 存证记录ID
     */
    private Long depositRecordId;
    /**
     * 存证状态
     */
    private Integer depositStatus;
    /**
     * 备注
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String remark;
    /**
     * 扩展数据
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String extData;

    /**
     * 碳排放明细列表
     */
    private List<EmissionDetailChainDTO> emissionDetails;
}