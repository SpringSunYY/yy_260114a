package cn.iocoder.yudao.module.antchain.util;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * 存证结果封装类（用于内部服务传递）
 */
@Data
@ToString
@Accessors(chain = true)
public class DepositResult {

    // ========== 基本结果 ==========
    @Schema(description = "是否成功", example = "true")
    private boolean success;

    @Schema(description = "错误码", example = "0")
    private String errorCode;

    @Schema(description = "错误信息", example = "成功")
    private String errorMsg;

    @Schema(description = "请求时间", example = "2023-12-01 10:00:00")
    private LocalDateTime requestTime;

    @Schema(description = "响应时间", example = "2023-12-01 10:00:05")
    private LocalDateTime responseTime;

    // ========== 业务标识 ==========
    @Schema(description = "存证记录ID", example = "1024")
    private Long depositId;

    @Schema(description = "业务类型", example = "contract")
    private String bizType;

    @Schema(description = "业务ID", example = "CT20231201001")
    private String bizId;

    @Schema(description = "订单ID", example = "order_1701412800000")
    private String orderId;

    // ========== 链上信息 ==========
    @Schema(description = "交易哈希", example = "f7be34fb725c591564a237d4430c1df68676c49b1a35f57a31c6aaeb9cdf269c")
    private String txHash;

    @Schema(description = "链ID", example = "a00e36c5")
    private String chainId;

    @Schema(description = "区块高度", example = "123456")
    private BigInteger blockNumber;

    @Schema(description = "区块时间", example = "2023-12-01 10:05:30")
    private LocalDateTime blockTime;

    @Schema(description = "gas消耗", example = "21000")
    private BigInteger gasUsed;

    @Schema(description = "交易结果码", example = "0")
    private Integer resultCode;

    @Schema(description = "执行代码", example = "0")
    private Integer execCode;

    @Schema(description = "交易是否完成", example = "true")
    private Boolean txFinish;

    @Schema(description = "交易是否成功", example = "true")
    private Boolean txSuccess;

    @Schema(description = "交易输出", example = "")
    private String output;

    @Schema(description = "交易日志")
    private String logs;

    // ========== 存证内容 ==========
    @Schema(description = "存证内容哈希", example = "a1b2c3d4e5f67890...")
    private String contentHash;

    @Schema(description = "存证内容长度", example = "1024")
    private Integer contentLength;

    @Schema(description = "文件哈希", example = "b2c3d4e5f67890a1...")
    private String fileHash;

    // ========== 性能指标 ==========
    @Schema(description = "总耗时（毫秒）", example = "5300")
    private Long totalCost;

    @Schema(description = "网络耗时（毫秒）", example = "120")
    private Long networkCost;

    @Schema(description = "链上处理耗时（毫秒）", example = "5180")
    private Long chainCost;

    @Schema(description = "请求大小（字节）", example = "2048")
    private Long requestSize;

    @Schema(description = "响应大小（字节）", example = "512")
    private Long responseSize;

    // ========== 扩展信息 ==========
    @Schema(description = "原始响应数据")
    private Map<String, Object> rawResponse;

    @Schema(description = "回调信息")
    private CallbackInfo callbackInfo;

    @Schema(description = "重试次数", example = "0")
    private Integer retryCount;

    // ========== 内部类 ==========
    @Data
    @ToString
    @Accessors(chain = true)
    public static class CallbackInfo {
        @Schema(description = "回调URL", example = "https://api.example.com/callback/deposit")
        private String url;

        @Schema(description = "回调状态", example = "pending")
        private String status;

        @Schema(description = "回调次数", example = "0")
        private Integer callbackCount;

        @Schema(description = "最后回调时间")
        private LocalDateTime lastCallbackTime;

        @Schema(description = "回调响应")
        private String callbackResponse;
    }

    // ========== 便捷方法 ==========

    /**
     * 获取耗时（毫秒）
     */
    public Long getCostTime() {
        if (requestTime != null && responseTime != null) {
            return java.time.Duration.between(requestTime, responseTime).toMillis();
        }
        return totalCost;
    }

    /**
     * 判断是否需要重试
     */
    public boolean needRetry() {
        return !success &&
                retryCount != null &&
                retryCount < 3 &&
                !"ACCOUNT_CONFIG_ERROR".equals(errorCode);
    }

    /**
     * 获取格式化结果描述
     */
    public String getFormattedResult() {
        if (success) {
            return String.format("存证成功，交易哈希：%s，区块高度：%d，耗时：%dms",
                    txHash, blockNumber, getCostTime());
        } else {
            return String.format("存证失败，错误码：%s，错误信息：%s",
                    errorCode, errorMsg);
        }
    }

    /**
     * 转换为Map格式
     */
    public Map<String, Object> toMap() {
        return Map.of(
                "success", success,
                "errorCode", errorCode,
                "errorMsg", errorMsg,
                "txHash", txHash,
                "blockNumber", blockNumber,
                "gasUsed", gasUsed,
                "costTime", getCostTime()
        );
    }
}
