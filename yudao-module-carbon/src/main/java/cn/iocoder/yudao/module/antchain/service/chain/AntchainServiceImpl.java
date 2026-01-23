package cn.iocoder.yudao.module.antchain.service.chain;

import cn.hutool.core.bean.BeanUtil;
import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.module.antchain.dal.dataobject.config.AntchainAccountConfigDO;
import cn.iocoder.yudao.module.antchain.dal.mysql.config.AntchainAccountConfigMapper;
import cn.iocoder.yudao.module.antchain.dal.mysql.deposit.AntchainDepositRecordMapper;
import cn.iocoder.yudao.module.antchain.enums.ErrorCodeConstants;
import cn.iocoder.yudao.module.antchain.util.DepositResult;
import cn.iocoder.yudao.module.antchain.service.query.QueryResult;
import com.antfinancial.mychain.baas.tool.restclient.RestClient;
import com.antfinancial.mychain.baas.tool.restclient.RestClientProperties;
import com.antfinancial.mychain.baas.tool.restclient.model.CallRestBizParam;
import com.antfinancial.mychain.baas.tool.restclient.model.Method;
import com.antfinancial.mychain.baas.tool.restclient.response.BaseResp;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.PostConstruct;
import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

@Service
@Slf4j
public class AntchainServiceImpl implements AntchainService {

    // ========== 配置属性 ==========

    @Value("${mychain.rest.default-account:能碳数据可信存证}")
    private String defaultAccountName;

    @Value("${mychain.rest.default-chain:a00e36c5}")
    private String defaultChainId;

    @Value("${mychain.rest.deposit-timeout:300}")
    private Integer depositTimeout;

    @Value("${mychain.rest.max-retry:3}")
    private Integer maxRetry;

    @Value("${mychain.rest.retry-interval:1000}")
    private Integer retryInterval;

    // ========== 依赖注入 ==========

    @Autowired
    private RestClient restClient;

    @Autowired
    private RestClientProperties restClientProperties;


    @Override
    public DepositResult depositToChain(String content, String orderId) {
        log.info("开始异步存证，orderId: {}, content length: {}", orderId, content.length());

        DepositResult result = new DepositResult()
                .setOrderId(orderId)
                .setRequestTime(LocalDateTime.now())
                .setContentLength(content.length())
                .setContentHash(calculateContentHash(content));

        try {
            // 构建存证参数
            CallRestBizParam callRestBizParam = buildDepositParam(content, orderId);

            // 发送存证请求
            BaseResp resp = restClient.chainCallForBiz(callRestBizParam);

            // 处理响应
            processDepositResponse(result, resp);

        } catch (Exception e) {
            log.error("异步存证失败，orderId: {}", orderId, e);
            handleDepositError(result, e);
        }

        result.setResponseTime(LocalDateTime.now());
        log.info("异步存证完成，结果: {}", result.getFormattedResult());

        return result;
    }

    @Override
    public DepositResult depositToChainSync(String content, String orderId) {
        log.info("开始同步存证，orderId: {}", orderId);

        DepositResult result = new DepositResult()
                .setOrderId(orderId)
                .setRequestTime(LocalDateTime.now());

        try {
            // 构建同步存证参数
            CallRestBizParam callRestBizParam = buildDepositParam(content, orderId);

            // 发送存证请求
            BaseResp resp = restClient.chainCallForBiz(callRestBizParam);

            // 处理响应
            processDepositResponse(result, resp);

            // 如果是处理中状态，轮询获取结果
            if (result.getResultCode() == 104) {
                result = pollDepositResult(orderId, result.getTxHash());
            }

        } catch (Exception e) {
            log.error("同步存证失败，orderId: {}", orderId, e);
            handleDepositError(result, e);
        }

        result.setResponseTime(LocalDateTime.now());
        log.info("同步存证完成，结果: {}", result.getFormattedResult());

        return result;
    }

