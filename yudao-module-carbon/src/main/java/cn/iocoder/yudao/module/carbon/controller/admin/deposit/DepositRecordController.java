package cn.iocoder.yudao.module.carbon.controller.admin.deposit;

import cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo.DepositCreateReqVO;
import cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo.DepositRespVO;
import cn.iocoder.yudao.module.antchain.service.chain.ChainService;
import cn.iocoder.yudao.module.antchain.service.deposit.AntchainDepositService;
import cn.iocoder.yudao.module.antchain.service.query.QueryChainDataFlowforkmsService;
import cn.iocoder.yudao.module.carbon.controller.admin.deposit.vo.DepositRecordPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.deposit.vo.DepositRecordRespVO;
import cn.iocoder.yudao.module.carbon.controller.admin.deposit.vo.DepositRecordSaveReqVO;
import cn.iocoder.yudao.module.carbon.service.deposit.DepositRecordService;
import com.antfinancial.mychain.baas.tool.restclient.model.ReceiptDecoration;
import com.antfinancial.mychain.baas.tool.restclient.response.ReplyTransaction;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.validation.*;
import javax.servlet.http.*;
import java.util.*;
import java.io.IOException;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.carbon.dal.dataobject.deposit.DepositRecordDO;

@Tag(name = "管理后台 - 存证记录")
@RestController
@RequestMapping("/deposit/record")
@Validated
public class DepositRecordController {

    @Resource
    private DepositRecordService depositRecordService;

    @Resource
    private QueryChainDataFlowforkmsService queryChainDataFlowforkmsService;

    @Resource
    private  AntchainDepositService antchainDepositService;

    @Resource
    private ChainService chainService;

    @PostMapping("/create")
    @Operation(summary = "创建存证记录")
    @PreAuthorize("@ss.hasPermission('deposit:record:create')")
    public CommonResult<Long> createRecord(@Valid @RequestBody DepositRecordSaveReqVO createReqVO) {
        return success(depositRecordService.createRecord(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新存证记录")
    @PreAuthorize("@ss.hasPermission('deposit:record:update')")
    public CommonResult<Boolean> updateRecord(@Valid @RequestBody DepositRecordSaveReqVO updateReqVO) {
        depositRecordService.updateRecord(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除存证记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('deposit:record:delete')")
    public CommonResult<Boolean> deleteRecord(@RequestParam("id") Long id) {
        depositRecordService.deleteRecord(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除存证记录")
                @PreAuthorize("@ss.hasPermission('deposit:record:delete')")
    public CommonResult<Boolean> deleteRecordList(@RequestParam("ids") List<Long> ids) {
        depositRecordService.deleteRecordListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得存证记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('deposit:record:query')")
    public CommonResult<DepositRecordRespVO> getRecord(@RequestParam("id") Long id) {
        DepositRecordDO record = depositRecordService.getRecord(id);
        return success(BeanUtils.toBean(record, DepositRecordRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得存证记录分页")
    @PreAuthorize("@ss.hasPermission('deposit:record:query')")
    public CommonResult<PageResult<DepositRecordRespVO>> getRecordPage(@Valid DepositRecordPageReqVO pageReqVO) {
        PageResult<DepositRecordDO> pageResult = depositRecordService.getRecordPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DepositRecordRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出存证记录 Excel")
    @PreAuthorize("@ss.hasPermission('deposit:record:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportRecordExcel(@Valid DepositRecordPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DepositRecordDO> list = depositRecordService.getRecordPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "存证记录.xls", "数据", DepositRecordRespVO.class,
                        BeanUtils.toBean(list, DepositRecordRespVO.class));
    }


    @PostMapping("/upper-chain")
    @Operation(summary = "存证数据上链")
    @PreAuthorize("@ss.hasPermission('deposit:record:query')")
    public CommonResult<String> upperChain(@Valid @RequestParam("id") Long id) {
        String hash = chainService.executeDeposit(id);
        return success(hash);
    }

    @PostMapping("/query-chain")
    @Operation(summary = "存证数据上链")
    @PreAuthorize("@ss.hasPermission('deposit:record:query')")
    public CommonResult<Boolean> queryChain(@Valid String hash) {
        chainService.queryChainInfo(hash);
        return success(true);
    }

    @PostMapping("/query-transaction")
    @Operation(summary = "存证数据上链")
    @PreAuthorize("@ss.hasPermission('deposit:record:query')")
    public CommonResult<DepositRecordRespVO> queryTransaction(@Valid String hash) {
        DepositRecordDO record = chainService.queryTransaction(hash);
        return success(BeanUtils.toBean(record, DepositRecordRespVO.class));
    }


    // 这是最新的接口20260119
    @PostMapping("/query-receipt")
    @Operation(summary = "查询上链交易回执20260119")
    public CommonResult<DepositRecordRespVO> queryReceipt(@Valid String hash) {
        DepositRecordDO record = chainService.queryReceipt(hash);
        return success(BeanUtils.toBean(record, DepositRecordRespVO.class));
    }

}