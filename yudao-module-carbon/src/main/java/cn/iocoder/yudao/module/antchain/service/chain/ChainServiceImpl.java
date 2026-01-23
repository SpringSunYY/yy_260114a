package cn.iocoder.yudao.module.antchain.service.chain;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo.DepositCreateReqVO;
import cn.iocoder.yudao.module.antchain.dal.dataobject.deposit.AntchainDepositRecordDO;
import cn.iocoder.yudao.module.antchain.dal.mysql.deposit.AntchainDepositRecordMapper;
import cn.iocoder.yudao.module.antchain.enums.ErrorCodeConstants;
import cn.iocoder.yudao.module.antchain.service.encrypt.DepositEncryptService;
import cn.iocoder.yudao.module.antchain.util.HashUtils;
import cn.iocoder.yudao.module.antchain.util.OrderIdGenerator;
import cn.iocoder.yudao.module.carbon.core.biz.dto.ReceiptDecorationRespDTO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.deposit.DepositRecordDO;
import cn.iocoder.yudao.module.carbon.dal.mysql.deposit.DepositRecordMapper;
import cn.iocoder.yudao.module.carbon.enums.DepositBizTypeEnum;
import cn.iocoder.yudao.module.carbon.enums.DepositStatusEnum;
import cn.iocoder.yudao.module.carbon.enums.VerifyStatusEnum;
import com.alibaba.fastjson.JSON;
import com.antfinancial.mychain.baas.tool.restclient.RestClient;
import com.antfinancial.mychain.baas.tool.restclient.RestClientProperties;
import com.antfinancial.mychain.baas.tool.restclient.model.CallRestBizParam;
import com.antfinancial.mychain.baas.tool.restclient.model.Method;
import com.antfinancial.mychain.baas.tool.restclient.model.ReceiptDecoration;
import com.antfinancial.mychain.baas.tool.restclient.response.BaseResp;
import com.antfinancial.mychain.baas.tool.restclient.response.ReplyTransaction;
import com.antfinancial.mychain.baas.tool.restclient.response.TransactionDO;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.Collections;

@Service
@Slf4j
public class ChainServiceImpl implements ChainService {

    @Autowired
    private DepositRecordMapper depositRecordMapper;

    @Autowired
    private DepositEncryptService depositEncryptService;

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


    /**
     * 保存存证记录
     *
     * @param createReqVO 20260119
     * @return  Long 存证记录ID
     */
    @Override
    public Long createDeposit(DepositCreateReqVO createReqVO){

        // 1. 校验业务唯一性
        DepositRecordDO existing = depositRecordMapper.selectByBizId(
                createReqVO.getBizType(), createReqVO.getBizId());
        if (existing != null) {
            throw new ServiceException(ErrorCodeConstants.ANTCHAIN_DEPOSIT_EXISTS);
        }

        // 1. 设置存证业务类型 TODO 根据业务实际修改
        String bizType = DepositBizTypeEnum.ENTERPRISE_ENERGY.getCode();

        // 2. 插入存证记录
        DepositRecordDO deposit = BeanUtil.toBean(createReqVO, DepositRecordDO.class);
        deposit.setBizType(bizType);
        deposit.setAccount(restClientProperties.getAccount());
        deposit.setChainId(restClientProperties.getBizid());
        deposit.setKmsId(restClientProperties.getKmsId());
        deposit.setCreator("api user");
        deposit.setTenantId("1");

        // 生成订单ID
        String orderId = OrderIdGenerator.generateOrderId(bizType,createReqVO.getBizId());
        deposit.setOrderId(orderId);

        // 计算内容哈希
        String contentHash = HashUtils.sha256(createReqVO.getContent());
        deposit.setContentHash(contentHash);

        // 加密存储内容
        String encryptedContent = depositEncryptService.encrypt(createReqVO.getContent());
        deposit.setDepositContent(encryptedContent);

        // 设置初始状态
        deposit.setDepositStatus(DepositStatusEnum.PENDING.getCode());
        deposit.setVerifyStatus(VerifyStatusEnum.NOT_VERIFIED.getCode());
        deposit.setDepositTime(LocalDateTime.now());

        // 保存记录
        depositRecordMapper.insert(deposit);

        log.info("创建存证记录成功，ID: {}, OrderID: {}", deposit.getId(), orderId);
        return deposit.getId();
    }

