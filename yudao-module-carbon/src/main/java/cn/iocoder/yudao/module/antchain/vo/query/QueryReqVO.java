package cn.iocoder.yudao.module.antchain.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 查询请求 VO
 */
@Data
public class QueryReqVO {

    @Schema(description = "链ID", example = "a00e36c5", required = true)
    private String bizid;

    @Schema(description = "账户名", example = "能碳数据可信存证", required = true)
    private String account;

    @Schema(description = "合约名称", example = "MyContract", required = true)
    private String contractName;

    @Schema(description = "方法名", example = "getData", required = true)
    private String methodSignature;

    @Schema(description = "方法参数")
    private List<Object> inputParameters;
}