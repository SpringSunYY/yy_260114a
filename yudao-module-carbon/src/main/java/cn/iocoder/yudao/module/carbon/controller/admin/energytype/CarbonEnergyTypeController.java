package cn.iocoder.yudao.module.carbon.controller.admin.energytype;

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

import cn.iocoder.yudao.module.carbon.controller.admin.energytype.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.energytype.CarbonEnergyTypeDO;
import cn.iocoder.yudao.module.carbon.service.energytype.CarbonEnergyTypeService;

@Tag(name = "管理后台 - 能源类型字典")
@RestController
@RequestMapping("/carbon/energy-type")
@Validated
public class CarbonEnergyTypeController {

    @Resource
    private CarbonEnergyTypeService energyTypeService;

    @PostMapping("/create")
    @Operation(summary = "创建能源类型字典")
    @PreAuthorize("@ss.hasPermission('carbon:energy-type:create')")
    public CommonResult<Long> createEnergyType(@Valid @RequestBody CarbonEnergyTypeSaveReqVO createReqVO) {
        return success(energyTypeService.createEnergyType(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新能源类型字典")
    @PreAuthorize("@ss.hasPermission('carbon:energy-type:update')")
    public CommonResult<Boolean> updateEnergyType(@Valid @RequestBody CarbonEnergyTypeSaveReqVO updateReqVO) {
        energyTypeService.updateEnergyType(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除能源类型字典")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('carbon:energy-type:delete')")
    public CommonResult<Boolean> deleteEnergyType(@RequestParam("id") Long id) {
        energyTypeService.deleteEnergyType(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除能源类型字典")
                @PreAuthorize("@ss.hasPermission('carbon:energy-type:delete')")
    public CommonResult<Boolean> deleteEnergyTypeList(@RequestParam("ids") List<Long> ids) {
        energyTypeService.deleteEnergyTypeListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得能源类型字典")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:energy-type:query')")
    public CommonResult<CarbonEnergyTypeRespVO> getEnergyType(@RequestParam("id") Long id) {
        CarbonEnergyTypeDO energyType = energyTypeService.getEnergyType(id);
        return success(BeanUtils.toBean(energyType, CarbonEnergyTypeRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得能源类型字典分页")
    @PreAuthorize("@ss.hasPermission('carbon:energy-type:query')")
    public CommonResult<PageResult<CarbonEnergyTypeRespVO>> getEnergyTypePage(@Valid CarbonEnergyTypePageReqVO pageReqVO) {
        PageResult<CarbonEnergyTypeDO> pageResult = energyTypeService.getEnergyTypePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CarbonEnergyTypeRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出能源类型字典 Excel")
    @PreAuthorize("@ss.hasPermission('carbon:energy-type:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportEnergyTypeExcel(@Valid CarbonEnergyTypePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CarbonEnergyTypeDO> list = energyTypeService.getEnergyTypePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "能源类型字典.xls", "数据", CarbonEnergyTypeRespVO.class,
                        BeanUtils.toBean(list, CarbonEnergyTypeRespVO.class));
    }

}