    /**
     * 根据交易Hash查询存证记录
     * @param hash
     *
     * @return DepositRecordDO
     */
    @Override
    public DepositRecordDO queryByChain(String hash){
        return depositRecordMapper.selectByHash(hash);
    }

    @Override
    public String executeDeposit(Long id) {
        String hash = null;
        // 1. 查询记录
        DepositRecordDO record = depositRecordMapper.selectById(id);
        if (record == null) {
            log.error("存证记录不存在，ID: {}", id);
        }

        // 2. 更新状态为处理中
        assert record != null;
        record.setDepositStatus(DepositStatusEnum.PROCESSING.getCode());
        depositRecordMapper.updateById(record);

        // 3. 调用蚂蚁链存证
        String content = depositEncryptService.decrypt(record.getDepositContent());// 存证内容
        String orderId = record.getOrderId();
        log.info("开始异步存证。链id:{}, 账户名:{}, 租户id:{}, kmsKeyId:{}, orderId: {}, 存证内容:{}", restClientProperties.getBizid(),restClientProperties.getAccount(),
                restClientProperties.getTenantid(), restClientProperties.getKmsId(), orderId, content);
        try {
            CallRestBizParam callRestBizParam = CallRestBizParam.builder()
                    .method(Method.DEPOSIT)
                    //业务方的唯一性请求标识，用于重试去重。该参数有唯一性校验，当请求参数发生变化或接口发生变化时，需确保每次传入的值唯一，否则会引起调用失败。
                    .orderId(orderId)
                    //链id
                    .bizid(restClientProperties.getBizid())
                    //账户名
                    .account(restClientProperties.getAccount())
                    //租户id
                    .tenantid(restClientProperties.getTenantid())
                    //创建账户时使用的mykmsKeyId
                    .mykmsKeyId(restClientProperties.getKmsId())
                    //存证内容
                    .content(content)
                    //最多允许消耗Gas,针对开放联盟链，请设置，且需要足够合约执行消耗，否则会失败；非开放联盟链，设置为0
                    //gas参数根据交易复杂度进行调整。越复杂需要越多，当前5W能满足，如果存证内容需改变，请相应修改gas参数
                    // .gas(1000000L)
                    .build();
            //发起存证
            BaseResp resp = restClient.chainCallForBiz(callRestBizParam);
            hash = resp.getData();
            if (hash != null && !hash.contains("account config invalid")) {
                record.setDepositStatus(DepositStatusEnum.SUCCESS.getCode());
                log.info("[存证成功] Code:{}, hash is: {} ", resp.getCode(), hash);
            } else {
                record.setDepositStatus(DepositStatusEnum.FAILED.getCode());
                log.error("[存证失败]，请检查账户配置");
            }
            record.setChainTime(LocalDateTime.now());
            record.setTxHash(hash);
            depositRecordMapper.updateById(record);

        } catch (Exception e) {
            log.error("[存证失败] 系统异常,", e);
            throw new RuntimeException("查询交易回执失败", e);
        }
        return hash;
    }

