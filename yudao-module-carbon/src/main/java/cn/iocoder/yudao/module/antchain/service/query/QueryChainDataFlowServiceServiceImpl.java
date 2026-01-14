package cn.iocoder.yudao.module.antchain.service.query;

import cn.iocoder.yudao.module.antchain.util.BaseUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.mychain.sdk.domain.spv.BlockHeaderInfo;
import com.alipay.mychain.sdk.message.spv.QueryBlockHeaderInfosResponse;
import com.alipay.mychain.sdk.rlp.Rlp;
import com.alipay.mychain.sdk.rlp.RlpList;
import com.antfinancial.mychain.baas.tool.restclient.RestClient;
import com.antfinancial.mychain.baas.tool.restclient.RestClientProperties;
import com.antfinancial.mychain.baas.tool.restclient.model.CallRestParam;
import com.antfinancial.mychain.baas.tool.restclient.model.Method;
import com.antfinancial.mychain.baas.tool.restclient.model.ReceiptDecoration;
import com.antfinancial.mychain.baas.tool.restclient.response.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

/**
 * 密钥非托管模式，查询链相关数据接口示例
 * 参考文档： https://antchain.antgroup.com/docs/11/428417
 */
@Service
@Validated
@Slf4j
public class QueryChainDataFlowServiceServiceImpl implements QueryChainDataFlowService {

    @Autowired
    private RestClient restClient;

    @Autowired
    private RestClientProperties restClientProperties;

    /**
     * 非托管模式-根据交易Hash查询交易内容
     */
    public void queryTransaction(String hash) throws Exception {
        if (StringUtils.isBlank(hash)) {
            log.info("[查询交易内容] error, cause by hash is null!");
            return;
        }

        Thread.sleep(500);
        CallRestParam param = CallRestParam.builder()
                // 查询交易回执方法标识
                .method(Method.QUERYTRANSACTION)
                // 交易Hash，16进制编码字符串
                .hash(hash)
                // 链ID，若未设置: 使用客户端配置默认链
                .bizid("")
                .build();

        BaseResp resp = restClient.chainCall(param);
        log.info("[查询交易内容] Code: {}, data is: {}, hash is: {}", resp.getCode(), resp.getData(), hash);
        if (resp.isSuccess()) {
            // 解析返回的交易内容
            ReplyTransaction transaction = JSON.parseObject(resp.getData(), ReplyTransaction.class);
            TransactionDO transactionDO = transaction.getTransactionDO();
            String data = new String(transactionDO.getData());
            log.info("[查询交易内容] 链上数据: {}", data);
        }
    }

    /**
     * 非托管模式-根据交易Hash查询交易回执内容
     */
    public ReceiptDecoration queryTransactionReceipt(String hash) throws Exception {
        if (StringUtils.isBlank(hash)) {
            log.error("[查询交易回执] error, cause by hash is null!");
            return null;
        }
        CallRestParam param = CallRestParam.builder()
                // 查询交易回执方法标识
                .method(Method.QUERYRECEIPT)
                // 交易Hash，16进制编码字符串
                .hash(hash)
                // 链ID，若未设置: 使用客户端配置默认链
                .bizid(restClientProperties.getBizid())
                .build();

        BaseResp resp = restClient.chainCall(param);
        log.info("[查询交易回执] Code: {}, data is: {}, hash is: {}", resp.getCode(), resp.getData(), hash);
        if (resp.isSuccess()) {
            // 解析返回的交易回执
            ReceiptDecoration receipt = JSON.parseObject(resp.getData(), ReceiptDecoration.class);
            return receipt;
        }
        return null;
    }

    /**
     * 非托管模式-（重试）同步查询交易回执
     */
    public void multipleQueryReceipt(String hash) throws Exception {
        if (StringUtils.isBlank(hash)) {
            System.out.println("[（重试）同步查询交易回执] error, cause by hash is null!");
            return;
        }
        BaseResp resp = restClient.multipleQueryReceipt(
                //链ID
                restClientProperties.getBizid(),
                //交易hash
                hash);
        System.out.println("[同步查询交易回执（重试）] Code: " + resp.getCode() + ", data is: " + resp.getData() + ", hash is: " + hash);
        if (resp.isSuccess()) {
            // 交易回执信息
            ReceiptDecoration receipt = JSON.parseObject(resp.getData(), ReceiptDecoration.class);
        }
    }

    /**
     * 非托管模式-查询最新区块头信息
     */
    public String queryLastBlock() throws Exception {
        CallRestParam param = CallRestParam.builder()
                // 查询最近区块方法名称，固定值
                .method(Method.QUERYLASTBLOCK)
                // 链ID，若未设置: 使用客户端配置默认链
                .bizid(restClientProperties.getBizid())
                .build();
        BaseResp resp = restClient.chainCall(param);
        System.out.println("[查询最新区块头] Code: " + resp.getCode() + ", data is: " + resp.getData());
        if (resp.isSuccess()) {
            // 解析返回结果
            ReplyBlock replyBlock = JSON.parseObject(resp.getData(), ReplyBlock.class);
            BlockHeader header = replyBlock.getBlock().getBlockHeader();
            System.out.println("[查询最新区块头] 区块高度: " + header.getNumber() + ", 哈希: " + header.getHash());
            return header.getHash();
        }
        return null;
    }

