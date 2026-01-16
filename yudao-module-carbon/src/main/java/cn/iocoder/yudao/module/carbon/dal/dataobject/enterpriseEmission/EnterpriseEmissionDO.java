package cn.iocoder.yudao.module.carbon.dal.dataobject.enterpriseEmission;

import lombok.*;

import java.time.LocalDate;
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
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 企业碳排放数据 DO
 *
 * @author 芋道源码
 */
@TableName("carbon_enterprise_emission")
@KeySequence("carbon_enterprise_emission_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EnterpriseEmissionDO extends BaseDO {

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
     * 报告日期
     */
    private LocalDate reportDate;
    /**
     * 报告开始日期
     */
    private LocalDate reportStartDate;
    /**
     * 报告结束日期
     */
    private LocalDate reportEndDate;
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
     * 原材料碳排放
     */
    private BigDecimal rawMaterialEmission;
    /**
     * 辅料碳排放
     */
    private BigDecimal auxiliaryMaterialEmission;
    /**
     * 过程碳排放（吨CO2当量）
     */
    private BigDecimal processEmission;
    /**
     * 计算方法
     */
    private String calculationMethod;
    /**
     * 工业总产值（万元）
     */
    private BigDecimal totalOutputValue;
    /**
     * 工业增加值（万元）
     */
    private BigDecimal addedValue;
    /**
     * 职工总数
     */
    private Integer totalEmployees;
    /**
     * 建筑面积
     */
    private BigDecimal totalFloorArea;
    /**
     * 配额分配量
     */
    private BigDecimal quotaAllocation;
    /**
     * 配额消耗量
     */
    private BigDecimal quotaConsumption;
    /**
     * 配额结余
     */
    private BigDecimal quotaBalance;
    /**
     * 数据来源
     */
    private String dataSource;
    /**
     * 数据质量等级: 1-高 2-中 3-低
     *
     */
    private Integer dataQuality;
    /**
     * 数据状态
     *
     */
    private Integer dataStatus;
    /**
     * 存证记录ID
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
