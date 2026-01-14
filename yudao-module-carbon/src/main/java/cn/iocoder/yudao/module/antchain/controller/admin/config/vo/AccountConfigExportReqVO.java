package cn.iocoder.yudao.module.antchain.controller.admin.config.vo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;
import java.util.List;

import java.time.LocalDateTime;

@Data
@ToString(callSuper = true)
@Schema(description = "管理后台 - 账户配置导出 VO")
public class AccountConfigExportReqVO {

    @Schema(description = "账户名称", example = "能碳数据可信存证")
    private String accountName;

    @Schema(description = "链ID", example = "a00e36c5")
    private String chainId;

    @Schema(description = "配置类型", example = "KMS")
    private String configType;

    @Schema(description = "状态", example = "1")
    private Integer status;

    @Schema(description = "创建时间范围")
    private LocalDateTime[] createTime;

    @Schema(description = "导出的字段列表")
    private List<String> exportFields;
}