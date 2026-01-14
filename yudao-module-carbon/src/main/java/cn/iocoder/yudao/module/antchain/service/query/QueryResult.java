package cn.iocoder.yudao.module.antchain.service.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 查询结果封装类
 */
@Data
@ToString
@Accessors(chain = true)
public class QueryResult {

    // ========== 查询信息 ==========
    @Schema(description = "查询类型", example = "TRANSACTION_BY_HASH")
    private String queryType;

    @Schema(description = "查询参数", example = "f7be34fb725c591564a237d4430c1df68676c49b1a35f57a31c6aaeb9cdf269c")
    private String queryParam;

    @Schema(description = "查询时间", example = "2023-12-01 10:00:00")
    private LocalDateTime queryTime;

    @Schema(description = "响应时间", example = "2023-12-01 10:00:02")
    private LocalDateTime responseTime;

    // ========== 查询结果 ==========
    @Schema(description = "是否成功", example = "true")
    private boolean success;

    @Schema(description = "错误码", example = "0")
    private String errorCode;

    @Schema(description = "错误信息", example = "成功")
    private String errorMsg;

    @Schema(description = "查询数据")
    private Map<String, Object> data;

    @Schema(description = "原始响应数据")
    private Map<String, Object> rawResponse;

    // ========== 性能指标 ==========
    @Schema(description = "查询耗时（毫秒）", example = "200")
    private Long costTime;

    @Schema(description = "请求大小（字节）", example = "1024")
    private Long requestSize;

    @Schema(description = "响应大小（字节）", example = "2048")
    private Long responseSize;

    // ========== 便捷方法 ==========

    /**
     * 获取耗时（毫秒）
     */
    public Long getCostTime() {
        if (queryTime != null && responseTime != null) {
            return java.time.Duration.between(queryTime, responseTime).toMillis();
        }
        return costTime;
    }

    /**
     * 获取格式化结果
     */
    public String getFormattedResult() {
        if (success) {
            return String.format("查询成功，耗时：%dms", getCostTime());
        } else {
            return String.format("查询失败，错误码：%s，错误信息：%s",
                    errorCode, errorMsg);
        }
    }

    /**
     * 判断是否包含指定字段
     */
    public boolean hasField(String fieldName) {
        return data != null && data.containsKey(fieldName);
    }

    /**
     * 获取字段值
     */
    public Object getField(String fieldName) {
        return data != null ? data.get(fieldName) : null;
    }

    /**
     * 获取字段值（字符串）
     */
    public String getFieldAsString(String fieldName) {
        Object value = getField(fieldName);
        return value != null ? value.toString() : null;
    }

    /**
     * 获取字段值（整数）
     */
    public Integer getFieldAsInteger(String fieldName) {
        Object value = getField(fieldName);
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        return null;
    }

    /**
     * 获取字段值（长整数）
     */
    public Long getFieldAsLong(String fieldName) {
        Object value = getField(fieldName);
        if (value instanceof Number) {
            return ((Number) value).longValue();
        }
        return null;
    }
}