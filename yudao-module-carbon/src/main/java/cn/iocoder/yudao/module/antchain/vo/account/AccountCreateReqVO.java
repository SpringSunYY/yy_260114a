package cn.iocoder.yudao.module.antchain.vo.account;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Map;

/**
 * 账户创建请求 VO
 */
@Data
public class AccountCreateReqVO {

    @Schema(description = "链ID", example = "a00e36c5", required = true)
    @NotBlank(message = "链ID不能为空")
    private String bizid;

    @Schema(description = "账户名称", example = "能碳数据可信存证", required = true)
    @NotBlank(message = "账户名称不能为空")
    private String accountName;

    @Schema(description = "账户类型", example = "CONTRACT", allowableValues = {"CONTRACT", "EXTERNAL"}, required = true)
    @NotBlank(message = "账户类型不能为空")
    private String accountType;

    @Schema(description = "公钥", example = "04b5e7e...")
    private String publicKey;

    @Schema(description = "私钥（仅创建时传入，不存储）", example = "c8758a6...")
    private String privateKey;

    @Schema(description = "密钥对类型", example = "SM2", allowableValues = {"SM2", "RSA", "ECDSA"})
    private String keyType;

    @Schema(description = "密码（用于加密私钥）")
    private String password;

    @Schema(description = "扩展信息")
    private Map<String, Object> extInfo;

    @Schema(description = "是否返回私钥", example = "false")
    private Boolean returnPrivateKey = false;
}