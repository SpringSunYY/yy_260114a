package cn.iocoder.yudao.module.carbon.core.biz.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 详细传递
 *
 * @Project: carbon
 * @Author: YY
 * @CreateTime: 2026-01-23  15:15
 * @Version: 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarbonEmissionDetailBaseDTO {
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
     * 数据状态
     */
    private Integer dataStatus;
    /**
     * 存证状态
     */
    private Integer depositStatus;
    /**
     * 存证记录ID
     */
    private Long depositRecordId;
}
