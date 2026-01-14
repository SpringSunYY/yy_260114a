package cn.iocoder.yudao.module.antchain.vo.account;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Map;

/**
 * 账户创建响应 VO
 */
@Data
public class AccountCreateRespVO {

    @Schema(description = "账户ID", example = "acc_1234567890", required = true)
    private String accountId;

    @Schema(description = "账户名称", example = "能碳数据可信存证", required = true)
    private String accountName;

    @Schema(description = "账户地址", example = "0x742d35Cc6634C0532925a3b8D6B8bF6aD6c6F6a1")
    private String accountAddress;

    @Schema(description = "公钥", example = "04b5e7e...")
    private String publicKey;

    @Schema(description = "私钥（仅在创建时返回一次）", example = "c8758a6...")
    private String privateKey;

    @Schema(description = "助记词（如果适用）")
    private String mnemonic;

    @Schema(description = "密钥对类型", example = "SM2")
    private String keyType;

    @Schema(description = "创建时间戳", example = "1672531200000")
    private Long createTimestamp;
}