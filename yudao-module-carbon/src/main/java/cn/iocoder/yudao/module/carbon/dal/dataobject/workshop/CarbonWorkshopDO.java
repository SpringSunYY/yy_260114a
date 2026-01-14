package cn.iocoder.yudao.module.carbon.dal.dataobject.workshop;

import lombok.*;

import java.time.LocalDate;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 车间信息 DO
 *
 * @author 陈虎
 */
@TableName("carbon_workshop")
@KeySequence("carbon_workshop_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonWorkshopDO extends BaseDO {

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
     * 车间编码
     */
    private String workshopCode;
    /**
     * 车间名称
     */
    private String workshopName;
    /**
     * 车间类型
     */
    private String workshopType;
    /**
     * 车间面积（平方米）
     */
    private BigDecimal area;
    /**
     * 车间负责人
     */
    private String manager;
    /**
     * 联系电话
     */
    private String phone;
    /**
     * 车间位置
     */
    private String location;
    /**
     * 生产线数量
     */
    private Integer productionLineCount;
    /**
     * 员工数量
     */
    private Integer employeeCount;
    /**
     * 状态: 1-正常 2-停产 3-检修 0-停用
     */
    private Integer status;
    /**
     * 投产日期
     */
    private LocalDate commissionDate;
    /**
     * 车间描述
     */
    private String description;


}
