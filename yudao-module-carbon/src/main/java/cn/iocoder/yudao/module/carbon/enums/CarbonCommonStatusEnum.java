package cn.iocoder.yudao.module.carbon.enums;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Carbon API Key 状态枚举
 */
@Getter
public enum CarbonCommonStatusEnum {

    /**
     * 正常
     */
    NORMAL("1", "正常"),

    /**
     * 禁用
     */
    DISABLE("0", "禁用");

    private static final Map<String, CarbonCommonStatusEnum> VALUE_TO_ENUM = new HashMap<>();

    static {
        for (CarbonCommonStatusEnum item : values()) {
            VALUE_TO_ENUM.put(item.value, item);
        }
    }

    private final String value;
    private final String label;

    CarbonCommonStatusEnum(String value, String label) {
        this.value = value;
        this.label = label;
    }

    /**
     * 根据 value 获取枚举
     *
     * @param value 数据库存储值
     * @return 对应枚举（Optional）
     */
    public static Optional<CarbonCommonStatusEnum> getEnumByValue(String value) {
        if (value == null || value.isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(VALUE_TO_ENUM.get(value));
    }
}