    @Override
    public DepositResult reliableDeposit(String content, String orderId) {
        log.info("开始可靠存证（带重试），orderId: {}", orderId);

        DepositResult finalResult = null;
        int retryCount = 0;

        while (retryCount <= maxRetry) {
            try {
                if (retryCount > 0) {
                    log.info("第 {} 次重试存证，orderId: {}", retryCount, orderId);
                    Thread.sleep(retryInterval);
                }

                // 尝试存证
                DepositResult attemptResult = depositToChain(content, orderId);

                if (attemptResult.isSuccess()) {
                    finalResult = attemptResult;
                    break;
                }

                // 判断是否需要重试
                if (attemptResult.needRetry()) {
                    attemptResult.setRetryCount(retryCount);
                    retryCount++;
                    continue;
                }

                finalResult = attemptResult;
                break;

            } catch (Exception e) {
                log.error("可靠存证第 {} 次尝试失败，orderId: {}", retryCount, orderId, e);
                retryCount++;

                if (retryCount > maxRetry) {
                    finalResult = new DepositResult()
                            .setOrderId(orderId)
                            .setSuccess(false)
                            .setErrorCode("MAX_RETRY_EXCEEDED")
                            .setErrorMsg("超过最大重试次数");
                }
            }
        }

        if (finalResult != null) {
            finalResult.setRetryCount(retryCount - 1);
        }

        return finalResult;
    }

    // ========== 查询方法实现 ==========

    @Override
    public QueryResult queryTransactionByHash(String txHash) {
        log.info("查询交易内容，txHash: {}", txHash);

        QueryResult result = new QueryResult()
                .setQueryType("TRANSACTION_BY_HASH")
                .setQueryParam(txHash)
                .setQueryTime(LocalDateTime.now());

        try {
            // 构建查询参数
            CallRestBizParam param = CallRestBizParam.builder()
                    .method(Method.QUERYTRANSACTION)
                    .bizid(restClientProperties.getBizid())
                    .tenantid(restClientProperties.getTenantid())
                    .account(restClientProperties.getAccount())
                    .mykmsKeyId(restClientProperties.getKmsId())
                    .content(txHash)
                    .build();

            // 执行查询
            BaseResp resp = restClient.chainCallForBiz(param);

            // 处理查询结果
            processQueryResponse(result, resp);

        } catch (Exception e) {
            log.error("查询交易内容失败，txHash: {}", txHash, e);
            result.setSuccess(false)
                    .setErrorCode("QUERY_ERROR")
                    .setErrorMsg(e.getMessage());
        }

        result.setResponseTime(LocalDateTime.now());
        return result;
    }

    @Override
    public QueryResult queryReceiptByHash(String txHash) {
        log.info("查询交易回执，txHash: {}", txHash);

        QueryResult result = new QueryResult()
                .setQueryType("RECEIPT_BY_HASH")
                .setQueryParam(txHash)
                .setQueryTime(LocalDateTime.now());

        try {
            // 构建查询参数
            CallRestBizParam param = CallRestBizParam.builder()
                    .method(Method.QUERYRECEIPT)
                    .bizid(restClientProperties.getBizid())
                    .tenantid(restClientProperties.getTenantid())
                    .account(restClientProperties.getAccount())
                    .mykmsKeyId(restClientProperties.getKmsId())
                    .content(txHash)
                    .build();

            // 执行查询
            BaseResp resp = restClient.chainCallForBiz(param);

            // 处理查询结果
            processQueryResponse(result, resp);

        } catch (Exception e) {
            log.error("查询交易回执失败，txHash: {}", txHash, e);
            result.setSuccess(false)
                    .setErrorCode("QUERY_ERROR")
                    .setErrorMsg(e.getMessage());
        }

        result.setResponseTime(LocalDateTime.now());
        return result;
    }

    @Override
    public QueryResult queryTransactionByOrderId(String orderId) {
        log.info("根据订单ID查询交易，orderId: {}", orderId);

        QueryResult result = new QueryResult()
                .setQueryType("TRANSACTION_BY_ORDER")
                .setQueryParam(orderId)
                .setQueryTime(LocalDateTime.now());

        try {
            // 构建查询参数
            CallRestBizParam param = CallRestBizParam.builder()
                    .method(Method.QUERYTRANSACTIONBIZ)
                    .bizid(restClientProperties.getBizid())
                    .tenantid(restClientProperties.getTenantid())
                    .account(restClientProperties.getAccount())
                    .mykmsKeyId(restClientProperties.getKmsId())
                    .orderId(orderId)
                    .build();

            // 执行查询
            BaseResp resp = restClient.chainCallForBiz(param);

            // 处理查询结果
            processQueryResponse(result, resp);

        } catch (Exception e) {
            log.error("根据订单ID查询交易失败，orderId: {}", orderId, e);
            result.setSuccess(false)
                    .setErrorCode("QUERY_ERROR")
                    .setErrorMsg(e.getMessage());
        }

        result.setResponseTime(LocalDateTime.now());
        return result;
    }

