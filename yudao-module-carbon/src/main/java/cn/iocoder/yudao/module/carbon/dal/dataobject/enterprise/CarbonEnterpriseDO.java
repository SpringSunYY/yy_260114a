package cn.iocoder.yudao.module.carbon.dal.dataobject.enterprise;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 碳排企业信息 DO
 *
 * @author 陈虎
 */
@TableName("carbon_enterprise")
@KeySequence("carbon_enterprise_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarbonEnterpriseDO extends BaseDO {

    /**
     * 企业ID
     */
    @TableId
    private Long id;
    /**
     * 统一社会信用代码
     */
    private String code;
    /**
     * 企业名称
     */
    private String name;
    /**
     * 行业代码
     */
    private String industryCode;
    /**
     * 所在地区（省市县三级）
     */
    private Long area;
    /**
     * 详细地址
     */
    private String address;
    /**
     * 联系人
     */
    private String contactPerson;
    /**
     * 联系电话
     */
    private String contactPhone;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 状态: 1-正常 0-停用
     */
    private Integer status;


}