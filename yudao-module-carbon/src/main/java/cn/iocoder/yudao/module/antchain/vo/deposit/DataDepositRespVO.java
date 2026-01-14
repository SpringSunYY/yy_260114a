package cn.iocoder.yudao.module.antchain.vo.deposit;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 数据存证响应 VO
 */
@Data
public class DataDepositRespVO {

    @Schema(description = "交易哈希", example = "0x1234567890abcdef")
    private String txHash;

    @Schema(description = "存证ID", example = "deposit_123456")
    private String depositId;

    @Schema(description = "存证时间戳", example = "1672531200000")
    private Long timestamp;

    @Schema(description = "区块高度", example = "10086")
    private Long blockNumber;
}