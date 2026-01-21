package cn.iocoder.yudao.module.carbon.enums;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * 碳排放明细来源类型枚举
 */
@Getter
public enum CarbonEmissionDetailSourceTypeEnum {

    /**
     * 企业
     */
    CARBON_EMISSION_DETAIL_SOURCE_TYPE_ENTERPRISE("ENTERPRISE", "企业"),

    /**
     * 车间
     */
    CARBON_EMISSION_DETAIL_SOURCE_TYPE_WORKSHOP("WORKSHOP", "车间"),

    /**
     * 设备
     */
    CARBON_EMISSION_DETAIL_SOURCE_TYPE_EQUIPMENT("EQUIPMENT", "设备"),

    /**
     * 产品
     */
    CARBON_EMISSION_DETAIL_SOURCE_TYPE_PRODUCT("PRODUCT", "产品");

    private static final Map<String, CarbonEmissionDetailSourceTypeEnum> VALUE_TO_ENUM = new HashMap<>();

    static {
        for (CarbonEmissionDetailSourceTypeEnum item : values()) {
            VALUE_TO_ENUM.put(item.value, item);
        }
    }

    private final String value;
    private final String label;

    CarbonEmissionDetailSourceTypeEnum(String value, String label) {
        this.value = value;
        this.label = label;
    }

    /**
     * 根据 value 获取枚举
     *
     * @param value 数据库存储值
     * @return 对应枚举（Optional）
     */
    public static Optional<CarbonEmissionDetailSourceTypeEnum> getEnumByValue(String value) {
        if (value == null || value.isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(VALUE_TO_ENUM.get(value));
    }
}
