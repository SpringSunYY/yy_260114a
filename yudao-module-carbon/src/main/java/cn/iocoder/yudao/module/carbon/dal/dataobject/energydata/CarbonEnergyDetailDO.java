package cn.iocoder.yudao.module.carbon.dal.dataobject.energydata;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 能源数据详情 DO
 *
 * @author 陈虎
 */
@TableName("carbon_energy_detail")
@KeySequence("carbon_energy_detail_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonEnergyDetailDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 能源数据主表ID
     */
    private Long energyDataId;
    /**
     * 能源类型编码
     */
    private String energyTypeCode;
    /**
     * 能源类型名称
     */
    private String energyTypeName;
    /**
     * 计量单位
     */
    private String energyUnit;
    /**
     * 用量
     */
    private BigDecimal usageAmount;
    /**
     * 能源成本（元）
     */
    private BigDecimal energyCost;
    /**
     * 折标系数
     */
    private BigDecimal standardCoefficient;
    /**
     * 折标量（标准煤，吨）
     */
    private BigDecimal standardAmount;
    /**
     * 备注
     */
    private String remark;

}