package cn.iocoder.yudao.module.antchain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

public class AntchainDepositEnums {

    /**
     * 存证状态枚举
     */
    @Getter
    @AllArgsConstructor
    public enum DepositStatus {
        PENDING(0, "待存证"),
        PROCESSING(1, "存证中"),
        SUCCESS(2, "存证成功"),
        FAILED(3, "存证失败"),
        TIMEOUT(4, "存证超时");

        private final Integer code;
        private final String name;

        public static DepositStatus getByCode(Integer code) {
            for (DepositStatus status : values()) {
                if (status.getCode().equals(code)) {
                    return status;
                }
            }
            return null;
        }

        public static String getNameByCode(Integer code) {
            DepositStatus status = getByCode(code);
            return status != null ? status.getName() : "未知";
        }
    }

    /**
     * 验证状态枚举
     */
    @Getter
    @AllArgsConstructor
    public enum VerifyStatus {
        NOT_VERIFIED(0, "未验证"),
        VERIFIED_SUCCESS(1, "验证通过"),
        VERIFIED_FAILED(2, "验证失败"),
        VERIFYING(3, "验证中");

        private final Integer code;
        private final String name;

        public static String getNameByCode(Integer code) {
            for (VerifyStatus status : values()) {
                if (status.getCode().equals(code)) {
                    return status.getName();
                }
            }
            return null;
        }
    }

    /**
     * 验证类型枚举
     */
    @Getter
    @AllArgsConstructor
    public enum VerifyType {
        CONTENT("content", "内容验证"),
        CHAIN("chain", "链上验证"),
        COMPLETE("complete", "完整验证");

        private final String code;
        private final String name;
    }

    /**
     * 存证错误码枚举
     */
    @Getter
    @AllArgsConstructor
    public enum DepositErrorCode {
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

    /**
     * 业务类型枚举
     */
    @Getter
    @AllArgsConstructor
    public enum BizType {
        CONTRACT("contract", "合同"),
        INVOICE("invoice", "发票"),
        CERTIFICATE("certificate", "证书"),
        REPORT("report", "报告"),
        LOG("log", "日志"),
        DATA("data", "数据"),
        EVIDENCE("evidence", "证据"),
        OTHER("other", "其他");

        private final String code;
        private final String name;

        public static BizType getByCode(String code) {
            for (BizType type : values()) {
                if (type.getCode().equals(code)) {
                    return type;
                }
            }
            return OTHER;
        }
    }
}