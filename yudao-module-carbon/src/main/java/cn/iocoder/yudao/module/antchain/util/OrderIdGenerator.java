package cn.iocoder.yudao.module.antchain.util;

import cn.iocoder.yudao.module.antchain.enums.AntchainDepositEnums;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 订单ID生成工具类
 * 生成格式：业务类型_时间戳_机器标识_序列号
 */
@Component
@Slf4j
public class OrderIdGenerator {

    // ========== 配置属性 ==========

    @Value("${server.port:8080}")
    private String serverPort;

    @Value("${spring.application.name:unknown}")
    private String applicationName;

    // ========== 内部状态 ==========

    private static final DateTimeFormatter TIMESTAMP_FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");

    private static final AtomicLong SEQUENCE = new AtomicLong(0);
    private static final long MAX_SEQUENCE = 9999L;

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
     * 生成订单ID
     *
     * @param bizType 业务类型
     * @return 订单ID
     */
    public static String generateOrderId(String bizType) {
        return generateOrderId(bizType, null);
    }

    /**
     * 生成订单ID（带业务ID）
     *
     * @param bizType 业务类型
     * @param bizId 业务ID（可选）
     * @return 订单ID
     */
    public static String generateOrderId(String bizType, String bizId) {
        // 1. 获取时间戳
        String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMATTER);

        // 2. 获取序列号
        long sequence = SEQUENCE.updateAndGet(n -> (n >= MAX_SEQUENCE) ? 0 : n + 1);
        String sequenceStr = String.format("%04d", sequence);

        // 3. 生成随机后缀（防止碰撞）
        String randomSuffix = String.format("%03d", RANDOM.nextInt(1000));

        // 4. 构建订单ID
        StringBuilder orderId = new StringBuilder();

        // 业务类型前缀
        if (bizType != null && !bizType.isEmpty()) {
            String bizCode = getBizTypeCode(bizType);
            orderId.append(bizCode).append("_");
        }

        // 时间戳
        orderId.append(timestamp).append("_");

        // 机器标识
        orderId.append(machineId).append("_");

        // 序列号
        orderId.append(sequenceStr);

        // 随机后缀
        orderId.append(randomSuffix);

        // 添加业务ID哈希（如果提供）
        if (bizId != null && !bizId.isEmpty()) {
            String bizIdHash = HashUtils.sha256Short(bizId, 6);
            orderId.append("_").append(bizIdHash);
        }

        String result = orderId.toString();

