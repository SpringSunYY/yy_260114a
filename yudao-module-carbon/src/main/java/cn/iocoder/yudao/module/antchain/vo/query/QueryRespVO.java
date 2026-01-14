package cn.iocoder.yudao.module.antchain.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 查询响应 VO
 */
@Data
public class QueryRespVO  {

    @Schema(description = "查询结果")
    private List<String> output;

    @Schema(description = "区块高度", example = "10086")
    private Long blockNumber;

    @Schema(description = "Gas使用量", example = "0")
    private Long gasUsed;
}
