package cn.iocoder.yudao.module.carbon.enums;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * 碳排放明细来源类型枚举
 */
@Getter
public enum CarbonEmissionSourceTypeEnum {

    /**
     * 企业
     */
    CARBON_EMISSION_SOURCE_TYPE_ENTERPRISE("enterprise", "企业"),

    /**
     * 车间
     */
    CARBON_EMISSION_SOURCE_TYPE_WORKSHOP("workshop", "车间"),

    /**
     * 设备
     */
    CARBON_EMISSION_SOURCE_TYPE_EQUIPMENT("equipment", "设备"),

    /**
     * 产品
     */
    CARBON_EMISSION_SOURCE_TYPE_PRODUCT("product", "产品");

    private static final Map<String, CarbonEmissionSourceTypeEnum> VALUE_TO_ENUM = new HashMap<>();

    static {
        for (CarbonEmissionSourceTypeEnum item : values()) {
            VALUE_TO_ENUM.put(item.value, item);
        }
    }

    private final String value;
    private final String label;

    CarbonEmissionSourceTypeEnum(String value, String label) {
        this.value = value;
        this.label = label;
    }

    /**
     * 根据 value 获取枚举
     *
     * @param value 数据库存储值
     * @return 对应枚举（Optional）
     */
    public static Optional<CarbonEmissionSourceTypeEnum> getEnumByValue(String value) {
        if (value == null || value.isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(VALUE_TO_ENUM.get(value));
    }
}
