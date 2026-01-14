package cn.iocoder.yudao.module.carbon.controller.admin.productmaterial;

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

import cn.iocoder.yudao.module.carbon.controller.admin.productmaterial.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.productmaterial.CarbonProductMaterialDO;
import cn.iocoder.yudao.module.carbon.service.productmaterial.CarbonProductMaterialService;

@Tag(name = "管理后台 - 产品-物料关联")
@RestController
@RequestMapping("/carbon/product-material")
@Validated
public class CarbonProductMaterialController {

    @Resource
    private CarbonProductMaterialService productMaterialService;

    @PostMapping("/create")
    @Operation(summary = "创建产品-物料关联")
    @PreAuthorize("@ss.hasPermission('carbon:product-material:create')")
    public CommonResult<Long> createProductMaterial(@Valid @RequestBody CarbonProductMaterialSaveReqVO createReqVO) {
        return success(productMaterialService.createProductMaterial(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新产品-物料关联")
    @PreAuthorize("@ss.hasPermission('carbon:product-material:update')")
    public CommonResult<Boolean> updateProductMaterial(@Valid @RequestBody CarbonProductMaterialSaveReqVO updateReqVO) {
        productMaterialService.updateProductMaterial(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除产品-物料关联")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('carbon:product-material:delete')")
    public CommonResult<Boolean> deleteProductMaterial(@RequestParam("id") Long id) {
        productMaterialService.deleteProductMaterial(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除产品-物料关联")
                @PreAuthorize("@ss.hasPermission('carbon:product-material:delete')")
    public CommonResult<Boolean> deleteProductMaterialList(@RequestParam("ids") List<Long> ids) {
        productMaterialService.deleteProductMaterialListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得产品-物料关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:product-material:query')")
    public CommonResult<CarbonProductMaterialRespVO> getProductMaterial(@RequestParam("id") Long id) {
        CarbonProductMaterialDO productMaterial = productMaterialService.getProductMaterial(id);
        return success(BeanUtils.toBean(productMaterial, CarbonProductMaterialRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得产品-物料关联分页")
    @PreAuthorize("@ss.hasPermission('carbon:product-material:query')")
    public CommonResult<PageResult<CarbonProductMaterialRespVO>> getProductMaterialPage(@Valid CarbonProductMaterialPageReqVO pageReqVO) {
        PageResult<CarbonProductMaterialDO> pageResult = productMaterialService.getProductMaterialPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CarbonProductMaterialRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出产品-物料关联 Excel")
    @PreAuthorize("@ss.hasPermission('carbon:product-material:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductMaterialExcel(@Valid CarbonProductMaterialPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CarbonProductMaterialDO> list = productMaterialService.getProductMaterialPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "产品-物料关联.xls", "数据", CarbonProductMaterialRespVO.class,
                        BeanUtils.toBean(list, CarbonProductMaterialRespVO.class));
    }

}