package cn.iocoder.yudao.module.carbon.controller.admin.enterpriseEmission;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.validation.constraints.*;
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

import cn.iocoder.yudao.module.carbon.controller.admin.enterpriseEmission.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.enterpriseEmission.EnterpriseEmissionDO;
import cn.iocoder.yudao.module.carbon.service.enterpriseEmission.EnterpriseEmissionService;

@Tag(name = "管理后台 - 企业碳排放数据")
@RestController
@RequestMapping("/carbon/enterprise-emission")
@Validated
public class EnterpriseEmissionController {

    @Resource
    private EnterpriseEmissionService enterpriseEmissionService;

    @PostMapping("/create")
    @Operation(summary = "创建企业碳排放数据")
    @PreAuthorize("@ss.hasPermission('carbon:enterprise-emission:create')")
    public CommonResult<Long> createEnterpriseEmission(@Valid @RequestBody EnterpriseEmissionSaveReqVO createReqVO) {
        return success(enterpriseEmissionService.createEnterpriseEmission(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新企业碳排放数据")
    @PreAuthorize("@ss.hasPermission('carbon:enterprise-emission:update')")
    public CommonResult<Boolean> updateEnterpriseEmission(@Valid @RequestBody EnterpriseEmissionSaveReqVO updateReqVO) {
        enterpriseEmissionService.updateEnterpriseEmission(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除企业碳排放数据")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('carbon:enterprise-emission:delete')")
    public CommonResult<Boolean> deleteEnterpriseEmission(@RequestParam("id") Long id) {
        enterpriseEmissionService.deleteEnterpriseEmission(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除企业碳排放数据")
                @PreAuthorize("@ss.hasPermission('carbon:enterprise-emission:delete')")
    public CommonResult<Boolean> deleteEnterpriseEmissionList(@RequestParam("ids") List<Long> ids) {
        enterpriseEmissionService.deleteEnterpriseEmissionListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得企业碳排放数据")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:enterprise-emission:query')")
    public CommonResult<EnterpriseEmissionRespVO> getEnterpriseEmission(@RequestParam("id") Long id) {
        EnterpriseEmissionDO enterpriseEmission = enterpriseEmissionService.getEnterpriseEmission(id);
        return success(BeanUtils.toBean(enterpriseEmission, EnterpriseEmissionRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得企业碳排放数据分页")
    @PreAuthorize("@ss.hasPermission('carbon:enterprise-emission:query')")
    public CommonResult<PageResult<EnterpriseEmissionRespVO>> getEnterpriseEmissionPage(@Valid EnterpriseEmissionPageReqVO pageReqVO) {
        PageResult<EnterpriseEmissionDO> pageResult = enterpriseEmissionService.getEnterpriseEmissionPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, EnterpriseEmissionRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出企业碳排放数据 Excel")
    @PreAuthorize("@ss.hasPermission('carbon:enterprise-emission:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportEnterpriseEmissionExcel(@Valid EnterpriseEmissionPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<EnterpriseEmissionDO> list = enterpriseEmissionService.getEnterpriseEmissionPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "企业碳排放数据.xls", "数据", EnterpriseEmissionRespVO.class,
                        BeanUtils.toBean(list, EnterpriseEmissionRespVO.class));
    }

    @PostMapping("/deposit")
    @Operation(summary = "提交企业碳排放存证")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:enterprise-emission:deposit')")
    public CommonResult<Long> depositEnterpriseEmission(@Valid @RequestParam("id") Long id) {
        return success(enterpriseEmissionService.depositEnterpriseEmission(id));
    }

    @PostMapping("/batch-deposit")
    @Operation(summary = "批量提交企业碳排放存证（处理depositStatus为0的数据）")
    @PreAuthorize("@ss.hasPermission('carbon:enterprise-emission:deposit')")
    public CommonResult<Integer> batchDepositEnterpriseEmission() {
        return success(enterpriseEmissionService.batchDepositEnterpriseEmission());
    }

}