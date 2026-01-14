package cn.iocoder.yudao.module.antchain.vo.transaction;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 交易请求 VO
 */
@Data
public class TransactionReqVO {

    @Schema(description = "链ID", example = "a00e36c5", required = true)
    private String bizid;

    @Schema(description = "账户名", example = "能碳数据可信存证", required = true)
    private String account;

    @Schema(description = "合约名称", example = "MyContract", required = true)
    private String contractName;

    @Schema(description = "方法名", example = "saveData", required = true)
    private String methodSignature;

    @Schema(description = "方法参数")
    private List<Object> inputParameters;

    @Schema(description = "Gas限制", example = "1000000")
    private Long gasLimit;

    @Schema(description = "交易超时时间", example = "30")
    private Integer timeout;
}
