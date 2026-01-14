package cn.iocoder.yudao.module.antchain.vo.deposit;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 数据存证请求 VO
 */
@Data
public class DataDepositReqVO {

    @Schema(description = "链ID", example = "a00e36c5", required = true)
    private String bizid;

    @Schema(description = "账户名", example = "能碳数据可信存证", required = true)
    private String account;

    @Schema(description = "业务ID", example = "biz_123456", required = true)
    private String businessId;

    @Schema(description = "存证数据", required = true)
    private String data;

    @Schema(description = "数据哈希")
    private String dataHash;

    @Schema(description = "扩展信息")
    private String extInfo;

    @Schema(description = "存证类型", example = "CARBON_DATA")
    private String depositType;
}