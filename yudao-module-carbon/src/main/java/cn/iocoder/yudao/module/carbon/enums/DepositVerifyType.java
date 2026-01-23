package cn.iocoder.yudao.module.carbon.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 验证类型枚举
 */
@Getter
@AllArgsConstructor
public enum DepositVerifyType {
    CONTENT("content", "内容验证"),
    CHAIN("chain", "链上验证"),
    COMPLETE("complete", "完整验证");

    private final String code;
    private final String name;
}
