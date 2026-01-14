package cn.iocoder.yudao.module.antchain.vo.account;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 账户查询请求 VO
 */
@Data
public class AccountQueryReqVO {

    @Schema(description = "链ID", example = "a00e36c5", required = true)
    private String bizid;

    @Schema(description = "账户ID")
    private String accountId;

    @Schema(description = "账户名称")
    private String accountName;

    @Schema(description = "账户地址")
    private String accountAddress;

    @Schema(description = "账户状态", example = "NORMAL")
    private String status;

    @Schema(description = "账户类型", example = "CONTRACT")
    private String accountType;

    @Schema(description = "页码", example = "1")
    private Integer pageNum = 1;

    @Schema(description = "页大小", example = "20")
    private Integer pageSize = 20;
}