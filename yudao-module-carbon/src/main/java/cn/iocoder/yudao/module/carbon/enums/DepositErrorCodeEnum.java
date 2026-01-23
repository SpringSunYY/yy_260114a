package cn.iocoder.yudao.module.carbon.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 存证错误码枚举
 */
@Getter
@AllArgsConstructor
public enum DepositErrorCodeEnum {
    SUCCESS("0", "成功"),
    ACCOUNT_CONFIG_ERROR("ACCOUNT_CONFIG_ERROR", "账户配置错误"),
    NETWORK_ERROR("NETWORK_ERROR", "网络错误"),
    TIMEOUT_ERROR("TIMEOUT_ERROR", "超时错误"),
    CHAIN_ERROR("CHAIN_ERROR", "链上错误"),
    CONTENT_ERROR("CONTENT_ERROR", "内容错误"),
    SYSTEM_ERROR("SYSTEM_ERROR", "系统错误");

    private final String code;
    private final String desc;
}