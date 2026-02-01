/**
 * Alipay.com Inc.
 * Copyright (c) 2004-2019 All Rights Reserved.
 */
package cn.iocoder.yudao.module.antchain.service.deposit;

import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo.DepositCreateReqVO;
import cn.iocoder.yudao.module.antchain.dal.dataobject.deposit.AntchainDepositRecordDO;
import cn.iocoder.yudao.module.antchain.dal.mysql.deposit.AntchainDepositRecordMapper;
import cn.iocoder.yudao.module.antchain.enums.AntchainEnums;
import cn.iocoder.yudao.module.antchain.enums.ErrorCodeConstants;
import cn.iocoder.yudao.module.antchain.service.chain.AntchainService;
import cn.iocoder.yudao.module.antchain.service.encrypt.DepositEncryptService;
import cn.iocoder.yudao.module.antchain.util.DepositResult;
import cn.iocoder.yudao.module.antchain.util.HashUtils;
import cn.iocoder.yudao.module.antchain.util.OrderIdGenerator;
import com.alibaba.fastjson.JSON;
import com.antfinancial.mychain.baas.tool.restclient.RestClient;
import com.antfinancial.mychain.baas.tool.restclient.RestClientProperties;
import com.antfinancial.mychain.baas.tool.restclient.model.CallRestBizParam;
import com.antfinancial.mychain.baas.tool.restclient.model.Method;
import com.antfinancial.mychain.baas.tool.restclient.response.BaseResp;
import com.antfinancial.mychain.baas.tool.restclient.response.ReplyTransaction;
import com.antfinancial.mychain.baas.tool.restclient.response.TransactionDO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;


/**
 * 密钥托管模式，存证场景示例
 * 参考文档： https://antchain.antgroup.com/docs/11/428418
 */
@Service
@Validated
@Slf4j
public class AntchainDepositServiceImpl implements AntchainDepositService {

    @Autowired
    private AntchainDepositRecordMapper depositRecordMapper;

    @Autowired
    private AntchainService antchainService;

    @Autowired
    private DepositEncryptService depositEncryptService;
    @Autowired
    private RestClientProperties restClientProperties;

    @Autowired
    private RestClient restClient;

    public void test(String  hash){
        log.info("<UNK>hash<UNK>{}",hash);
        log.info("Account：{},Bizid：{},KmsId：{}",restClientProperties.getAccount(),restClientProperties.getBizid(),restClientProperties.getKmsId());


    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createDeposit(DepositCreateReqVO createReqVO) {
        // 1. 校验业务唯一性
        AntchainDepositRecordDO existing = depositRecordMapper.selectByBizId(
                createReqVO.getBizType(), createReqVO.getBizId());
        if (existing != null) {
            throw new ServiceException(ErrorCodeConstants.ANTCHAIN_DEPOSIT_EXISTS);
        }

        // 2. 创建存证记录
        AntchainDepositRecordDO record = new AntchainDepositRecordDO();
        BeanUtils.copyProperties(createReqVO, record);

        record.setAccount(restClientProperties.getAccount());
        record.setChainId(restClientProperties.getBizid());
        record.setKmsId(restClientProperties.getKmsId());
        record.setCreator("api user");
        record.setTenantId("1111");

        // 生成订单ID
        String orderId = OrderIdGenerator.generateBizNo(createReqVO.getBizType());
        record.setOrderId(orderId);

        // 计算内容哈希
        String contentHash = HashUtils.sha256(createReqVO.getContent());
        record.setContentHash(contentHash);

        // 加密存储内容
        String encryptedContent = depositEncryptService.encrypt(createReqVO.getContent());
        record.setDepositContent(encryptedContent);

        // 设置初始状态
        record.setDepositStatus(AntchainEnums.DepositStatus.PENDING.getCode());
        record.setVerifyStatus(AntchainEnums.VerifyStatus.NOT_VERIFIED.getCode());
        record.setDepositTime(LocalDateTime.now());

        // 保存记录
        depositRecordMapper.insert(record);

        // 3. 异步执行存证上链
        executeDeposit(record.getId());

        log.info("创建存证记录成功，ID: {}, OrderID: {}", record.getId(), orderId);
        return record.getId();
    }

    @Override
    public void executeDeposit(Long id) {
        try {
            // 1. 查询记录
            AntchainDepositRecordDO record = depositRecordMapper.selectById(id);
            if (record == null) {
                log.error("存证记录不存在，ID: {}", id);
                return;
            }

            // 2. 更新状态为处理中
            record.setDepositStatus(AntchainEnums.DepositStatus.PROCESSING.getCode());
            depositRecordMapper.updateById(record);

            // 3. 调用蚂蚁链存证
            String content = depositEncryptService.decrypt(record.getDepositContent());
            DepositResult result = antchainService.depositToChain(content, record.getOrderId());

            // 4. 更新存证结果
            record.setTxHash(result.getTxHash());
            record.setBlockNumber(result.getBlockNumber());
            record.setBlockTime(result.getBlockTime());
            record.setGasUsed(result.getGasUsed());
            record.setResultCode(result.getResultCode());
            record.setTxFinish(result.getTxFinish());
            record.setTxSuccess(result.getTxSuccess());
            record.setTxErrorMsg(result.getErrorMsg());
            record.setChainTime(LocalDateTime.now());

            // 根据结果更新状态
            if (result.getTxSuccess()) {
                record.setDepositStatus(AntchainEnums.DepositStatus.SUCCESS.getCode());
                log.info("存证成功，ID: {}, TxHash: {}", id, result.getTxHash());
            } else {
                record.setDepositStatus(AntchainEnums.DepositStatus.FAILED.getCode());
                log.error("存证失败，ID: {}, Error: {}", id, result.getErrorMsg());
            }

            depositRecordMapper.updateById(record);


        } catch (Exception e) {
            log.error("执行存证失败，ID: {}", id, e);
            // 更新状态为失败
            // updateDepositStatus(id, AntchainEnums.DepositStatus.FAILED.getCode(), e.getMessage());
        }
    }

    /**
     * 根据交易Hash查询交易内容
     *
     * @param hash
     * @return
     */
    public ReplyTransaction queryTransaction(String hash) {
        ReplyTransaction transaction = new ReplyTransaction();
        try {
            CallRestBizParam callRestBizParam = CallRestBizParam.builder()
                    // 查询交易方法标识
                    .method(Method.QUERYTRANSACTION)
                    // 交易Hash，16进制编码字符串
                    .hash(hash)
                    // 链ID，若未设置，使用客户端配置默认链
                    .bizid("")
                    // TEE链加密密钥
                    .secretKey(null)
                    .build();
            BaseResp resp = restClient.chainCallForBiz(callRestBizParam);
            log.info("[查询交易内容] Code: {}, data is: {}, hash is: {}", resp.getCode(), resp.getData(), hash);
            if (resp.isSuccess()) {
                // 解析返回的交易内容
                transaction = JSON.parseObject(resp.getData(), ReplyTransaction.class);
                TransactionDO transactionDO = transaction.getTransactionDO();
                log.info("[查询交易内容]， 结果: {}", new String(transactionDO.getData()));
            } else {
                log.error("[查询交易内容] Code: {}, data is: {}, hash is: {}", resp.getCode(), resp.getData(), hash);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return transaction;
    }
}