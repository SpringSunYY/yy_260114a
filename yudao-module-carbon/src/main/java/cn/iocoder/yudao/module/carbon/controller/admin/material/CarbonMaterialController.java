package cn.iocoder.yudao.module.carbon.controller.admin.material;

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

import cn.iocoder.yudao.module.carbon.controller.admin.material.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.material.CarbonMaterialDO;
import cn.iocoder.yudao.module.carbon.service.material.CarbonMaterialService;

@Tag(name = "管理后台 - 物料基础信息")
@RestController
@RequestMapping("/carbon/material")
@Validated
public class CarbonMaterialController {

    @Resource
    private CarbonMaterialService materialService;

    @PostMapping("/create")
    @Operation(summary = "创建物料基础信息")
    @PreAuthorize("@ss.hasPermission('carbon:material:create')")
    public CommonResult<Long> createMaterial(@Valid @RequestBody CarbonMaterialSaveReqVO createReqVO) {
        return success(materialService.createMaterial(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新物料基础信息")
    @PreAuthorize("@ss.hasPermission('carbon:material:update')")
    public CommonResult<Boolean> updateMaterial(@Valid @RequestBody CarbonMaterialSaveReqVO updateReqVO) {
        materialService.updateMaterial(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除物料基础信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('carbon:material:delete')")
    public CommonResult<Boolean> deleteMaterial(@RequestParam("id") Long id) {
        materialService.deleteMaterial(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除物料基础信息")
                @PreAuthorize("@ss.hasPermission('carbon:material:delete')")
    public CommonResult<Boolean> deleteMaterialList(@RequestParam("ids") List<Long> ids) {
        materialService.deleteMaterialListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得物料基础信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:material:query')")
    public CommonResult<CarbonMaterialRespVO> getMaterial(@RequestParam("id") Long id) {
        CarbonMaterialDO material = materialService.getMaterial(id);
        return success(BeanUtils.toBean(material, CarbonMaterialRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得物料基础信息分页")
    @PreAuthorize("@ss.hasPermission('carbon:material:query')")
    public CommonResult<PageResult<CarbonMaterialRespVO>> getMaterialPage(@Valid CarbonMaterialPageReqVO pageReqVO) {
        PageResult<CarbonMaterialDO> pageResult = materialService.getMaterialPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CarbonMaterialRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出物料基础信息 Excel")
    @PreAuthorize("@ss.hasPermission('carbon:material:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMaterialExcel(@Valid CarbonMaterialPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CarbonMaterialDO> list = materialService.getMaterialPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "物料基础信息.xls", "数据", CarbonMaterialRespVO.class,
                        BeanUtils.toBean(list, CarbonMaterialRespVO.class));
    }

}