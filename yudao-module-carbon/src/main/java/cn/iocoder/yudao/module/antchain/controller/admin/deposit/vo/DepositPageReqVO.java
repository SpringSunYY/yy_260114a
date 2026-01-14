package cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import javax.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Schema(description = "管理后台 - 存证分页查询 VO")
public class DepositPageReqVO extends PageParam {

    @Schema(description = "业务类型", example = "contract")
    @Size(max = 50, message = "业务类型长度不能超过50个字符")
    private String bizType;

    @Schema(description = "业务ID", example = "CT20231201001")
    @Size(max = 100, message = "业务ID长度不能超过100个字符")
    private String bizId;

    @Schema(description = "订单ID", example = "order_1701412800000")
    @Size(max = 64, message = "订单ID长度不能超过64个字符")
    private String orderId;

    @Schema(description = "交易哈希", example = "f7be34fb725c591564a237d4430c1df68676c49b1a35f57a31c6aaeb9cdf269c")
    @Size(max = 128, message = "交易哈希长度不能超过128个字符")
    private String txHash;

    @Schema(description = "账户名", example = "能碳数据可信存证")
    @Size(max = 100, message = "账户名长度不能超过100个字符")
    private String account;

    @Schema(description = "存证状态", example = "2")
    private List<Integer> depositStatus;

    @Schema(description = "验证状态", example = "1")
    private List<Integer> verifyStatus;

    @Schema(description = "标签（模糊查询）", example = "合同")
    @Size(max = 100, message = "标签长度不能超过100个字符")
    private String tag;

    @Schema(description = "创建时间范围")
    private LocalDateTime[] createTime;

    @Schema(description = "存证时间范围")
    private LocalDateTime[] depositTime;

    @Schema(description = "上链时间范围")
    private LocalDateTime[] chainTime;

    @Schema(description = "是否成功", example = "true")
    private Boolean txSuccess;

    @Schema(description = "排序方向", example = "desc")
    private String orderDirection = "desc";

    @Schema(description = "是否包含内容", example = "false")
    private Boolean includeContent = false;
}


