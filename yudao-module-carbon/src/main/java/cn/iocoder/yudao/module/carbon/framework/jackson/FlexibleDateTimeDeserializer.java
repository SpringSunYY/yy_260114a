package cn.iocoder.yudao.module.carbon.framework.jackson;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

import java.io.IOException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.regex.Pattern;

/**
 * 时间反序列化器
 * 支持字符串格式（yyyy-MM-dd HH:mm:ss）和时间戳格式（毫秒）
 * 自动处理不规范的日期格式，如 2024-1-1 自动转换为 2024-01-01
 *
 * @author YY
 */
public class FlexibleDateTimeDeserializer extends JsonDeserializer<LocalDateTime> {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // 正则表达式匹配各种日期时间格式
    private static final Pattern DATE_TIME_PATTERN = Pattern.compile("(\\d{4})-(\\d{1,2})-(\\d{1,2}) (\\d{1,2}):(\\d{1,2}):(\\d{1,2})");

    @Override
    public LocalDateTime deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        String text = p.getText();
        if (text == null || text.trim().isEmpty()) {
            return null;
        }

        try {
            // 尝试作为时间戳解析（毫秒）
            long timestamp = Long.parseLong(text);
            return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault());
        } catch (NumberFormatException e) {
            // 不是数字，尝试作为字符串格式解析
            try {
                // 预处理日期字符串，确保格式正确
                String normalizedText = normalizeDateTimeString(text);
                return LocalDateTime.parse(normalizedText, FORMATTER);
            } catch (Exception ex) {
                throw new IOException("Invalid date format: " + text + ". Expected format: 'yyyy-MM-dd HH:mm:ss' or timestamp in milliseconds", ex);
            }
        }
    }

    /**
     * 规范化日期时间字符串
     * 将各种不规范格式转换为标准格式 yyyy-MM-dd HH:mm:ss
     */
    private String normalizeDateTimeString(String dateTimeStr) {
        if (dateTimeStr == null) {
            return null;
        }

        // 使用正则表达式匹配并格式化
        java.util.regex.Matcher matcher = DATE_TIME_PATTERN.matcher(dateTimeStr.trim());
        if (matcher.matches()) {
            // 提取各部分
            String year = matcher.group(1);
            int monthInt = Integer.parseInt(matcher.group(2));
            int dayInt = Integer.parseInt(matcher.group(3));
            int hourInt = Integer.parseInt(matcher.group(4));
            int minuteInt = Integer.parseInt(matcher.group(5));
            int secondInt = Integer.parseInt(matcher.group(6));

            // 验证和修正日期值
            monthInt = Math.max(1, Math.min(12, monthInt)); // 月份 1-12
            dayInt = Math.max(1, Math.min(31, dayInt)); // 日期 1-31（简单验证）
            hourInt = Math.max(0, Math.min(23, hourInt)); // 小时 0-23
            minuteInt = Math.max(0, Math.min(59, minuteInt)); // 分钟 0-59
            secondInt = Math.max(0, Math.min(59, secondInt)); // 秒 0-59

            String month = String.format("%02d", monthInt);
            String day = String.format("%02d", dayInt);
            String hour = String.format("%02d", hourInt);
            String minute = String.format("%02d", minuteInt);
            String second = String.format("%02d", secondInt);

            return year + "-" + month + "-" + day + " " + hour + ":" + minute + ":" + second;
        }

        // 如果不匹配正则表达式，返回原始字符串
        return dateTimeStr;
    }
}
