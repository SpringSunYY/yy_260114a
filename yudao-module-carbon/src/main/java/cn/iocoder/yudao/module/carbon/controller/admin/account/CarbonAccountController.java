package cn.iocoder.yudao.module.carbon.controller.admin.account;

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

import cn.iocoder.yudao.module.carbon.controller.admin.account.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.account.CarbonAccountDO;
import cn.iocoder.yudao.module.carbon.service.account.CarbonAccountService;

@Tag(name = "管理后台 - 碳排账户配置")
@RestController
@RequestMapping("/carbon/account")
@Validated
public class CarbonAccountController {

    @Resource
    private CarbonAccountService accountService;

    @PostMapping("/create")
    @Operation(summary = "创建碳排账户配置")
    @PreAuthorize("@ss.hasPermission('carbon:account:create')")
    public CommonResult<Long> createAccount(@Valid @RequestBody CarbonAccountSaveReqVO createReqVO) {
        return success(accountService.createAccount(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新碳排账户配置")
    @PreAuthorize("@ss.hasPermission('carbon:account:update')")
    public CommonResult<Boolean> updateAccount(@Valid @RequestBody CarbonAccountSaveReqVO updateReqVO) {
        accountService.updateAccount(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除碳排账户配置")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('carbon:account:delete')")
    public CommonResult<Boolean> deleteAccount(@RequestParam("id") Long id) {
        accountService.deleteAccount(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除碳排账户配置")
                @PreAuthorize("@ss.hasPermission('carbon:account:delete')")
    public CommonResult<Boolean> deleteAccountList(@RequestParam("ids") List<Long> ids) {
        accountService.deleteAccountListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得碳排账户配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:account:query')")
    public CommonResult<CarbonAccountRespVO> getAccount(@RequestParam("id") Long id) {
        CarbonAccountDO account = accountService.getAccount(id);
        return success(BeanUtils.toBean(account, CarbonAccountRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得碳排账户配置分页")
    @PreAuthorize("@ss.hasPermission('carbon:account:query')")
    public CommonResult<PageResult<CarbonAccountRespVO>> getAccountPage(@Valid CarbonAccountPageReqVO pageReqVO) {
        PageResult<CarbonAccountDO> pageResult = accountService.getAccountPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CarbonAccountRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出碳排账户配置 Excel")
    @PreAuthorize("@ss.hasPermission('carbon:account:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAccountExcel(@Valid CarbonAccountPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CarbonAccountDO> list = accountService.getAccountPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "碳排账户配置.xls", "数据", CarbonAccountRespVO.class,
                        BeanUtils.toBean(list, CarbonAccountRespVO.class));
    }

}