package cn.iocoder.yudao.module.antchain.vo.block;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 区块信息 VO
 */
@Data
public class BlockInfoVO {

    @Schema(description = "区块号", example = "10086")
    private Long blockNumber;

    @Schema(description = "区块哈希", example = "0xabc123...")
    private String blockHash;

    @Schema(description = "父区块哈希", example = "0xdef456...")
    private String parentHash;

    @Schema(description = "区块时间戳", example = "1672531200000")
    private Long timestamp;

    @Schema(description = "交易数量", example = "10")
    private Integer transactionCount;

    @Schema(description = "交易列表")
    private List<TransactionSimpleVO> transactions;
}
