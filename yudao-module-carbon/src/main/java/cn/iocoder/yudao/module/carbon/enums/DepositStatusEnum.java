package cn.iocoder.yudao.module.carbon.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 存证状态枚举
 */
@Getter
@AllArgsConstructor
public enum DepositStatusEnum {

    PENDING(0, "待存证"),
    PROCESSING(1, "存证中"),
    SUCCESS(2, "存证成功"),
    FAILED(3, "存证失败"),
    TIMEOUT(4, "存证超时");

    private final Integer code;
    private final String name;

    public static DepositStatusEnum getByCode(Integer code) {
        for (DepositStatusEnum status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    public static String getNameByCode(Integer code) {
        DepositStatusEnum status = getByCode(code);
        return status != null ? status.getName() : "未知";
    }
}
