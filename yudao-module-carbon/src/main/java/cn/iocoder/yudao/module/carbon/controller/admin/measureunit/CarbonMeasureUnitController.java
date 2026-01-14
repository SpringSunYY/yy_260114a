package cn.iocoder.yudao.module.carbon.controller.admin.measureunit;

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

import cn.iocoder.yudao.module.carbon.controller.admin.measureunit.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.measureunit.CarbonMeasureUnitDO;
import cn.iocoder.yudao.module.carbon.service.measureunit.CarbonMeasureUnitService;

@Tag(name = "管理后台 - 计量单位")
@RestController
@RequestMapping("/carbon/measure-unit")
@Validated
public class CarbonMeasureUnitController {

    @Resource
    private CarbonMeasureUnitService measureUnitService;

    @PostMapping("/create")
    @Operation(summary = "创建计量单位")
    @PreAuthorize("@ss.hasPermission('carbon:measure-unit:create')")
    public CommonResult<Long> createMeasureUnit(@Valid @RequestBody CarbonMeasureUnitSaveReqVO createReqVO) {
        return success(measureUnitService.createMeasureUnit(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新计量单位")
    @PreAuthorize("@ss.hasPermission('carbon:measure-unit:update')")
    public CommonResult<Boolean> updateMeasureUnit(@Valid @RequestBody CarbonMeasureUnitSaveReqVO updateReqVO) {
        measureUnitService.updateMeasureUnit(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除计量单位")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('carbon:measure-unit:delete')")
    public CommonResult<Boolean> deleteMeasureUnit(@RequestParam("id") Long id) {
        measureUnitService.deleteMeasureUnit(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除计量单位")
                @PreAuthorize("@ss.hasPermission('carbon:measure-unit:delete')")
    public CommonResult<Boolean> deleteMeasureUnitList(@RequestParam("ids") List<Long> ids) {
        measureUnitService.deleteMeasureUnitListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得计量单位")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:measure-unit:query')")
    public CommonResult<CarbonMeasureUnitRespVO> getMeasureUnit(@RequestParam("id") Long id) {
        CarbonMeasureUnitDO measureUnit = measureUnitService.getMeasureUnit(id);
        return success(BeanUtils.toBean(measureUnit, CarbonMeasureUnitRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得计量单位分页")
    @PreAuthorize("@ss.hasPermission('carbon:measure-unit:query')")
    public CommonResult<PageResult<CarbonMeasureUnitRespVO>> getMeasureUnitPage(@Valid CarbonMeasureUnitPageReqVO pageReqVO) {
        PageResult<CarbonMeasureUnitDO> pageResult = measureUnitService.getMeasureUnitPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CarbonMeasureUnitRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出计量单位 Excel")
    @PreAuthorize("@ss.hasPermission('carbon:measure-unit:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMeasureUnitExcel(@Valid CarbonMeasureUnitPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CarbonMeasureUnitDO> list = measureUnitService.getMeasureUnitPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "计量单位.xls", "数据", CarbonMeasureUnitRespVO.class,
                        BeanUtils.toBean(list, CarbonMeasureUnitRespVO.class));
    }

}