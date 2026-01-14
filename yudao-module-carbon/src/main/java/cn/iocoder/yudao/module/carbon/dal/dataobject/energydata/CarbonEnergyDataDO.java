package cn.iocoder.yudao.module.carbon.dal.dataobject.energydata;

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
 * 能源数据 DO
 *
 * @author 陈虎
 */
@TableName("carbon_energy_data")
@KeySequence("carbon_energy_data_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonEnergyDataDO extends BaseDO {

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
     * 数据范围：enterprise-企业，workshop-车间，equipment-设备，product-产品
     *
     * 枚举 {@link TODO carbon_workshop_type 对应的类}
     */
    private String dataScope;
    /**
     * 数据业务ID
     */
    private Long dataBusinessId;
    /**
     * 报告日期
     */
    private LocalDateTime reportDate;
    /**
     * 能源数据JSON，格式：{"能源编码": {"usage": 用量, "cost": 成本}}
     */
    private String energyDataJson;
    /**
     * 总能耗（标准煤，吨）
     */
    private BigDecimal totalEnergy;
    /**
     * 总能源成本（元）
     */
    private BigDecimal totalCost;
    /**
     * 总用量（原始单位）
     */
    private BigDecimal totalUsage;
    /**
     * 数据来源
     */
    private String dataSource;
    /**
     * 数据质量等级: 1-高 2-中 3-低
     *
     * 枚举 {@link TODO carbon_material_type 对应的类}
     */
    private Integer dataQuality;
    /**
     * 数据状态: 0-草稿 1-提交 2-审核通过 3-审核驳回
     *
     * 枚举 {@link TODO carbon_equipment_status 对应的类}
     */
    private Integer dataStatus;
    /**
     * 存证记录ID
     */
    private Long depositRecordId;
    /**
     * 存证状态: 0-未存证 1-存证中 2-存证成功 3-存证失败
     *
     * 枚举 {@link TODO carbon_material_type 对应的类}
     */
    private Integer depositStatus;
    /**
     * 备注
     */
    private String remark;
    /**
     * 扩展数据
     */
    private String extData;


}