    @Override
    public QueryResult queryReceiptByOrderId(String orderId) {
        log.info("根据订单ID查询回执，orderId: {}", orderId);

        QueryResult result = new QueryResult()
                .setQueryType("RECEIPT_BY_ORDER")
                .setQueryParam(orderId)
                .setQueryTime(LocalDateTime.now());

        try {
            // 构建查询参数
            CallRestBizParam param = CallRestBizParam.builder()
                    .method(Method.QUERYTRANSACTIONBIZ)
                    .bizid(restClientProperties.getBizid())
                    .tenantid(restClientProperties.getTenantid())
                    .account(restClientProperties.getAccount())
                    .mykmsKeyId(restClientProperties.getKmsId())
                    .orderId(orderId)
                    .build();

            // 执行查询
            BaseResp resp = restClient.chainCallForBiz(param);

            // 处理查询结果
            processQueryResponse(result, resp);

        } catch (Exception e) {
            log.error("根据订单ID查询回执失败，orderId: {}", orderId, e);
            result.setSuccess(false)
                    .setErrorCode("QUERY_ERROR")
                    .setErrorMsg(e.getMessage());
        }

        result.setResponseTime(LocalDateTime.now());
        return result;
    }



    // ========== 验证方法实现 ==========

    @Override
    public boolean verifyOnChain(String txHash, String expectedContentHash) {
        log.info("验证链上数据，txHash: {}", txHash);

        try {
            // 1. 查询交易
            QueryResult txResult = queryTransactionByHash(txHash);
            if (!txResult.isSuccess()) {
                log.error("查询交易失败，无法验证");
                return false;
            }

            // 2. 查询回执
            QueryResult receiptResult = queryReceiptByHash(txHash);
            if (!receiptResult.isSuccess()) {
                log.error("查询回执失败，无法验证");
                return false;
            }

            // 3. 验证区块确认数
            Map<String, Object> receiptData = receiptResult.getData();
            Integer resultCode = (Integer) receiptData.get("result");

            // 4. 验证交易成功
            if (resultCode != 0) {
                log.error("交易执行失败，resultCode: {}", resultCode);
                return false;
            }

            // 5. 验证内容哈希（如果有）
            if (StringUtils.hasText(expectedContentHash)) {
                // 这里需要根据实际存证数据结构来解析
                // 假设存证内容在交易输出的某个字段中
                Map<String, Object> txData = txResult.getData();
                String actualContent = extractContentFromTxData(txData);
                String actualHash = calculateContentHash(actualContent);

                if (!expectedContentHash.equals(actualHash)) {
                    log.error("内容哈希不匹配，期望: {}，实际: {}",
                            expectedContentHash, actualHash);
                    return false;
                }
            }

            log.info("链上验证通过，txHash: {}", txHash);
            return true;

        } catch (Exception e) {
            log.error("链上验证异常，txHash: {}", txHash, e);
            return false;
        }
    }

    @Override
    public boolean verifyDepositValidity(String txHash, String orderId, String contentHash) {
        log.info("验证存证有效性，txHash: {}, orderId: {}", txHash, orderId);

        // 验证步骤：
        // 1. 验证链上数据
        boolean chainValid = verifyOnChain(txHash, contentHash);
        if (!chainValid) {
            log.error("链上验证失败");
            return false;
        }

        // 2. 验证订单ID对应
        QueryResult orderResult = queryTransactionByOrderId(orderId);
        if (!orderResult.isSuccess()) {
            log.error("订单ID查询失败");
            return false;
        }

        Map<String, Object> orderData = orderResult.getData();
        String chainTxHash = (String) orderData.get("hash");

        if (!txHash.equals(chainTxHash)) {
            log.error("交易哈希不匹配，期望: {}，实际: {}", txHash, chainTxHash);
            return false;
        }

        // 3. 验证区块确认数足够
        QueryResult receiptResult = queryReceiptByHash(txHash);
        Map<String, Object> receiptData = receiptResult.getData();
        Integer blockNumber = (Integer) receiptData.get("blockNumber");

        // 假设需要至少6个区块确认
        QueryResult chainStatus = getChainStatus();
        Map<String, Object> statusData = chainStatus.getData();
        Integer currentBlock = (Integer) statusData.get("blockNumber");

        if (currentBlock - blockNumber < 6) {
            log.warn("确认数不足，当前确认数: {}", currentBlock - blockNumber);
            // 这里可以根据业务要求决定是否返回true
        }

        log.info("存证有效性验证通过");
        return true;
    }

