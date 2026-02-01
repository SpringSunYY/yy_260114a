package cn.iocoder.yudao.module.carbon.core.biz.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 碳排放明细 DTO
 *
 * @Project: carbon
 * @Author: YY
 * @CreateTime: 2026-01-23  15:15
 * @Version: 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarbonEmissionDetailDTO {
    /**
     * 主键ID
     */
    private Long id;
    /**
     * 来源类型
     */
    private String sourceType;
    /**
     * 来源ID
     */
    private Long sourceId;
    /**
     * 来源编码
     */
    private String sourceCode;
    /**
     * 企业ID
     */
    private Long enterpriseId;
    /**
     * 企业统一社会信用代码
     */
    private String enterpriseCode;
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
     */
    private Integer dataQuality;
    /**
     * 核查状态
     */
    private Integer verificationStatus;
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
    private String remark;
    /**
     * 扩展数据
     */
    private String extData;
}
