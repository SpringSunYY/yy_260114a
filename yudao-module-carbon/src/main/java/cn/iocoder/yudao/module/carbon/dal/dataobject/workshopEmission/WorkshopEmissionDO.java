package cn.iocoder.yudao.module.carbon.dal.dataobject.workshopEmission;

import cn.iocoder.yudao.module.carbon.enums.DepositStatusEnum;
import cn.iocoder.yudao.module.carbon.enums.EmissionDataStatusEnum;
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
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 车间碳排放汇总 DO
 *
 * @author 芋道源码
 */
@TableName("carbon_workshop_emission")
@KeySequence("carbon_workshop_emission_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkshopEmissionDO extends BaseDO {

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
     * 总碳排放
     */
    private BigDecimal totalEmission;
    /**
     * 能源碳排放（吨CO2当量）
     */
    private BigDecimal energyEmission;
    /**
     * 物料碳排放（吨CO2当量）
     */
    private BigDecimal materialEmission;
    /**
     * 原材料碳排放（吨CO2当量）
     */
    private BigDecimal rawMaterialEmission;
    /**
     * 辅料碳排放（吨CO2当量）
     */
    private BigDecimal auxiliaryMaterialEmission;
    /**
     * 过程碳排放（吨CO2当量）
     */
    private BigDecimal processEmission;
    /**
     * 计划产量
     */
    private BigDecimal productionPlan;
    /**
     * 实际产量
     */
    private BigDecimal actualOutput;
    /**
     * 计划完成率（%）
     */
    private BigDecimal completionRate;
    /**
     * 合格品产量
     */
    private BigDecimal qualifiedOutput;
    /**
     * 合格率
     */
    private BigDecimal qualifiedRate;
    /**
     * 停产时间
     */
    private BigDecimal downtimeHours;
    /**
     * 设备总数
     */
    private Integer equipmentCount;
    /**
     * 运行设备数
     */
    private Integer runningEquipment;
    /**
     * 设备利用率（%）
     */
    private BigDecimal equipmentUtilization;
    /**
     * 平均负载率（%）
     */
    private BigDecimal avgLoadRate;
    /**
     * 数据来源
     */
    private String dataSource;
    /**
     * 数据状态
     *
     * 枚举 {@link EmissionDataStatusEnum}
     */
    private Integer dataStatus;
    /**
     * 存证记录ID
     */
    private Long depositRecordId;
    /**
     * 存证状态
     *
     * 枚举 {@link DepositStatusEnum}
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
