package cn.iocoder.yudao.module.antchain.vo.account;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * 账户查询响应 VO
 */
@Data
public class AccountQueryRespVO {

    @Schema(description = "账户列表")
    private List<AccountVO> accounts;

    @Schema(description = "总数量", example = "100")
    private Long totalCount;

    @Schema(description = "页码", example = "1")
    private Integer pageNum;

    @Schema(description = "页大小", example = "20")
    private Integer pageSize;

    @Schema(description = "总页数", example = "5")
    private Integer totalPages;
}