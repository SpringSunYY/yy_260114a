package cn.iocoder.yudao.module.carbon.dal.dataobject.equipmentEmission;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 设备碳排放数据 DO
 *
 * @author 芋道源码
 */
@TableName("carbon_equipment_emission")
@KeySequence("carbon_equipment_emission_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EquipmentEmissionDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 企业ID
     */
    private Long enterpriseId;
    /**
     * 企业统一社会信用代码
     */
    private String enterpriseCode;
    /**
     * 企业名称
     */
    private String enterpriseName;
    /**
     * 车间ID
     */
    private Long workshopId;
    /**
     * 车间编码
     */
    private String workshopCode;
    /**
     * 设备ID
     */
    private Long equipmentId;
    /**
     * 设备编码
     */
    private String equipmentCode;
    /**
     * 设备名称
     */
    private String equipmentName;
    /**
     * 设备类型
     */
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
    private String dataSource;
    /**
     * 数据状态
     *
     */
    private Integer dataStatus;
    /**
     * 存证记录
     */
    private Long depositRecordId;
    /**
     * 存证状态
     *
     */
    private Integer depositStatus;
    /**
     * 备注
     */
    private String remark;
    /**
     * 扩展数据
     */
    private String extData;


}
