package cn.iocoder.yudao.module.antchain.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo.DepositCreateReqVO;
import cn.iocoder.yudao.module.antchain.service.deposit.AntchainDepositService;
import cn.iocoder.yudao.module.antchain.service.deposit.DepositFlowforkmsService;
import cn.iocoder.yudao.module.antchain.service.query.QueryChainDataFlowforkmsService;
import com.antfinancial.mychain.baas.tool.restclient.RestClient;
import com.antfinancial.mychain.baas.tool.restclient.RestClientProperties;
import com.antfinancial.mychain.baas.tool.restclient.model.ReceiptDecoration;
import com.antfinancial.mychain.baas.tool.restclient.response.ReplyTransaction;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "蚂蚁链存证管理")
@RestController
@RequestMapping("/antchain/deposit")
@Validated
@Slf4j
@RequiredArgsConstructor
public class AntchainDepositController {

    @Resource
    private AntchainDepositService antchainDepositService;

    @Resource
    private QueryChainDataFlowforkmsService queryChainDataFlowforkmsService;

    @Resource
    private DepositFlowforkmsService depositFlowforkmsService;


    @PostMapping("/create")
    @Operation(summary = "√ 创建存证")
    public CommonResult<Long> createDeposit(@Valid @RequestBody DepositCreateReqVO createReqVO) {
        return success(antchainDepositService.createDeposit(createReqVO));
    }

    /**
     * 根据交易Hash查询交易内容
     * @param hash 请求url参数中hash，表示查询交易的交易hash
     */
    @GetMapping("queryTransaction")
    @Operation(summary = "√ 根据交易Hash查询交易内容")
    @Parameter(name = "hash", description = "交易hash", required = true)
    public CommonResult<ReplyTransaction> queryTransaction(@RequestParam(name = "hash") String hash) {
        log.info("[查询交易内容] hash: {}", hash);
        return success(queryChainDataFlowforkmsService.queryTransaction(hash));
    }

    /**
     * 根根据交易Hash查询交易回执
     * @param hash 请求url参数中hash，表示查询交易回执的交易hash
     */
    @GetMapping("/queryReceipt")
    @Operation(summary = "√ 根据交易Hash查询交易回执")
    @Parameter(name = "hash", description = "交易hash", required = true)
    public CommonResult<ReceiptDecoration> queryReceipt(@RequestParam String hash) {
        log.info("[查询交易回执] hash: {}", hash);
        return success(queryChainDataFlowforkmsService.queryReceipt(hash));
    }


    /**
     * 根据订单ID查询交易
     * @param orderId 请求url参数中orderId，表示查询交易的交易订单ID
     */
    @GetMapping("/queryTransactionBiz")
    @Operation(summary = "× 根据订单ID查询交易")
    @Parameter(name = "orderId", description = "订单ID", required = true)
    public CommonResult<ReplyTransaction> queryTransactionBiz(@RequestParam String orderId) {
        log.info("[订单查询交易] orderId: {}", orderId);
        return success(queryChainDataFlowforkmsService.queryTransactionBiz(orderId));
    }


    /**
     * 根据订单ID查询交易回执
     * @param orderId 请求url参数中orderId，表示查询交易回执的交易订单ID
     */
    @GetMapping("/queryReceiptBiz")
    @Operation(summary = "×  根据订单ID查询交易回执")
    @Parameter(name = "orderId", description = "订单ID", required = true)
    public CommonResult<ReceiptDecoration> queryReceiptBiz(@RequestParam String orderId) {
        log.info("[订单查询回执] orderId: {}", orderId);
        return success(queryChainDataFlowforkmsService.queryReceiptBiz(orderId));
    }

    // ==================== 解析相关接口 ====================

    /**
     * 查询交易回执，并解析合约返回值内容
     * @param hash 请求url参数中hash，表示查询交易回执的交易hash
     */
    @GetMapping("/receiptParseOutput")
    @Operation(summary = "× 查询交易回执并解析合约返回值内容")
    @Parameter(name = "hash", description = "交易hash", required = true)
    public CommonResult<String> receiptParseOutput(@RequestParam String hash) {
        log.info("[解析合约返回值] hash: {}", hash);
        return success(queryChainDataFlowforkmsService.receiptParseOutput(hash));
    }

    /**
     * 查询交易回执，解析合约logData--WASM解析
     * @param hash 请求url参数中hash，表示查询交易回执的交易hash
     */
    @GetMapping("/receiptParseLogDataWASM")
    @Parameter(name = "hash", description = "交易hash", required = true)
    @Operation(summary = "√ 查询交易回执并解析合约logData(WASM)d")
    public CommonResult<List<Object>> receiptParseLogDataWASM(@RequestParam String hash) {
        log.info("[WASM解析logData] hash: {}", hash);
        return success(queryChainDataFlowforkmsService.receiptParseLogDataWASM(hash));
    }

    /**
     * 查询交易回执，解析合约logData--EVM解析
     * @param hash 请求url参数中hash，表示查询交易回执的交易hash
     */
//    @GetMapping("/receiptParseLogDataEVM")
//    @Parameter(name = "hash", description = "交易hash", required = true)
//    @Operation(summary = "√ 查询交易回执并解析合约logData(EVM)")
//    public CommonResult<List<Object>> receiptParseLogDataEVM(@RequestParam String hash) {
//        log.info("[EVM解析logData] hash: {}", hash);
//        return success(queryChainDataFlowforkmsService.receiptParseLogDataEVM(hash));
//    }

//    @GetMapping("/{id}")
//    @Operation(summary = "查询存证详情")
//    public CommonResult<DepositRespVO> getDeposit(@PathVariable Long id) {
//        AntchainDepositRecordDO record = depositService.getDepositRecord(id);
//        return success(BeanUtils.toBean(record, DepositRespVO.class));
//    }
//
//    @GetMapping("/page")
//    @Operation(summary = "分页查询存证记录")
//    public CommonResult<PageResult<DepositRespVO>> getDepositPage(DepositPageReqVO pageReqVO) {
//        PageResult<AntchainDepositRecordDO> pageResult = depositService.getDepositPage(pageReqVO);
//        return success(BeanUtils.toBean(pageResult, DepositRespVO.class));
//    }

//    @PostMapping("/verify")
//    @Operation(summary = "验证存证")
//    public CommonResult<Boolean> verifyDeposit(@Valid @RequestBody DepositVerifyReqVO verifyReqVO) {
//        boolean result = depositService.verifyDeposit(verifyReqVO.getId(), verifyReqVO.getOriginalContent());
//        return success(result);
//    }
//
//    @PostMapping("/sync/{id}")
//    @Operation(summary = "同步链上状态")
//    public CommonResult<Boolean> syncChainStatus(@PathVariable Long id) {
//        depositService.syncChainStatus(id);
//        return success(true);
//    }

}
