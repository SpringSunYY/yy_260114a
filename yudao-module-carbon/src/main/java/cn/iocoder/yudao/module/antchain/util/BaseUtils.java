package cn.iocoder.yudao.module.antchain.util;

import cn.hutool.core.lang.Assert;
import cn.iocoder.yudao.module.antchain.enums.AntchainDepositEnums;
import com.alibaba.fastjson.JSONArray;
import com.alipay.mychain.sdk.api.utils.Utils;
import com.antfinancial.mychain.rest.v2.request.ApplicationReqInfo;
import org.apache.commons.codec.binary.Base64;

import java.math.BigInteger;
import java.util.Random;
import java.util.UUID;


/**
 * CRM 流程工具类
 *
 * @author HUIHUI
 */
public class BaseUtils {


    /**
     * TEE链可设置加密，部署和调用合约需一致（同加密 or 同不加密）
     */
    public static final String SECRET_KEY = "123456";

    /**
     * 主链/子链 标示设置
     * 主链demo：0000000000000000000000000000000000000000
     * 子链demo：0000000000000001000000000000000000000000
     */
    public static final String GROUPID = "0000000000000000000000000000000000000000";

    /**
     * 默认块高
     */
    public static final Long QUERY_BLOCK_NUMBER = 100L;

    /**
     * 默认最多获取区块数
     */
    public static final String MAX_AMOUNT = "3";

    /**
     * 默认获取方向, 0: 正向，1: 反向
     */
    public static final String REVERSE = "1";

    /**
     * 默认非托管模式Solidity合约名称
     */
    public static final String SOLIDITY_CONTRACT_NAME = "solidity_contract_0001";

    /**
     * 默认托管模式Solidity合约名称
     */
    public static final String SOLIDITY_CONTRACT_NAME_KMS = "solidity_contract_kms_0001";

    /**
     * 默认非托管模式wasm合约名称
     */
    public static final String WASM_CONTRACT_NAME = "wasm_contract_0001";

    /**
     * 默认托管模式wasm合约名称
     */
    public static final String WASM_CONTRACT_NAME_KMS = "wasm_contract_kms_0001";


    /**
     * 获取随机字符串
     *
     * @param length
     * @return
     */
    public static String getRandomString(int length) {
        Random random = new Random();
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < length; i++) {
            int number = random.nextInt(3);
            int result = 0;
            switch (number) {
                case 0:
                    result = random.nextInt(26) + 'a';
                    sb.append(String.valueOf((char) result));
                    break;
                case 1:
                    result = random.nextInt(26) + 'A';
                    sb.append(String.valueOf((char) result));
                    break;
                case 2:
                    sb.append(String.valueOf(random.nextInt(10)));
                    break;
            }
        }
        return sb.toString();
    }

    /**
     * solidity合约入参设置
     *
     * @return
     */
    public static String getInputString() {
        JSONArray jsonArray = new JSONArray();
        jsonArray.add(Utils.getIdentityByName("test002"));
        jsonArray.add(BigInteger.valueOf(100));

        return jsonArray.toJSONString();
    }


    public static String createOrderId() {
        return "order_" + System.currentTimeMillis();
    }

    /**
     * 交易幂等设置信息
     *
     * @return
     */
    public static ApplicationReqInfo getReqInfo() {
        String traceId = "traceId" + System.currentTimeMillis();
        ApplicationReqInfo applicationReqInfo = ApplicationReqInfo.builder()
                .orderDesc("这是一段描述").orderId("MDCZ" + UUID.randomUUID().toString()).traceId(traceId)
                .groupId(GROUPID)
                .build();

        return applicationReqInfo;
    }

    /**
     * wasm合约入参设置
     *
     * @return
     */
    public static String getWasmInputString() {
        JSONArray jsonArray = new JSONArray();
        jsonArray.add(Base64.encodeBase64String("{\"data\":{\"code\":\"001\",\"name\":\"张三\",\"age\":\"18\"},\"umpDesc\":{\"code\":\"学号\",\"name\":\"姓名\",\"age\":\"年龄\"}}".getBytes()));
        return jsonArray.toJSONString();
    }

}
