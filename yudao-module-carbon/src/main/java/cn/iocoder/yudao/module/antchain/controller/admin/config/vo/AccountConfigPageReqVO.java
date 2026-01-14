package cn.iocoder.yudao.module.antchain.controller.admin.config.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Schema(description = "管理后台 - 账户配置分页查询 VO")
public class AccountConfigPageReqVO extends PageParam {

    @Schema(description = "账户名称", example = "能碳数据可信存证")
    @Size(max = 100, message = "账户名称长度不能超过100个字符")
    private String accountName;

    @Schema(description = "链ID", example = "a00e36c5")
    @Size(max = 50, message = "链ID长度不能超过50个字符")
    private String chainId;

    @Schema(description = "配置类型", example = "KMS")
    @Size(max = 50, message = "配置类型长度不能超过50个字符")
    private String configType;

    @Schema(description = "状态", example = "1")
    private Integer status;

    @Schema(description = "描述（模糊查询）", example = "测试账户")
    @Size(max = 100, message = "描述长度不能超过100个字符")
    private String description;

    @Schema(description = "创建时间范围")
    private LocalDateTime[] createTime;

    @Schema(description = "排序字段", example = "create_time")
    private String orderBy = "create_time";

    @Schema(description = "排序方向", example = "desc")
    private String orderDirection = "desc";
}
