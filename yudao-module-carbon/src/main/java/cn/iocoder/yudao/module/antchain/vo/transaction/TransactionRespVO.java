package cn.iocoder.yudao.module.antchain.vo.transaction;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 交易响应 VO
 */
@Data
public class TransactionRespVO {

    @Schema(description = "交易哈希", example = "0x1234567890abcdef")
    private String txHash;

    @Schema(description = "交易回执")
    private TransactionReceiptVO receipt;

    @Schema(description = "交易输出")
    private List<String> output;
}

