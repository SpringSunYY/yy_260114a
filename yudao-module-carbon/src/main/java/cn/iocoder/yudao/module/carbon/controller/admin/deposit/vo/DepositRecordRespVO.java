package cn.iocoder.yudao.module.carbon.controller.admin.deposit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 蚂蚁链存证记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DepositRecordRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30742")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "业务类型：ENTERPRISE_ENERGY企业能耗、WORKSHOP_ENERGY车间能耗、EQUIPMENT_ENERGY设备能耗、" +
            "ENTERPRISE_EMISSION企业碳排、WORKSHOP_EMISSION车间碳排、EQUIPMENT_EMISSION设备碳排、PRODUCT_EMISSION产品碳排", example = "ENTERPRISE_ENERGY企业能耗")
    @ExcelProperty("业务类型：ENTERPRISE_ENERGY企业能耗、WORKSHOP_ENERGY车间能耗、EQUIPMENT_ENERGY设备能耗、\" +\n" +
            "            \"ENTERPRISE_EMISSION企业碳排、WORKSHOP_EMISSION车间碳排、EQUIPMENT_EMISSION设备碳排、PRODUCT_EMISSION产品碳排")
    private String bizType;

    @Schema(description = "业务编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "24724")
    @ExcelProperty("业务编号")
    private String bizId;

    @Schema(description = "业务流水号")
    @ExcelProperty("业务流水号")
    private String bizNo;

    @Schema(description = "蚂蚁链订单ID，唯一索引", requiredMode = Schema.RequiredMode.REQUIRED, example = "10212")
    @ExcelProperty("蚂蚁链订单ID，唯一索引")
    private String orderId;

    @Schema(description = "交易哈希")
    @ExcelProperty("交易哈希")
    private String txHash;

    @Schema(description = "链ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30243")
    @ExcelProperty("链ID")
    private String chainId;

    @Schema(description = "账户名", requiredMode = Schema.RequiredMode.REQUIRED, example = "12859")
    @ExcelProperty("账户名")
    private String account;

    @Schema(description = "KMS密钥ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "17085")
    @ExcelProperty("KMS密钥ID")
    private String kmsId;

    @Schema(description = "原始存证内容（加密存储）")
    @ExcelProperty("原始存证内容（加密存储）")
    private String depositContent;

    @Schema(description = "内容哈希值，用于校验", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("内容哈希值，用于校验")
    private String contentHash;

    @Schema(description = "文件存储路径/键（如OSS key）")
    @ExcelProperty("文件存储路径/键（如OSS key）")
    private String fileKey;

    @Schema(description = "文件哈希值")
    @ExcelProperty("文件哈希值")
    private String fileHash;

    @Schema(description = "存证状态：0-待存证，1-存证中，2-存证成功，3-存证失败", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("存证状态：0-待存证，1-存证中，2-存证成功，3-存证失败")
    private Integer depositStatus;

    @Schema(description = "验证状态：0-未验证，1-验证通过，2-验证失败", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("验证状态：0-未验证，1-验证通过，2-验证失败")
    private Integer verifyStatus;

    @Schema(description = "区块高度")
    @ExcelProperty("区块高度")
    private Long blockNumber;

    @Schema(description = "区块时间")
    @ExcelProperty("区块时间")
    private LocalDateTime blockTime;

    @Schema(description = "gas消耗")
    @ExcelProperty("gas消耗")
    private Long gasUsed;

    @Schema(description = "结果码")
    @ExcelProperty("结果码")
    private Integer resultCode;

    @Schema(description = "执行代码")
    @ExcelProperty("执行代码")
    private Integer execCode;

    @Schema(description = "交易是否完成")
    @ExcelProperty("交易是否完成")
    private Boolean txFinish;

    @Schema(description = "交易是否成功")
    @ExcelProperty("交易是否成功")
    private Boolean txSuccess;

    @Schema(description = "交易错误信息")
    @ExcelProperty("交易错误信息")
    private String txErrorMsg;

    @Schema(description = "存证时间（业务时间）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("存证时间（业务时间）")
    private LocalDateTime depositTime;

    @Schema(description = "上链时间")
    @ExcelProperty("上链时间")
    private LocalDateTime chainTime;

    @Schema(description = "验证时间")
    @ExcelProperty("验证时间")
    private LocalDateTime verifyTime;

    @Schema(description = "扩展元数据")
    @ExcelProperty("扩展元数据")
    private String metadata;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