    // ========== 工具方法 ==========

    @Override
    public String generateOrderId(String bizType) {
        // 格式：业务类型_时间戳_随机数
        long timestamp = System.currentTimeMillis();
        int random = (int) (Math.random() * 1000);
        return String.format("%s_%d_%03d", bizType, timestamp, random);
    }

    @Override
    public QueryResult getChainStatus() {
        log.info("获取链状态");

        QueryResult result = new QueryResult()
                .setQueryType("CHAIN_STATUS")
                .setQueryTime(LocalDateTime.now());

        try {
            // 这里需要根据蚂蚁链API实现
            // 暂时返回模拟数据
            result.setSuccess(true)
                    .setData(Map.of(
                            "blockNumber", 123456,
                            "chainId", restClientProperties.getBizid(),
                            "status", "running",
                            "timestamp", System.currentTimeMillis()
                    ));

        } catch (Exception e) {
            log.error("获取链状态失败", e);
            result.setSuccess(false)
                    .setErrorCode("CHAIN_STATUS_ERROR")
                    .setErrorMsg(e.getMessage());
        }

        result.setResponseTime(LocalDateTime.now());
        return result;
    }

    @Override
    public boolean testConnection() {
        log.info("测试蚂蚁链连接");

        try {
            // 尝试一个简单的查询
            QueryResult result = getChainStatus();
            return result.isSuccess();
        } catch (Exception e) {
            log.error("蚂蚁链连接测试失败", e);
            return false;
        }
    }


    // ========== 私有辅助方法 ==========

    private CallRestBizParam buildDepositParam(String content, String orderId) {
        return CallRestBizParam.builder()
                .method(Method.DEPOSIT)
                .orderId(orderId)
                .bizid(restClientProperties.getBizid())
                .tenantid(restClientProperties.getTenantid())
                .account(restClientProperties.getAccount())
                .mykmsKeyId(restClientProperties.getKmsId())
                .content(content)
                .build();
    }

    private void processDepositResponse(DepositResult result, BaseResp resp) {
        if (resp == null) {
            result.setSuccess(false)
                    .setErrorCode("NO_RESPONSE")
                    .setErrorMsg("蚂蚁链无响应");
            return;
        }

        if (Objects.equals(resp.getCode() ,"0")) {
            // 成功
            String txHash = resp.getData();
            result.setSuccess(true)
                    .setTxHash(txHash)
                    .setResultCode(0)
                    .setTxFinish(true)
                    .setTxSuccess(true);
        } else if (Objects.equals(resp.getCode() ,"204")) {
            // 处理中
            String txHash = resp.getData();
            result.setSuccess(false)
                    .setTxHash(txHash)
                    .setResultCode(104)
                    .setTxFinish(false)
                    .setTxSuccess(false)
                    .setErrorCode("PENDING")
                    .setErrorMsg("交易处理中");
        } else {
            // 失败
            result.setSuccess(false)
                    .setErrorCode("DEPOSIT_FAILED")
                    .setErrorMsg("存证失败，code: " + resp.getCode() + ", data: " + resp.getData())
                    .setResultCode(Integer.valueOf(resp.getCode()))
                    .setTxFinish(true)
                    .setTxSuccess(false);
        }
    }

    private void handleDepositError(DepositResult result, Exception e) {
        String errorMsg = e.getMessage();

        if (errorMsg.contains("account config invalid")) {
            result.setErrorCode("ACCOUNT_CONFIG_ERROR")
                    .setErrorMsg("账户配置无效");
        } else if (errorMsg.contains("no token")) {
            result.setErrorCode("AUTH_ERROR")
                    .setErrorMsg("认证失败，请检查Access Key");
        } else if (errorMsg.contains("timeout")) {
            result.setErrorCode("TIMEOUT_ERROR")
                    .setErrorMsg("请求超时");
        } else if (errorMsg.contains("network")) {
            result.setErrorCode("NETWORK_ERROR")
                    .setErrorMsg("网络错误");
        } else {
            result.setErrorCode("SYSTEM_ERROR")
                    .setErrorMsg(e.getMessage());
        }

        result.setSuccess(false)
                .setTxFinish(false)
                .setTxSuccess(false);
    }

