package cn.iocoder.yudao.module.carbon.dal.dataobject.productEmission;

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
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 产品碳排放数据 DO
 *
 * @author 芋道源码
 */
@TableName("carbon_product_emission")
@KeySequence("carbon_product_emission_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductEmissionDO extends BaseDO {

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
     * 产品ID
     */
    private Long productId;
    /**
     * 产品编码
     */
    private String productCode;
    /**
     * 产品名称
     */
    private String productName;
    /**
     * 产品规格
     */
    private String productSpec;
    /**
     * 产品型号
     */
    private String productModel;
    /**
     * 产品类别
     */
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
    private String productionWorkshop;
    /**
     * 生产线
     */
    private String productionLine;
    /**
     * 计算方法
     */
    private String calculationMethod;
    /**
     * 计算标准
     */
    private String calculationStandard;
    /**
     * 数据取舍规则
     */
    private String dataCutoff;
    /**
     * 分配方法
     */
    private String allocationMethod;
    /**
     * 系统边界描述
     */
    private String systemBoundary;
    /**
     * 备注
     */
    private String remark;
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
