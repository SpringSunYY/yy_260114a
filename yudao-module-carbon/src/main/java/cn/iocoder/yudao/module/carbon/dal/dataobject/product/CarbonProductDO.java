package cn.iocoder.yudao.module.carbon.dal.dataobject.product;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 产品信息 DO
 *
 * @author 陈虎
 */
@TableName("carbon_product")
@KeySequence("carbon_product_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonProductDO extends BaseDO {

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
     * 产品编码
     */
    private String productCode;
    /**
     * 产品名称
     */
    private String productName;
    /**
     * 产品类型
     */
    private String productType;
    /**
     * 材料类型
     */
    private String materialType;
    /**
     * 产品规格
     */
    private String specifications;
    /**
     * 计量单位
     */
    private String unit;
    /**
     * 生产工艺流程
     */
    private String productionProcess;
    /**
     * 状态: 1-正常 0-停用
     */
    private Integer status;


}
