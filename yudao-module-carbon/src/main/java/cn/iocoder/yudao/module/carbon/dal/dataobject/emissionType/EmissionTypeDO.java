package cn.iocoder.yudao.module.carbon.dal.dataobject.emissionType;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 碳排放类型配置 DO
 *
 * @author 芋道源码
 */
@TableName("carbon_emission_type")
@KeySequence("carbon_emission_type_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmissionTypeDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 排放类型编码
     */
    private String typeCode;
    /**
     * 排放类型名称
     */
    private String typeName;
    /**
     * 父级类型编码
     */
    private String parentCode;
    /**
     * 适用层级
     * <p>
     */
    private Integer levelType;
    /**
     * 单位
     */
    private String unit;
    /**
     * 描述
     */
    private String description;
    /**
     * 计算公式
     */
    private String calculationFormula;


}
