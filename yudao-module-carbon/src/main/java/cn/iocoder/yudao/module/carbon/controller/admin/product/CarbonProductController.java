package cn.iocoder.yudao.module.carbon.controller.admin.product;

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

import cn.iocoder.yudao.module.carbon.controller.admin.product.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.product.CarbonProductDO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.productmaterial.CarbonProductMaterialDO;
import cn.iocoder.yudao.module.carbon.service.product.CarbonProductService;

@Tag(name = "管理后台 - 产品信息")
@RestController
@RequestMapping("/carbon/product")
@Validated
public class CarbonProductController {

    @Resource
    private CarbonProductService productService;

    @PostMapping("/create")
    @Operation(summary = "创建产品信息")
    @PreAuthorize("@ss.hasPermission('carbon:product:create')")
    public CommonResult<Long> createProduct(@Valid @RequestBody CarbonProductSaveReqVO createReqVO) {
        return success(productService.createProduct(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新产品信息")
    @PreAuthorize("@ss.hasPermission('carbon:product:update')")
    public CommonResult<Boolean> updateProduct(@Valid @RequestBody CarbonProductSaveReqVO updateReqVO) {
        productService.updateProduct(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除产品信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('carbon:product:delete')")
    public CommonResult<Boolean> deleteProduct(@RequestParam("id") Long id) {
        productService.deleteProduct(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除产品信息")
                @PreAuthorize("@ss.hasPermission('carbon:product:delete')")
    public CommonResult<Boolean> deleteProductList(@RequestParam("ids") List<Long> ids) {
        productService.deleteProductListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得产品信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:product:query')")
    public CommonResult<CarbonProductRespVO> getProduct(@RequestParam("id") Long id) {
        CarbonProductDO product = productService.getProduct(id);
        return success(BeanUtils.toBean(product, CarbonProductRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得产品信息分页")
    @PreAuthorize("@ss.hasPermission('carbon:product:query')")
    public CommonResult<PageResult<CarbonProductRespVO>> getProductPage(@Valid CarbonProductPageReqVO pageReqVO) {
        PageResult<CarbonProductDO> pageResult = productService.getProductPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CarbonProductRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出产品信息 Excel")
    @PreAuthorize("@ss.hasPermission('carbon:product:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductExcel(@Valid CarbonProductPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CarbonProductDO> list = productService.getProductPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "产品信息.xls", "数据", CarbonProductRespVO.class,
                        BeanUtils.toBean(list, CarbonProductRespVO.class));
    }

    // ==================== 子表（产品-物料关联） ====================

    @GetMapping("/product-material/list-by-product-id")
    @Operation(summary = "获得产品-物料关联列表")
    @Parameter(name = "productId", description = "产品ID")
    @PreAuthorize("@ss.hasPermission('carbon:product:query')")
    public CommonResult<List<CarbonProductMaterialDO>> getProductMaterialListByProductId(@RequestParam("productId") Long productId) {
        return success(productService.getProductMaterialListByProductId(productId));
    }

}