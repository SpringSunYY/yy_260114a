package cn.iocoder.yudao.module.carbon.controller.admin.deposit.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 蚂蚁链存证记录分页 Request VO")
@Data
public class DepositRecordPageReqVO extends PageParam {

    @Schema(description = "业务类型：enterprise_energy企业能耗、workshop_energy车间能耗、equipment_energy设备能耗、" +
            "enterprise_emission企业碳排、workshop_emission车间碳排、equipment_emission设备碳排、product_emission产品碳排", example = "enterprise_energy企业能耗")
    private String bizType;

    @Schema(description = "业务编号", example = "24724")
    private String bizId;

    @Schema(description = "业务流水号")
    private String bizNo;

    @Schema(description = "蚂蚁链订单ID，唯一索引", example = "10212")
    private String orderId;

    @Schema(description = "交易哈希")
    private String txHash;

    @Schema(description = "链ID", example = "30243")
    private String chainId;

    @Schema(description = "账户名", example = "12859")
    private String account;

    @Schema(description = "KMS密钥ID", example = "17085")
    private String kmsId;

    @Schema(description = "原始存证内容（加密存储）")
    private String depositContent;

    @Schema(description = "内容哈希值，用于校验")
    private String contentHash;

    @Schema(description = "文件存储路径/键（如OSS key）")
    private String fileKey;

    @Schema(description = "文件哈希值")
    private String fileHash;

    @Schema(description = "存证状态：0-待存证，1-存证中，2-存证成功，3-存证失败", example = "1")
    private Integer depositStatus;

    @Schema(description = "验证状态：0-未验证，1-验证通过，2-验证失败", example = "1")
    private Integer verifyStatus;

    @Schema(description = "区块高度")
    private Long blockNumber;

    @Schema(description = "区块时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] blockTime;

    @Schema(description = "gas消耗")
    private Long gasUsed;

    @Schema(description = "结果码")
    private Integer resultCode;

    @Schema(description = "执行代码")
    private Integer execCode;

    @Schema(description = "交易是否完成")
    private Boolean txFinish;

    @Schema(description = "交易是否成功")
    private Boolean txSuccess;

    @Schema(description = "交易错误信息")
    private String txErrorMsg;

    @Schema(description = "存证时间（业务时间）")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] depositTime;

    @Schema(description = "上链时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] chainTime;

    @Schema(description = "验证时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] verifyTime;

    @Schema(description = "扩展元数据")
    private String metadata;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}