        log.debug("生成订单ID: {}, 业务类型: {}, 业务ID: {}", result, bizType, bizId);
        return result;
    }

    /**
     * 生成蚂蚁链兼容的订单ID
     * 蚂蚁链对订单ID有一定要求，需要确保唯一性
     */
    public String generateAntchainOrderId(String bizType) {
        // 蚂蚁链订单ID格式：order_时间戳_随机数
        long timestamp = System.currentTimeMillis();
        long random = RANDOM.nextLong() & Long.MAX_VALUE; // 确保为正数
        String randomStr = Long.toString(random, 36).substring(0, 8); // 取8位

        String bizCode = getBizTypeCode(bizType);

        return String.format("order_%s_%d_%s", bizCode, timestamp, randomStr);
    }

    /**
     * 生成短订单ID（用于显示）
     */
    public String generateShortOrderId(String bizType) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMddHHmmss"));
        String random = String.format("%04d", RANDOM.nextInt(10000));
        String bizCode = getBizTypeCode(bizType);

        return String.format("%s%s%s", bizCode, timestamp, random);
    }

    /**
     * 生成带校验位的订单ID
     */
    public String generateOrderIdWithCheck(String bizType) {
        String baseId = generateOrderId(bizType);
        String checkDigit = calculateCheckDigit(baseId);
        return baseId + checkDigit;
    }

    /**
     * 验证订单ID格式
     */
    public boolean validateOrderId(String orderId) {
        if (orderId == null || orderId.length() < 10) {
            return false;
        }

        // 检查是否包含校验位
        if (orderId.length() >= 32) {
            String baseId = orderId.substring(0, orderId.length() - 1);
            String checkDigit = orderId.substring(orderId.length() - 1);
            String calculatedCheckDigit = calculateCheckDigit(baseId);
            return checkDigit.equals(calculatedCheckDigit);
        }

        return true;
    }

    /**
     * 解析订单ID
     */
    public static OrderIdInfo parseOrderId(String orderId) {
        if (orderId == null) {
            return null;
        }

        OrderIdInfo info = new OrderIdInfo();
        info.setOriginalId(orderId);

        try {
            String[] parts = orderId.split("_");

            if (parts.length >= 4) {
                // 格式：业务类型_时间戳_机器标识_序列号
                info.setBizType(getBizTypeByCode(parts[0]));
                info.setTimestamp(parseTimestamp(parts[1]));
                info.setMachineId(parts[2]);
                info.setSequence(Long.parseLong(parts[3].substring(0, 4)));

                if (parts.length >= 5) {
                    info.setBizIdHash(parts[4]);
                }
            } else if (orderId.startsWith("order_")) {
                // 蚂蚁链格式：order_业务类型_时间戳_随机数
                String[] antchainParts = orderId.split("_");
                if (antchainParts.length >= 4) {
                    info.setBizType(getBizTypeByCode(antchainParts[1]));
                    info.setTimestamp(LocalDateTime.parse(
                            antchainParts[2],
                            DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS")
                    ));
                    info.setRandomPart(antchainParts[3]);
                }
            }

        } catch (Exception e) {
            log.warn("解析订单ID失败: {}", orderId, e);
        }

        return info;
    }

    // ========== 辅助方法 ==========

    /**
     * 获取业务类型代码
     */
    private static String getBizTypeCode(String bizType) {
        if (bizType == null || bizType.isEmpty()) {
            return "UNKN";
        }

        // 从枚举中查找
        AntchainDepositEnums.BizType enumBizType = AntchainDepositEnums.BizType.getByCode(bizType);
        if (enumBizType != null) {
            // 取前4个大写字母
            return enumBizType.name().substring(0, Math.min(4, enumBizType.name().length())).toUpperCase();
        }

        // 默认处理：取前4个字符，不足补X
        String code = bizType.toUpperCase();
        if (code.length() >= 4) {
            return code.substring(0, 4);
        } else {
            return String.format("%-4s", code).replace(' ', 'X');
        }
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

    /**
     * 解析时间戳
     */
    private static LocalDateTime parseTimestamp(String timestampStr) {
        try {
            return LocalDateTime.parse(timestampStr, TIMESTAMP_FORMATTER);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 计算校验位（Luhn算法变种）
     */
    private String calculateCheckDigit(String input) {
        int sum = 0;
        boolean alternate = false;

        for (int i = input.length() - 1; i >= 0; i--) {
            char c = input.charAt(i);
            int n = Character.isDigit(c) ? Character.getNumericValue(c) : (c % 10);

            if (alternate) {
                n *= 2;
                if (n > 9) {
                    n = (n % 10) + 1;
                }
            }

            sum += n;
            alternate = !alternate;
        }

        int checkDigit = (10 - (sum % 10)) % 10;
        return String.valueOf(checkDigit);
    }

    // ========== 内部类 ==========

    @Data
    public static class OrderIdInfo {
        private String originalId;
        private String bizType;
        private LocalDateTime timestamp;
        private String machineId;
        private Long sequence;
        private String randomPart;
        private String bizIdHash;

        /**
         * 获取格式化时间
         */
        public String getFormattedTime() {
            if (timestamp != null) {
                return timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            }
            return null;
        }

        /**
         * 判断是否为蚂蚁链格式
         */
        public boolean isAntchainFormat() {
            return originalId != null && originalId.startsWith("order_");
        }

        /**
         * 获取业务类型名称
         */
        public String getBizTypeName() {
            if (bizType != null) {
                AntchainDepositEnums.BizType type = AntchainDepositEnums.BizType.getByCode(bizType);
                return type != null ? type.getName() : bizType;
            }
            return null;
        }
    }

    // ========== 批量生成方法 ==========

    /**
     * 批量生成订单ID
     *
     * @param bizType 业务类型
     * @param count 生成数量
     * @return 订单ID列表
     */
    public List<String> batchGenerateOrderIds(String bizType, int count) {
        List<String> orderIds = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            orderIds.add(generateOrderId(bizType));
        }
        return orderIds;
    }

    /**
     * 生成不重复的订单ID集合
     */
    public Set<String> generateUniqueOrderIds(String bizType, int count) {
        Set<String> orderIds = new HashSet<>();
        int maxAttempts = count * 10; // 最大尝试次数

        for (int i = 0; i < maxAttempts && orderIds.size() < count; i++) {
            orderIds.add(generateOrderId(bizType));
        }

        if (orderIds.size() < count) {
            log.warn("生成不重复订单ID失败，期望: {}，实际: {}", count, orderIds.size());
        }

        return orderIds;
    }
}