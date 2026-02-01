package cn.iocoder.yudao.module.antchain.util;

import cn.iocoder.yudao.module.antchain.enums.AntchainDepositEnums;
import cn.iocoder.yudao.module.carbon.enums.DepositBizTypeEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 存证业务流水号生成工具类
 * 生成格式：业务类型+时间戳+序列号
 */
@Component
@Slf4j
public class DepositBizNoGenerator {


    private static final DateTimeFormatter TIMESTAMP_FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");


    private static String machineId;
    private static final SecureRandom RANDOM = new SecureRandom();

    // ========== 初始化方法 ==========

    static {
        try {
            // 生成机器标识：IP地址最后一段 + 进程ID
            String hostAddress = InetAddress.getLocalHost().getHostAddress();
            String[] ipParts = hostAddress.split("\\.");
            String lastIpPart = ipParts.length > 0 ? ipParts[ipParts.length - 1] : "000";

            // 获取进程ID
            long pid = ProcessHandle.current().pid();
            String pidStr = String.format("%05d", pid % 100000);

            machineId = lastIpPart + pidStr.substring(pidStr.length() - 3);

        } catch (UnknownHostException e) {
            log.warn("获取本机IP失败，使用随机机器标识", e);
            machineId = String.format("%03d", RANDOM.nextInt(1000));
        }
    }

    // ========== 生成方法 ==========

    /**
     * 生成业务流水号
     *
     * @param bizType 业务类型
     * @return 订单ID
     */
    public static String generateBizNo(String bizType){
        // 1. 获取时间戳
        String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMATTER);

        // 2. 生成随机后缀（防止碰撞）
        String randomSuffix = String.format("%03d", RANDOM.nextInt(1000));

        // 4. 构建业务流水号
        StringBuilder bizNo = new StringBuilder();

        // 业务类型前缀
        if (bizType != null && !bizType.isEmpty()) {
            String bizCode = getBizTypeCode(bizType);
            bizNo.append(bizCode);
        }

        // 时间戳
        bizNo.append(timestamp);

        // 随机后缀
        bizNo.append(randomSuffix);

        String result = bizNo.toString().toUpperCase();

        log.debug("生成业务流水号: {}, 业务类型: {}", result, bizType);
        return result;
    }

    /**
     * 获取业务类型代码
     */
    private static String getBizTypeCode(String bizType) {
        if (bizType == null || bizType.isEmpty()) {
            return "UNKN";
        }

        // 从枚举中查找
        DepositBizTypeEnum enumBizType = DepositBizTypeEnum.getByCode(bizType);
        if (enumBizType != null) {
            // 取前4个大写字母
            return enumBizType.name();
        }

        // 默认处理：取前4个字符，不足补X
        return bizType.toUpperCase();
    }

    /**
     * 根据业务类型代码获取业务类型
     */
    private static String getBizTypeByCode(String code) {
        if (code == null || code.isEmpty()) {
            return "other";
        }

        // 在枚举中查找
        for (AntchainDepositEnums.BizType bizType : AntchainDepositEnums.BizType.values()) {
            String typeCode = getBizTypeCode(bizType.getCode());
            if (typeCode.equals(code)) {
                return bizType.getCode();
            }
        }

        return "other";
    }

}