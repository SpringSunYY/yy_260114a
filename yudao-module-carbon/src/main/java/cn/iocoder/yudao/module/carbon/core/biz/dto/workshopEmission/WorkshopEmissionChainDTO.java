package cn.iocoder.yudao.module.carbon.core.biz.dto.workshopEmission;

import cn.iocoder.yudao.framework.common.util.json.databind.NullToEmptyStringSerializer;
import cn.iocoder.yudao.module.carbon.api.emissionDetail.vo.EmissionDetailApiReqVO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.emissionDetail.EmissionDetailChainDTO;
import com.baomidou.mybatisplus.annotation.TableId;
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
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WorkshopEmissionChainDTO {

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
     * 车间编码
     */
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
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
    @JsonSerialize(using = NullToEmptyStringSerializer.class)
    private String dataSource;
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
