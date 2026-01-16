package cn.iocoder.yudao.module.carbon.dal.dataobject.emissionDetail;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 碳排放明细 DO
 *
 * @author 芋道源码
 */
@TableName("carbon_emission_detail")
@KeySequence("carbon_emission_detail_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmissionDetailDO extends BaseDO {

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
     * 来源类型
     *
     */
    private String sourceType;
    /**
     * 来源ID
     */
    private Long sourceId;
    /**
     * 来源编码
     */
    private Long sourceCode;
    /**
     * 排放类型编码
     */
    private String emissionType;
    /**
     * 报告日期
     */
    private LocalDateTime reportDate;
    /**
     * 周开始日期（冗余来源表）
     */
    private LocalDateTime reportStartDate;
    /**
     * 周结束日期（冗余来源表）
     */
    private LocalDateTime reportEndDate;
    /**
     * 活动数据
     */
    private BigDecimal activityData;
    /**
     * 活动数据单位
     */
    private String activityUnit;
    /**
     * 排放因子
     */
    private BigDecimal emissionFactor;
    /**
     * 排放量
     */
    private BigDecimal emissionAmount;
    /**
     * 计算方法
     */
    private String calculationMethod;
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
     * 核查状态
     *
     */
    private Integer verificationStatus;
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
