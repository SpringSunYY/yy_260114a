package cn.iocoder.yudao.module.carbon.dal.dataobject.material;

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
 * 物料基础信息 DO
 *
 * @author 陈虎
 */
@TableName("carbon_material")
@KeySequence("carbon_material_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonMaterialDO extends BaseDO {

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
     * 统一社会信用代码
     */
    private String enterpriseCode;
    /**
     * 物料编码
     */
    private String materialCode;
    /**
     * 物料名称
     */
    private String materialName;
    /**
     * 物料类型: RAW-原材料 AUX-辅料
     */
    private String materialType;
    /**
     * 排放类型编码
     */
    private String emissionTypeCode;
    /**
     * 物料规格
     */
    private String specifications;
    /**
     * 计量单位
     */
    private String unit;
    /**
     * 默认排放因子
     */
    private BigDecimal defaultEmissionFactor;
    /**
     * 供应商
     */
    private String supplier;
    /**
     * 采购价格（元/单位）
     */
    private BigDecimal purchasePrice;
    /**
     * 存储位置
     */
    private String storageLocation;
    /**
     * 安全库存
     */
    private BigDecimal safetyStock;
    /**
     * 状态: 1-正常 0-停用
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;


}
