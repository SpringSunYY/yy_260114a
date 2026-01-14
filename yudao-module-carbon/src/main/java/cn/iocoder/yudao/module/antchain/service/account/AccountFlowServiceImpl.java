package cn.iocoder.yudao.module.antchain.service.account;

import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.module.antchain.util.BaseUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import com.alipay.mychain.sdk.domain.account.Account;
import com.antfinancial.mychain.baas.tool.restclient.RestClient;
import com.antfinancial.mychain.baas.tool.restclient.RestClientProperties;
import com.antfinancial.mychain.baas.tool.restclient.model.AccountRequest;
import com.antfinancial.mychain.baas.tool.restclient.model.CallRestBizParam;
import com.antfinancial.mychain.baas.tool.restclient.model.CallRestParam;
import com.antfinancial.mychain.baas.tool.restclient.model.Method;
import com.antfinancial.mychain.baas.tool.restclient.response.BaseResp;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

/**
 * 账户管理相关示例代码。
 */
@Service
@Slf4j
@Validated
@RequiredArgsConstructor
public class AccountFlowServiceImpl implements AccountFlowService {

    @Autowired
    private RestClient restClient;

    @Autowired
    private RestClientProperties restClientProperties;

    private static final String CREATE_ACCOUNT_PREFIX = "[创建账户]";
    private static final String QUERY_ACCOUNT_PREFIX = "[查询账户]";





    /**
     * 创建KMS托管密钥的区块链账户
     *
     * @param accountName  创建新账户的账户名称，如果为空，示例会自动创建一个账户名称。
     * @param accountKmsId 创建新账户的账户kmsId，如果为空，则会自动生成一个kmsId。
     */
    @Override
    public String createKmsAccountByTenant(String accountName, String accountKmsId) {
        log.info("{} 开始创建账户, accountName: {}, accountKmsId: {}", CREATE_ACCOUNT_PREFIX, accountName, accountKmsId);
        try {
            // 参数处理
            String finalAccountName = buildAccountName(accountName);
            String finalAccountKmsId = buildAccountKmsId(accountKmsId);

            CallRestBizParam param = buildCreateAccountParam(finalAccountName, finalAccountKmsId);
            BaseResp resp = restClient.chainCallForBiz(param);

            log.info("{} 创建结果, code: {}, accountName: {}", CREATE_ACCOUNT_PREFIX, resp.getCode(), finalAccountName);

            if (resp.isSuccess()) {
                log.info("{} 创建成功, accountName: {}, accountKmsId: {}, 公钥: {}",
                        CREATE_ACCOUNT_PREFIX, finalAccountName, finalAccountKmsId, resp.getData());
                return finalAccountName;
            } else {
                log.error("{} 创建失败, code: {}, message: {}", CREATE_ACCOUNT_PREFIX, resp.getCode(), resp.getData());
                throw new ServiceException(500, "账户创建失败: " + resp.getData());
            }
        } catch (ServiceException e) {
            log.error("{} <UNK>, code: {}, message: {}", CREATE_ACCOUNT_PREFIX, e.getCode(), e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("{} 系统异常, accountName: {}", CREATE_ACCOUNT_PREFIX, accountName, e);
            throw new ServiceException(500, "账户创建系统异常");
        }
    }

    /**
     * 查询指定名称的区块链账户
     *
     * @param accountName 账户名称
     */
    @Override
    public Account queryChainAccount(String accountName) {
        log.info("{} 开始查询账户, accountName: {}", QUERY_ACCOUNT_PREFIX, accountName);

        if (StringUtils.isBlank(accountName)) {
            log.warn("{} 参数校验失败: accountName为空", QUERY_ACCOUNT_PREFIX);
            throw new ServiceException(400, "账户名称不能为空");
        }

        try {
            BaseResp resp = executeAccountQuery(accountName);
            log.info("{} 查询结果, code: {}, accountName: {}", QUERY_ACCOUNT_PREFIX, resp.getCode(), accountName);

            if (resp.isSuccess()) {
                return parseAccountInfo(resp.getData(), accountName);
            } else {
                log.warn("{} 查询失败, code: {}, message: {}", QUERY_ACCOUNT_PREFIX, resp.getCode(), resp.getData());
                return null;
            }
        } catch (Exception e) {
            log.error("{} 系统异常, accountName: {}", QUERY_ACCOUNT_PREFIX, accountName, e);
            throw new ServiceException(500, "账户查询系统异常");
        }
    }


    /**
     * 构建账户名称
     */
    private String buildAccountName(String accountName) {
        if (StringUtils.isBlank(accountName)) {
            return restClientProperties.getBizid() + System.currentTimeMillis();
        }
        return accountName;
    }

    /**
     * 构建账户KMS ID
     */
    private String buildAccountKmsId(String accountKmsId) {
        if (StringUtils.isBlank(accountKmsId)) {
            return BaseUtils.getRandomString(8) + restClientProperties.getBizid() + System.currentTimeMillis();
        }
        return accountKmsId;
    }

    /**
     * 构建创建账户参数
     */
    private CallRestBizParam buildCreateAccountParam(String accountName, String accountKmsId) {

    String orderId = BaseUtils.createOrderId();
        String bizId = restClientProperties.getBizid();
        String account= restClientProperties.getAccount();
        String kmsId = restClientProperties.getKmsId();
        log.info("构建创建账户参数: orderId: {}, bizId: {}, account: {}, kmsId: {}, accountName: {}, accountKmsId: {}", orderId, bizId, account, kmsId, accountName, accountKmsId);
        return CallRestBizParam.builder()
                .method(Method.TENANTCREATEACCUNT)
                .orderId(orderId)
                .bizid(bizId)
                .account(account)
                .mykmsKeyId(kmsId)
                .newAccountId(accountName)
                .newAccountKmsId(accountKmsId)
                .gas(2000L)
                .build();
    }

    /**
     * 执行账户查询
     */
    private BaseResp executeAccountQuery(String accountName) throws Exception {
        CallRestParam param = CallRestParam.builder()
                .method(Method.QUERYACCOUNT)
                .requestStr(JSON.toJSONString(restClient.createQueryAccountForBiz(accountName)))
                .build();
        return restClient.chainCall(param);
    }

    /**
     * 解析账户信息
     */
    private Account parseAccountInfo(String data, String accountName) {
        JSONObject jsonObject = JSONObject.parseObject(data);
        Account account = new Account();
        account.fromJson(jsonObject);

        log.info("{} 账户详情, ID: {}, 余额: {}, 状态: {}",
                QUERY_ACCOUNT_PREFIX, account.getIdentity(), account.getBalance(), account.getStatus().name());

        return account;
    }

}