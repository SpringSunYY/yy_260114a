package cn.iocoder.yudao.module.antchain.vo.account;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 账户密钥信息 VO
 */
@Data
public class AccountKeyVO  {

    @Schema(description = "账户ID", example = "acc_1234567890", required = true)
    private String accountId;

    @Schema(description = "账户地址", example = "0x742d35Cc6634C0532925a3b8D6B8bF6aD6c6F6a1")
    private String accountAddress;

    @Schema(description = "公钥", example = "04b5e7e...")
    private String publicKey;

    @Schema(description = "私钥（仅在特定操作下返回）", example = "c8758a6...")
    private String privateKey;

    @Schema(description = "密钥对类型", example = "SM2")
    private String keyType;

    @Schema(description = "密钥算法", example = "secp256k1")
    private String algorithm;

    @Schema(description = "密钥版本", example = "v1")
    private String keyVersion;

    @Schema(description = "是否启用", example = "true")
    private Boolean enabled;
}