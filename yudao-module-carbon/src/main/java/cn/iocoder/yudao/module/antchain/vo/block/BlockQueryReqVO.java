package cn.iocoder.yudao.module.antchain.vo.block;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 区块查询请求 VO
 */
@Data
public class BlockQueryReqVO {

    @Schema(description = "链ID", example = "a00e36c5", required = true)
    private String bizid;

    @Schema(description = "区块号")
    private Long blockNumber;

    @Schema(description = "区块哈希")
    private String blockHash;

    @Schema(description = "起始区块号")
    private Long startBlockNumber;

    @Schema(description = "结束区块号")
    private Long endBlockNumber;

    @Schema(description = "页码", example = "1")
    private Integer pageNum;

    @Schema(description = "页大小", example = "20")
    private Integer pageSize;
}