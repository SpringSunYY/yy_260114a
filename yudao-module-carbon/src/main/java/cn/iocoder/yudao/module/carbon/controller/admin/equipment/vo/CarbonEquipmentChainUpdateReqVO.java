package cn.iocoder.yudao.module.carbon.controller.admin.equipment.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.*;
import java.time.LocalDateTime;

@Schema(description = "设备链上信息更新 Request VO")
@Data
public class CarbonEquipmentChainUpdateReqVO {

    @Schema(description = "设备 id", requiredMode = Schema.RequiredMode.REQUIRED, example = "123")
    @NotNull(message = "设备 id 不能为空")
    private Long id;

    @Schema(description = "数据来源")
    private String dataSource;

    @Schema(description = "上链哈希值")
    private String blockHash;

    @Schema(description = "上链状态：0-未上链 1-已上链 2-上链失败")
    private Integer chainStatus;

    @Schema(description = "链上交易ID")
    private String chainTransactionId;

    @Schema(description = "上链时间")
    private LocalDateTime chainTime;

}

