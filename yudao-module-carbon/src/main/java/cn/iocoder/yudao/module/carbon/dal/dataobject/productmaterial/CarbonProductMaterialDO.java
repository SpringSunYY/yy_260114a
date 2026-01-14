package cn.iocoder.yudao.module.carbon.dal.dataobject.productmaterial;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 产品-物料关联 DO
 *
 * @author 陈虎
 */
@TableName("carbon_product_material")
@KeySequence("carbon_product_material_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonProductMaterialDO extends BaseDO {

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
     * 产品ID
     */
    private Long productId;
    /**
     * 物料ID
     */
    private Long materialId;
    /**
     * 物料类型: RAW-原材料 AUX-辅料
     */
    private String materialType;
    /**
     * 单件产品物料用量
     */
    private BigDecimal materialUsage;
    /**
     * 废料率
     */
    private BigDecimal wasteRate;
    /**
     * 是否主要物料
     */
    private Boolean isMainMaterial;
    /**
     * 使用工序阶段
     */
    private String processStage;
    /**
     * 备注
     */
    private String remark;


}