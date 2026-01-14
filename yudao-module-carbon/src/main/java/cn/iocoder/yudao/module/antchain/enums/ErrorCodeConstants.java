package cn.iocoder.yudao.module.antchain.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

/**
 * CRM 错误码枚举类
 * <p>
 * crm 系统，使用 1-020-000-000 段
 */
public interface ErrorCodeConstants {

    // ========== 合同管理 1-020-000-000 ==========
    ErrorCode ANTCHAIN_INIT_FAILE = new ErrorCode(1_020_000_000, "蚂蚁链服务初始化失败");
    ErrorCode ANTCHAIN_DECRYPT_CONTENT_FAILE = new ErrorCode(1_020_000_001, "解密存证内容失败");
    ErrorCode ANTCHAIN_ENCRYPT_CONTENT_FAILE = new ErrorCode(1_020_000_002, "加密存证内容失败");


    ErrorCode ANTCHAIN_CALCULATE_HASH_FAILE = new ErrorCode(1_020_000_003, "计算哈希失败");
    ErrorCode ANTCHAIN_DECRYPT_WITH_VERIFICATION_FAILE = new ErrorCode(1_020_000_004, "验证并解密内容失败");
    ErrorCode ANTCHAIN_GENERATE_SECRET_KEY_FAILE = new ErrorCode(1_020_000_005, "生成加密密钥失败");

    ErrorCode ANTCHAIN_ENCRYPT_WITH_RESULT_FAILE = new ErrorCode(1_020_000_006, "安全加密内容失败");
    ErrorCode ANTCHAIN_CALCULATE_FILE_HASH_FAILE = new ErrorCode(1_020_000_007, "计算文件哈希失败");

    ErrorCode ANTCHAIN_DEPOSIT_EXISTS = new ErrorCode(1_020_000_008, "已存在存证记录");


}
