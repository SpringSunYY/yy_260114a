package cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Data
@ToString(callSuper = true)
@Schema(description = "管理后台 - 存证导出 VO")
public class DepositExportReqVO {

    @Schema(description = "业务类型", example = "contract")
    private String bizType;

    @Schema(description = "存证状态")
    private List<Integer> depositStatus;

    @Schema(description = "创建时间范围")
    private LocalDateTime[] createTime;

    @Schema(description = "导出的字段列表")
    private List<String> exportFields;
}