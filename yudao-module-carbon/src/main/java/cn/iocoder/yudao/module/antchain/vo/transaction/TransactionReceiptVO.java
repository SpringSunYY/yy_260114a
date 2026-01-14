package cn.iocoder.yudao.module.antchain.vo.transaction;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 交易回执 VO
 */
@Data
public class TransactionReceiptVO {

    @Schema(description = "区块哈希", example = "0xabcdef1234567890")
    private String blockHash;

    @Schema(description = "区块号", example = "10086")
    private Long blockNumber;

    @Schema(description = "Gas使用量", example = "21000")
    private Long gasUsed;

    @Schema(description = "交易状态", example = "0x1")
    private String status;

    @Schema(description = "交易索引", example = "0")
    private Integer transactionIndex;
}
