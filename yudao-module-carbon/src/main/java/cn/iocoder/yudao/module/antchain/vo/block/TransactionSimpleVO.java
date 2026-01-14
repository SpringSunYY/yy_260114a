package cn.iocoder.yudao.module.antchain.vo.block;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 简单交易信息 VO
 */
@Data
public class TransactionSimpleVO {

    @Schema(description = "交易哈希", example = "0x1234567890abcdef")
    private String txHash;

    @Schema(description = "发送方", example = "0xsender123...")
    private String from;

    @Schema(description = "接收方", example = "0xreceiver456...")
    private String to;

    @Schema(description = "交易值", example = "0")
    private String value;

    @Schema(description = "Gas使用量", example = "21000")
    private Long gasUsed;
}