    /**
     * 非托管模式-查询指定区块头信息
     */
    public void queryBlockHead(Long blockNumber) throws Exception {
        if (blockNumber == null){
            blockNumber = BaseUtils.QUERY_BLOCK_NUMBER;
        }
        CallRestParam param = CallRestParam.builder()
                // 查询最近区块头方法名称，固定值
                .method(Method.QUERYBLOCK)
                // 查询的区块高度
                .requestStr(String.valueOf(blockNumber))
                // 链ID，若未设置: 使用客户端配置默认链
                .bizid(restClientProperties.getBizid())
                .build();
        BaseResp resp = restClient.chainCall(param);
        System.out.println("[查询指定区块头] Code: " + resp.getCode() + ", data is: " + resp.getData() + ", blockNumber is: " + blockNumber);
        if (resp.isSuccess()) {
            // 解析返回结果
            ReplyBlock replyBlock = JSON.parseObject(resp.getData(), ReplyBlock.class);
            BlockHeader header = replyBlock.getBlock().getBlockHeader();
            System.out.println("[查询指定区块头] 区块高度: " + header.getNumber() + ", 哈希: " + header.getHash());
        }
    }

    /**
     * 非托管模式-查询指定区块内容
     */
    public void queryBlockBody(Long blockNumber) throws Exception {
        if (blockNumber == null){
            blockNumber = BaseUtils.QUERY_BLOCK_NUMBER;
        }
        CallRestParam param = CallRestParam.builder()
                // 查询最近区块内容方法名称，固定值
                .method(Method.QUERYBLOCKBODY)
                // 查询的区块高度
                .requestStr(String.valueOf(blockNumber))
                // 如果查询配置文件中指定默认链外的其他链, 设置对应的`bizid`
                .bizid(restClientProperties.getBizid())
                .build();
        BaseResp resp = restClient.chainCall(param);
        System.out.println("[查询指定区块内容] Code: " + resp.getCode() + ", data is: " + resp.getData() + ", blockNumber is: " + blockNumber);
        if (resp.isSuccess()) {
            // 解析返回结果
            JSONObject jsonObject = JSONObject.parseObject(resp.getData());
            com.alipay.mychain.sdk.domain.block.Block block = new com.alipay.mychain.sdk.domain.block.Block();
            block.fromJson(jsonObject);
            com.alipay.mychain.sdk.domain.block.BlockHeader header = block.getBlockHeader();
            System.out.println("[查询指定区块内容] 区块高度: " + header.getNumber() + ", 哈希: " + header.getHash());
        }
    }

    /**
     * 通过交易Hash查询链上数据(文档api不存在)
     */
    public void queryTransactionFromBlockchain(String hash) throws Exception {
        if (StringUtils.isBlank(hash)) {
            System.out.println("queryTransactionFromBlockchain error, cause by hash is null!");
            return;
        }

        Thread.sleep(500);
        BaseResp result = restClient.chainCall(hash, null, Method.QUERYTRANSACTIONFROMBLOCKCHAIN);
        JSONObject jsonObject = JSONObject.parseObject(result.getData());

        String data = new String(org.bouncycastle.util.encoders.Base64.decode((String) jsonObject.getJSONObject("transactionV10").get("data")));
        System.out.println("[queryTransactionFromBlockchain-查询数据] " + data);
    }

    /**
     * 非托管模式-查询区块块头信息列表
     */
    public void queryBlockHeaderInfos(Long blockNumber, String hash, String maxAmount, String reverse) throws Exception {
        if (StringUtils.isBlank(hash)) {
            System.out.println("[查询区块块头信息列表] error, cause by hash is null!");
            return;
        }
        if (blockNumber == null){
            blockNumber = BaseUtils.QUERY_BLOCK_NUMBER;
        }
        if (StringUtils.isBlank(maxAmount)){
            maxAmount = BaseUtils.MAX_AMOUNT;
        }
        if (StringUtils.isBlank(reverse)){
            reverse = BaseUtils.REVERSE;
        }

        Thread.sleep(500);
        String requestStr = restClient.createQUeryBlockHeaderInfosRequestStr(
                // （起始）区块高度
                String.valueOf(blockNumber),
                // （起始）区块Hash
                hash,
                // 最多获取区块数
                maxAmount,
                //  获取方向, 0: 正向，1: 反向
                reverse);

        CallRestParam param = CallRestParam.builder()
                // 查询方法名
                .method(Method.QUERYBLOCKHEADERINFOSRAW)
                // 如果查询配置文件中指定默认链外的其他链, 设置对应的`bizid`
                .bizid("")
                // 区块查询参数
                .requestStr(requestStr)
                .build();

        BaseResp resp = restClient.chainCall(param);
        System.out.println("[查询区块块头信息列表] Code: " + resp.getCode() + ", data is: " + resp.getData() + ", blockNumber is: " + blockNumber + ", hash is: " + hash + ", maxAmount is: " + maxAmount + ", reverse is: " + reverse);
        if (resp.isSuccess()) {
            // 解析返回的区块头列表信息
            byte[] content = Base64.decodeBase64(resp.getData());
            RlpList rlpList = Rlp.decode2(content);
            QueryBlockHeaderInfosResponse response = new QueryBlockHeaderInfosResponse();
            response.fromRlp(rlpList);
            List<BlockHeaderInfo> blockHeaderInfoList = response.getBlockHeaderInfoList();
            System.out.println("[查询区块块头信息列表] 解析列表:" + blockHeaderInfoList);
        }
    }
}
