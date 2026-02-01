package cn.iocoder.yudao.module.carbon.core.biz.dto.emissionDetail;

import lombok.*;

import java.math.BigDecimal;

/**
 * 碳排放明细 DO
 *
 * @author 芋道源码
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmissionDetailChainDTO {

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 企业统一社会信用代码
     */
    private String enterpriseCode;
    /**
     * 排放类型编码
     */
    private String emissionType;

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
     * 备注
     */
    private String remark;
    /**
     * 扩展数据
     */
    private String extData;


}
