package cn.iocoder.yudao.module.carbon.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 蚂蚁链交易结果码
 */
@Getter
@AllArgsConstructor
public enum TxResultCodeEnum {
    SUCCESS(0, "成功"),
    PENDING(104, "处理中"),
    FAILED(1, "失败"),
    TIMEOUT(105, "超时");

    private final Integer code;
    private final String desc;
}
