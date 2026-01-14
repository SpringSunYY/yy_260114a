package cn.iocoder.yudao.module.carbon.dal.dataobject.energytype;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 能源类型字典 DO
 *
 * @author 陈虎
 */
@TableName("carbon_energy_type")
@KeySequence("carbon_energy_type_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonEnergyTypeDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 能源类型编码
     */
    private String energyCode;
    /**
     * 能源类型名称
     */
    private String energyName;
    /**
     * 计量单位
     *
     * 枚举 {@link TODO carbon_workshop_type 对应的类}
     */
    private String energyUnit;
    /**
     * 能源分类：electricity-电力，water-水，fuel-燃料，renewable-可再生能源
     */
    private String energyCategory;
    /**
     * 转换为标准煤系数
     */
    private BigDecimal coefficient;
    /**
     * 状态：0-停用 1-启用
     */
    private Integer status;
    /**
     * 排序
     */
    private Integer sort;
    /**
     * 备注
     */
    private String remark;


}