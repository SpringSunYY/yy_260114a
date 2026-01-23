package cn.iocoder.yudao.module.carbon.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 验证状态枚举
 */
@Getter
@AllArgsConstructor
public enum VerifyStatusEnum {

    NOT_VERIFIED(0, "未验证"),
    VERIFIED_SUCCESS(1, "验证通过"),
    VERIFIED_FAILED(2, "验证失败"),
    VERIFYING(3, "验证中");

    private final Integer code;
    private final String name;

    public static String getNameByCode(Integer code) {
        for (VerifyStatusEnum status : values()) {
            if (status.getCode().equals(code)) {
                return status.getName();
            }
        }
        return null;
    }
}