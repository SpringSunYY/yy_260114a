package cn.iocoder.yudao.module.antchain.vo.deposit;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 存证记录 VO
 */
@Data
public class DepositRecordVO {

    @Schema(description = "存证ID", example = "deposit_123456")
    private String depositId;

    @Schema(description = "业务ID", example = "biz_123456")
    private String businessId;

    @Schema(description = "数据哈希", example = "0xabc123...")
    private String dataHash;

    @Schema(description = "存证数据")
    private String data;

    @Schema(description = "交易哈希", example = "0x1234567890abcdef")
    private String txHash;

    @Schema(description = "区块高度", example = "10086")
    private Long blockNumber;

    @Schema(description = "存证时间戳", example = "1672531200000")
    private Long timestamp;

    @Schema(description = "扩展信息")
    private String extInfo;
}