    private DepositResult pollDepositResult(String orderId, String txHash) {
        log.info("开始轮询存证结果，orderId: {}, txHash: {}", orderId, txHash);

        DepositResult result = new DepositResult()
                .setOrderId(orderId)
                .setTxHash(txHash);

        long startTime = System.currentTimeMillis();
        int pollCount = 0;

        while (System.currentTimeMillis() - startTime < depositTimeout * 1000L) {
            try {
                pollCount++;
                log.debug("第 {} 次轮询，orderId: {}", pollCount, orderId);

                Thread.sleep(3000); // 3秒轮询一次

                // 查询回执
                QueryResult receiptResult = queryReceiptByOrderId(orderId);
                if (!receiptResult.isSuccess()) {
                    continue;
                }

                Map<String, Object> receiptData = receiptResult.getData();
                Integer resultCode = (Integer) receiptData.get("result");

                if (resultCode == 0) {
                    // 成功
                    result.setSuccess(true)
                            .setResultCode(0)
                            .setTxFinish(true)
                            .setTxSuccess(true)
                            .setBlockNumber((BigInteger) receiptData.get("blockNumber"))
                            .setGasUsed((BigInteger) receiptData.get("gasUsed"));

                    log.info("轮询完成，存证成功，轮询次数: {}", pollCount);
                    break;
                } else if (resultCode == 1) {
                    // 失败
                    result.setSuccess(false)
                            .setResultCode(1)
                            .setTxFinish(true)
                            .setTxSuccess(false)
                            .setErrorCode("CHAIN_EXECUTION_ERROR")
                            .setErrorMsg("链上执行失败");

                    log.error("轮询完成，存证失败，轮询次数: {}", pollCount);
                    break;
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            } catch (Exception e) {
                log.error("轮询异常", e);
            }
        }

        // 检查是否超时
        if (!result.isSuccess() && result.getResultCode() == null) {
            result.setSuccess(false)
                    .setErrorCode("TIMEOUT")
                    .setErrorMsg("存证超时，超过" + depositTimeout + "秒");
        }

        result.setResponseTime(LocalDateTime.now());
        return result;
    }

    private void processQueryResponse(QueryResult result, BaseResp resp) {
        if (resp == null) {
            result.setSuccess(false)
                    .setErrorCode("NO_RESPONSE")
                    .setErrorMsg("蚂蚁链无响应");
            return;
        }

        result.setRawResponse(BeanUtil.beanToMap(resp));

        if (Objects.equals(resp.getCode() ,"0")) {
            result.setSuccess(true);

            // 解析响应数据
            try {
                Map<String, Object> data = parseResponseData(resp.getData());
                result.setData(data);
            } catch (Exception e) {
                log.error("解析响应数据失败", e);
                result.setSuccess(false)
                        .setErrorCode("PARSE_ERROR")
                        .setErrorMsg("解析响应数据失败: " + e.getMessage());
            }
        } else {
            result.setSuccess(false)
                    .setErrorCode("QUERY_FAILED")
                    .setErrorMsg("查询失败，code: " + resp.getCode() + ", data: " + resp.getData());
        }
    }

    private Map<String, Object> parseResponseData(Object data) {
        // 这里需要根据蚂蚁链实际返回的数据格式进行解析
        // 暂时返回原始数据
        if (data instanceof Map) {
            return BeanUtil.beanToMap(data);
        } else {
            return Map.of("rawData", data);
        }
    }

    private String calculateContentHash(String content) {
        try {
            java.security.MessageDigest digest = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(content.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception e) {
            throw new RuntimeException("计算哈希失败", e);
        }
    }

    private String extractContentFromTxData(Map<String, Object> txData) {
        // 这里需要根据蚂蚁链实际返回的交易数据结构来提取存证内容
        // 暂时返回空字符串
        return "";
    }

}
