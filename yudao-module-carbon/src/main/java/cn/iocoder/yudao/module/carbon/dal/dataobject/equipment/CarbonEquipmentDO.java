package cn.iocoder.yudao.module.carbon.dal.dataobject.equipment;

import lombok.*;

import java.time.LocalDate;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 设备信息 DO
 *
 * @author 陈虎
 */
@TableName("carbon_equipment")
@KeySequence("carbon_equipment_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonEquipmentDO extends BaseDO {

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
     * 所属车间ID
     */
    private Long workshopId;
    /**
     * 车间编码
     */
    private String workshopCode;
    /**
     * 设备编码
     */
    private String equipmentCode;
    /**
     * 设备名称
     */
    private String equipmentName;
    /**
     * 设备类型
     */
    private Integer equipmentType;
    /**
     * 是否关键设备
     */
    private Boolean isKeyEquipment;
    /**
     * 状态: 1-正常 2-故障 3-维护 0-停用
     */
    private Integer status;
    /**
     * 设备规格
     */
    private String specifications;
    /**
     * 生产厂家
     */
    private String manufacturer;
    /**
     * 设备型号
     */
    private String model;
    /**
     * 额定功率（kW）
     */
    private BigDecimal power;
    /**
     * 安装日期
     */
    private LocalDate installDate;
    /**
     * 投产日期
     */
    private LocalDate commissionDate;

    /**
     * 年运行小时数（h）
     */
    private BigDecimal annualRunningHours;
    /**
     * 碳排放因子（tCO₂e/kWh）
     */
    private BigDecimal carbonEmissionFactor;
    /**
     * 数据来源
     */
    private String dataSource;
    /**
     * 上链哈希值
     */
    private String blockHash;
    /**
     * 上链状态：0-未上链 1-已上链 2-上链失败
     */
    private Integer chainStatus;
    /**
     * 链上交易ID
     */
    private String chainTransactionId;
    /**
     * 上链时间
     */
    private LocalDateTime chainTime;


}
