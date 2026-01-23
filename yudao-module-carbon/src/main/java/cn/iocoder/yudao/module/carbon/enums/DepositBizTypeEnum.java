package cn.iocoder.yudao.module.carbon.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import javax.validation.constraints.NotEmpty;

/**
 * 存证业务类型枚举
 */
@Getter
@RequiredArgsConstructor
public enum DepositBizTypeEnum {

    @NotEmpty(message = "业务类型不能为空")
    ENTERPRISE_ENERGY("enterprise_energy","企业能耗"), //企业能耗
    WORKSHOP_ENERGY("workshop_energy", "车间能耗"), //车间能耗
    EQUIPMENT_ENERGY("equipment_energy", "设备能耗"), //设备能耗
    ENTERPRISE_EMISSION("enterprise_emission", "企业碳排"), //企业碳排
    WORKSHOP_EMISSION("workshop_emission", "车间碳排"), //车间碳排
    EQUIPMENT_EMISSION("equipment_emission", "设备碳排"), //设备碳排
    PRODUCT_EMISSION("product_emission", "产品碳排"), //
    CERTIFICATE("certificate", "证书"),
    REPORT("report", "报告"),
    LOG("log", "日志"),
    DATA("data", "数据"),
    OTHER("other", "其他");

    private final String code;
    private final String name;

    public static DepositBizTypeEnum getByCode(String code) {
        for (DepositBizTypeEnum type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return OTHER;
    }

}
