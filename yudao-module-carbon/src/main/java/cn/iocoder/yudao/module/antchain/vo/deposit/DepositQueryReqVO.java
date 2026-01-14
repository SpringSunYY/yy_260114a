package cn.iocoder.yudao.module.antchain.vo.deposit;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 存证查询请求 VO
 */
@Data
public class DepositQueryReqVO {

    @Schema(description = "链ID", example = "a00e36c5", required = true)
    private String bizid;

    @Schema(description = "存证ID", example = "deposit_123456")
    private String depositId;

    @Schema(description = "业务ID", example = "biz_123456")
    private String businessId;

    @Schema(description = "数据哈希")
    private String dataHash;

    @Schema(description = "起始时间戳")
    private Long startTime;

    @Schema(description = "结束时间戳")
    private Long endTime;
}