    /**
     * 根据交易Hash查询交易内容
     *
     * @param hash
     * @return
     */
    public DepositRecordDO queryTransaction(String hash) {
        if (StringUtils.isBlank(hash)) {
            log.warn("[查询交易回执] 参数校验失败: hash为空");
            return null;
        }
        // 1. 查询记录
        DepositRecordDO record = depositRecordMapper.selectByHash(hash);
        if (record == null) {
            log.error("存证记录不存在，hash: {}", hash);
            return null;
        }
        ReplyTransaction transaction = new ReplyTransaction();
        try {
            // 1. 优先查询交易信息
            CallRestBizParam callRestBizParam = CallRestBizParam.builder()
                    // 查询交易方法标识
                    .method(Method.QUERYTRANSACTION)
                    //链id
                    .bizid(restClientProperties.getBizid())
                    // 交易Hash，16进制编码字符串
                    .hash(hash)
                    // TEE链加密密钥
                    .secretKey(null)
                    .build();

            BaseResp resp = restClient.chainCallForBiz(callRestBizParam);
            log.info("[查询交易内容] , hash is: {}, BaseResp: {}", hash, resp.toString());
            log.info("[查询交易内容] Code: {}, data is: {}, hash is: {}", resp.getCode(), resp.getData(), hash);
            // 2. 如果交易信息显示已确认，则直接返回
            // 解析返回的交易内容
            transaction = JSON.parseObject(resp.getData(), ReplyTransaction.class);

            if (resp.isSuccess() && transaction.getBlockNumber() > 0) {
                TransactionDO transactionDO = transaction.getTransactionDO();
                record.setTxSuccess(true);
                record.setBlockTime(LocalDateTimeUtil.of(transactionDO.getTimestamp()));
                record.setBlockNumber(BigInteger.valueOf(transaction.getBlockNumber()));
                record.setDepositStatus(DepositStatusEnum.SUCCESS.getCode());// 更新存证状态为成功
                depositRecordMapper.updateById(record);
                log.info("[查询交易内容成功]， 结果: {}", new String(transactionDO.getData()));
            } else {
                log.error("[查询交易内容失败] Code: {}, data is: {}, hash is: {}", resp.getCode(), resp.getData(), hash);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return record;
    }

// TODO 需要完善
    public void queryChainInfo(String hash){
        queryTransaction(hash);
        queryReceipt(hash);
    }
    /**
     * 根据交易Hash查询交易回执内容
     *
     * @param hash 交易 hash
     */
    public DepositRecordDO queryReceipt(String hash) {
        log.info("[查询交易回执] 开始查询, hash: {}", hash);
        if (StringUtils.isBlank(hash)) {
            log.warn("[查询交易回执] 参数校验失败: hash为空");
            return null;
        }
        // 1. 查询记录
        DepositRecordDO record = depositRecordMapper.selectByHash(hash);
        if (record == null) {
            log.error("存证记录不存在，hash: {}", hash);
            return null;
        }
        try {
            CallRestBizParam callRestBizParam = CallRestBizParam.builder()
                    .method(Method.QUERYRECEIPT)
                    .hash(hash.trim())
                    .bizid(restClientProperties.getBizid())
                    .secretKey(null)
                    .build();

            BaseResp result = restClient.chainCallForBiz(callRestBizParam);
            // 解析返回的交易回执
            ReceiptDecorationRespDTO receipt = JSON.parseObject(result.getData(), ReceiptDecorationRespDTO.class);
            log.info("存证结果。BaseResp:{}", result);

            record.setResultCode(Integer.valueOf(result.getCode()));
            record.setBlockNumber(receipt.getBlockNumber());
            record.setGasUsed(receipt.getGasUsed());

            record.setTxErrorMsg(receipt.getLogs().toString());
            // 将 logs 包装到 metadata Map 中，避免类型不匹配
            // record.setMetadata(receipt.getLogs() != null ? Collections.singletonMap("logs", receipt.getLogs()) : null);
            if (result.isSuccess()) {
                // record.setChainTime(LocalDateTime.now());
                // 4. 更新存证结果
                record.setDepositStatus(DepositStatusEnum.SUCCESS.getCode());
                record.setTxFinish(true);
                log.info("存证成功。{}", record);
            } else {
                record.setDepositStatus(DepositStatusEnum.FAILED.getCode());
                // 将 BaseResp 的 data 字段记录为错误信息（BaseResp 没有 getErrorMsg）
                record.setTxErrorMsg(result.getData() != null ? String.valueOf(result.getData()) : null);
                log.error("存证失败，hash: {}, Error data: {}", hash, result.getData());
            }
            depositRecordMapper.updateById(record);

        } catch (JsonProcessingException e) {
            log.error("[查询交易回执] JSON解析失败, hash: {}, 错误: {}", hash, e.getMessage());
            return null;
        } catch (Exception e) {
            log.error("[查询交易回执] 系统异常, hash: {}", hash, e);
            throw new RuntimeException("查询交易回执失败, hash: " + hash, e);
        }
        return record;
    }


}
