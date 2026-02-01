package cn.iocoder.yudao.module.carbon.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 碳排放数据状态枚举
 *
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum EmissionDataStatusEnum {

    DRAFT(0, "草稿"),
    SUBMIT(1, "提交"),
    APPROVE(2, "审核通过"),
    REJECT(3, "审核驳回");

    private final Integer code;
    private final String name;

    public static EmissionDataStatusEnum getByCode(Integer code) {
        for (EmissionDataStatusEnum status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    public static String getNameByCode(Integer code) {
        EmissionDataStatusEnum status = getByCode(code);
        return status != null ? status.getName() : "未知";
    }
}
