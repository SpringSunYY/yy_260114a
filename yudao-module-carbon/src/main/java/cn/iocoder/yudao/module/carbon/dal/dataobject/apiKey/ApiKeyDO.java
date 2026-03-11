package cn.iocoder.yudao.module.carbon.dal.dataobject.apiKey;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * APIKEY信息 DO
 *
 * @author 芋道源码
 */
@TableName("carbon_api_key")
@KeySequence("carbon_api_key_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiKeyDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;
    /**
     * 企业名称
     */
    private String name;
    /**
     * AK
     */
    private String accessKeyId;
    /**
     * 状态
     *
     */
    private String status;
    /**
     * SK
     */
    private String secretAccessKey;

    /**
     * 备注
     */
    private String remark;


}
