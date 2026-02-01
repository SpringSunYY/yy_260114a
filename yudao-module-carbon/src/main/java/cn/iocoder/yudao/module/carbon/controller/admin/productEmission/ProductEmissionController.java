package cn.iocoder.yudao.module.carbon.controller.admin.productEmission;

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

import cn.iocoder.yudao.module.carbon.controller.admin.productEmission.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.productEmission.ProductEmissionDO;
import cn.iocoder.yudao.module.carbon.service.productEmission.ProductEmissionService;

@Tag(name = "管理后台 - 产品碳排放数据")
@RestController
@RequestMapping("/carbon/product-emission")
@Validated
public class ProductEmissionController {

    @Resource
    private ProductEmissionService productEmissionService;

    @PostMapping("/create")
    @Operation(summary = "创建产品碳排放数据")
    @PreAuthorize("@ss.hasPermission('carbon:product-emission:create')")
    public CommonResult<Long> createProductEmission(@Valid @RequestBody ProductEmissionSaveReqVO createReqVO) {
        return success(productEmissionService.createProductEmission(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新产品碳排放数据")
    @PreAuthorize("@ss.hasPermission('carbon:product-emission:update')")
    public CommonResult<Boolean> updateProductEmission(@Valid @RequestBody ProductEmissionSaveReqVO updateReqVO) {
        productEmissionService.updateProductEmission(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除产品碳排放数据")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('carbon:product-emission:delete')")
    public CommonResult<Boolean> deleteProductEmission(@RequestParam("id") Long id) {
        productEmissionService.deleteProductEmission(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除产品碳排放数据")
                @PreAuthorize("@ss.hasPermission('carbon:product-emission:delete')")
    public CommonResult<Boolean> deleteProductEmissionList(@RequestParam("ids") List<Long> ids) {
        productEmissionService.deleteProductEmissionListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得产品碳排放数据")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:product-emission:query')")
    public CommonResult<ProductEmissionRespVO> getProductEmission(@RequestParam("id") Long id) {
        ProductEmissionDO productEmission = productEmissionService.getProductEmission(id);
        return success(BeanUtils.toBean(productEmission, ProductEmissionRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得产品碳排放数据分页")
    @PreAuthorize("@ss.hasPermission('carbon:product-emission:query')")
    public CommonResult<PageResult<ProductEmissionRespVO>> getProductEmissionPage(@Valid ProductEmissionPageReqVO pageReqVO) {
        PageResult<ProductEmissionDO> pageResult = productEmissionService.getProductEmissionPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProductEmissionRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出产品碳排放数据 Excel")
    @PreAuthorize("@ss.hasPermission('carbon:product-emission:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductEmissionExcel(@Valid ProductEmissionPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProductEmissionDO> list = productEmissionService.getProductEmissionPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "产品碳排放数据.xls", "数据", ProductEmissionRespVO.class,
                        BeanUtils.toBean(list, ProductEmissionRespVO.class));
    }

    @PostMapping("/deposit")
    @Operation(summary = "提交产品碳排放存证")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:product-emission:deposit')")
    public CommonResult<Long> depositProductEmission(@Valid @RequestParam("id") Long id) {
        return success(productEmissionService.depositProductEmission(id));
    }

    @PostMapping("/batch-deposit")
    @Operation(summary = "批量提交产品碳排放存证（处理depositStatus为0的数据）")
    @PreAuthorize("@ss.hasPermission('carbon:product-emission:deposit')")
    public CommonResult<Integer> batchDepositProductEmission() {
        return success(productEmissionService.batchDepositProductEmission());
    }

}