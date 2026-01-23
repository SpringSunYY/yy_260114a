package cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.Map;

@Data
@ToString(callSuper = true)
@Schema(description = "管理后台 - 存证响应 VO")
public class DepositRespVO {

    @Schema(description = "主键ID", example = "1024")
    private Long id;

    @Schema(description = "业务类型", example = "contract")
    private String bizType;

    @Schema(description = "业务ID", example = "CT20231201001")
    private String bizId;

    @Schema(description = "业务流水号", example = "SN202312010001")
    private String bizNo;

    @Schema(description = "蚂蚁链订单ID", example = "order_1701412800000")
    private String orderId;

    @Schema(description = "交易哈希", example = "f7be34fb725c591564a237d4430c1df68676c49b1a35f57a31c6aaeb9cdf269c")
    private String txHash;

    @Schema(description = "链ID", example = "a00e36c5")
    private String chainId;

    @Schema(description = "账户名", example = "能碳数据可信存证")
    private String account;

    @Schema(description = "内容哈希值", example = "a1b2c3d4e5f67890...")
    private String contentHash;

    @Schema(description = "文件存储路径", example = "oss://contract/2023/12/01/contract.pdf")
    private String filePath;

    @Schema(description = "文件哈希值", example = "b2c3d4e5f67890a1...")
    private String fileHash;

    @Schema(description = "存证状态", example = "2")
    private Integer depositStatus;

    @Schema(description = "存证状态名称", example = "存证成功")
    private String depositStatusName;

    @Schema(description = "验证状态", example = "1")
    private Integer verifyStatus;

    @Schema(description = "验证状态名称", example = "验证通过")
    private String verifyStatusName;

    @Schema(description = "区块高度", example = "123456")
    private BigInteger blockNumber;

    @Schema(description = "区块时间", example = "2023-12-01 10:05:30")
    private LocalDateTime blockTime;

    @Schema(description = "gas消耗", example = "21000")
    private BigInteger gasUsed;

    @Schema(description = "交易结果码", example = "0")
    private Integer resultCode;

    @Schema(description = "交易结果描述", example = "成功")
    private String resultCodeDesc;

    @Schema(description = "交易是否完成", example = "true")
    private Boolean txFinish;

    @Schema(description = "交易是否成功", example = "true")
    private Boolean txSuccess;

    @Schema(description = "交易错误信息")
    private String txErrorMsg;

    @Schema(description = "存证时间", example = "2023-12-01 10:00:00")
    private LocalDateTime depositTime;

    @Schema(description = "上链时间", example = "2023-12-01 10:05:30")
    private LocalDateTime chainTime;

    @Schema(description = "验证时间", example = "2023-12-01 10:06:00")
    private LocalDateTime verifyTime;

    @Schema(description = "标签", example = "合同,签约,2023")
    private String tags;

    @Schema(description = "扩展元数据")
    private Map<String, Object> metadata;

    @Schema(description = "备注", example = "重要合同存证")
    private String remark;

    @Schema(description = "创建人", example = "admin")
    private String createBy;

    @Schema(description = "创建时间", example = "2023-12-01 10:00:00")
    private LocalDateTime createTime;

    @Schema(description = "更新时间", example = "2023-12-01 10:06:00")
    private LocalDateTime updateTime;

    @Schema(description = "存证耗时（毫秒）", example = "5300")
    private Long costTime;

    @Schema(description = "是否可以验证", example = "true")
    private Boolean canVerify;

    @Schema(description = "是否可以重新存证", example = "false")
    private Boolean canRedeposit;
}
