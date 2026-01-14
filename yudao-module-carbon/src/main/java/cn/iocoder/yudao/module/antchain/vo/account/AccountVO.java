package cn.iocoder.yudao.module.antchain.vo.account;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;
import java.util.Map;

/**
 * 账户基础信息 VO
 */
@Data
public class AccountVO {

    @Schema(description = "账户ID", example = "acc_1234567890", required = true)
    private String accountId;

    @Schema(description = "账户名称", example = "能碳数据可信存证", required = true)
    private String accountName;

    @Schema(description = "账户地址", example = "0x742d35Cc6634C0532925a3b8D6B8bF6aD6c6F6a1")
    private String accountAddress;

    @Schema(description = "账户状态", example = "NORMAL", allowableValues = {"NORMAL", "FROZEN", "CLOSED"})
    private String status;

    @Schema(description = "账户类型", example = "CONTRACT", allowableValues = {"CONTRACT", "EXTERNAL"})
    private String accountType;

    @Schema(description = "公钥", example = "04b5e7e...")
    private String publicKey;

    @Schema(description = "创建时间", example = "2024-01-01 12:00:00")
    private Date createTime;

    @Schema(description = "更新时间", example = "2024-01-01 12:00:00")
    private Date updateTime;

    @Schema(description = "租户ID", example = "a00e36c5")
    private String tenantId;

    @Schema(description = "扩展信息")
    private Map<String, Object> extInfo;
}