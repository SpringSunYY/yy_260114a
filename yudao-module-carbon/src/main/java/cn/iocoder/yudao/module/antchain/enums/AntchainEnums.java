package cn.iocoder.yudao.module.antchain.enums;
import lombok.AllArgsConstructor;
import lombok.Getter;

public class AntchainEnums {

    /**
     * 存证状态枚举
     */
    @Getter
    @AllArgsConstructor
    public enum DepositStatus {
        PENDING(0, "待存证"),
        PROCESSING(1, "存证中"),
        SUCCESS(2, "存证成功"),
        FAILED(3, "存证失败");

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
    }

    /**
     * 验证状态枚举
     */
    @Getter
    @AllArgsConstructor
    public enum VerifyStatus {
        NOT_VERIFIED(0, "未验证"),
        VERIFIED_SUCCESS(1, "验证通过"),
        VERIFIED_FAILED(2, "验证失败");

        private final Integer code;
        private final String name;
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
        OTHER("other", "其他");

        private final String code;
        private final String name;
    }

    /**
     * 蚂蚁链交易结果码
     */
    @Getter
    @AllArgsConstructor
    public enum TxResultCode {
        SUCCESS(0, "成功"),
        PENDING(104, "处理中"),
        FAILED(1, "失败"),
        TIMEOUT(105, "超时");

        private final Integer code;
        private final String desc;
    }
}
