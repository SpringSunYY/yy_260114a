package cn.iocoder.yudao.module.carbon.core.biz.dto.productEmission;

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
 * 产品碳排放链式 DTO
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
public class ProductEmissionChainDTO {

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
     * 产品ID
     */
    private Long productId;
    /**
     * 产品编码
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String productCode;
    /**
     * 产品名称
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String productName;
    /**
     * 产品规格
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String productSpec;
    /**
     * 产品型号
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String productModel;
    /**
     * 产品类别
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String productCategory;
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
     * 生产批次
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String productionBatch;
    /**
     * 生产日期
     */
    private LocalDateTime productionDate;
    /**
     * 原材料阶段排放
     */
    private BigDecimal rawMaterialEmission;
    /**
     * 生产阶段排放
     */
    private BigDecimal productionEmission;
    /**
     * 运输阶段排放
     */
    private BigDecimal transportEmission;
    /**
     * 使用阶段排放
     */
    private BigDecimal usePhaseEmission;
    /**
     * 废弃处置排放
     */
    private BigDecimal endOfLifeEmission;
    /**
     * 材料碳排放
     */
    private BigDecimal materialEmission;
    /**
     * 能源碳排放
     */
    private BigDecimal energyEmission;
    /**
     * 过程碳排放
     */
    private BigDecimal processEmission;
    /**
     * 运输碳排放
     */
    private BigDecimal transportationEmission;
    /**
     * 包装碳排放
     */
    private BigDecimal packagingEmission;
    /**
     * 废弃物处理排放
     */
    private BigDecimal wasteEmission;
    /**
     * 产品重量（kg）
     */
    private BigDecimal productWeight;
    /**
     * 重量单位
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String weightUnit;
    /**
     * 产品体积（m³）
     */
    private BigDecimal productVolume;
    /**
     * 使用寿命（年）
     */
    private Integer serviceLife;
    /**
     * 功能单位
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String functionalUnit;
    /**
     * 功能单位数量
     */
    private BigDecimal functionalQuantity;
    /**
     * 生产数量
     */
    private BigDecimal productionQuantity;
    /**
     * 合格品数量
     */
    private BigDecimal qualifiedQuantity;
    /**
     * 生产时长（小时）
     */
    private BigDecimal productionDuration;
    /**
     * 生产车间
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String productionWorkshop;
    /**
     * 生产线
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String productionLine;
    /**
     * 计算方法
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String calculationMethod;
    /**
     * 计算标准
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String calculationStandard;
    /**
     * 数据取舍规则
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String dataCutoff;
    /**
     * 分配方法
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String allocationMethod;
    /**
     * 系统边界描述
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String systemBoundary;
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