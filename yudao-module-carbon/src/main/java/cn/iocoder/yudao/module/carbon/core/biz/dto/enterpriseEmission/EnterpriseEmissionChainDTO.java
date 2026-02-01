package cn.iocoder.yudao.module.carbon.core.biz.dto.enterpriseEmission;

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
 * 企业碳排放链式 DTO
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
public class EnterpriseEmissionChainDTO {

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
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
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
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String dataSource;
    /**
     * 数据质量等级: 1-高 2-中 3-低
     */
    private Integer dataQuality;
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