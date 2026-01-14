package cn.iocoder.yudao.module.carbon.controller.admin.energydata;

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

import cn.iocoder.yudao.module.carbon.controller.admin.energydata.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.energydata.CarbonEnergyDataDO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.energydata.CarbonEnergyDetailDO;
import cn.iocoder.yudao.module.carbon.service.energydata.CarbonEnergyDataService;

@Tag(name = "管理后台 - 能源数据")
@RestController
@RequestMapping("/carbon/energy-data")
@Validated
public class CarbonEnergyDataController {

    @Resource
    private CarbonEnergyDataService energyDataService;

    @PostMapping("/create")
    @Operation(summary = "创建能源数据")
    @PreAuthorize("@ss.hasPermission('carbon:energy-data:create')")
    public CommonResult<Long> createEnergyData(@Valid @RequestBody CarbonEnergyDataSaveReqVO createReqVO) {
        return success(energyDataService.createEnergyData(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新能源数据")
    @PreAuthorize("@ss.hasPermission('carbon:energy-data:update')")
    public CommonResult<Boolean> updateEnergyData(@Valid @RequestBody CarbonEnergyDataSaveReqVO updateReqVO) {
        energyDataService.updateEnergyData(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除能源数据")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('carbon:energy-data:delete')")
    public CommonResult<Boolean> deleteEnergyData(@RequestParam("id") Long id) {
        energyDataService.deleteEnergyData(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除能源数据")
                @PreAuthorize("@ss.hasPermission('carbon:energy-data:delete')")
    public CommonResult<Boolean> deleteEnergyDataList(@RequestParam("ids") List<Long> ids) {
        energyDataService.deleteEnergyDataListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得能源数据")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:energy-data:query')")
    public CommonResult<CarbonEnergyDataRespVO> getEnergyData(@RequestParam("id") Long id) {
        CarbonEnergyDataDO energyData = energyDataService.getEnergyData(id);
        return success(BeanUtils.toBean(energyData, CarbonEnergyDataRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得能源数据分页")
    @PreAuthorize("@ss.hasPermission('carbon:energy-data:query')")
    public CommonResult<PageResult<CarbonEnergyDataRespVO>> getEnergyDataPage(@Valid CarbonEnergyDataPageReqVO pageReqVO) {
        PageResult<CarbonEnergyDataDO> pageResult = energyDataService.getEnergyDataPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CarbonEnergyDataRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出能源数据 Excel")
    @PreAuthorize("@ss.hasPermission('carbon:energy-data:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportEnergyDataExcel(@Valid CarbonEnergyDataPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CarbonEnergyDataDO> list = energyDataService.getEnergyDataPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "能源数据.xls", "数据", CarbonEnergyDataRespVO.class,
                        BeanUtils.toBean(list, CarbonEnergyDataRespVO.class));
    }

    // ==================== 子表（能源数据详情） ====================

    @GetMapping("/energy-detail/list-by-energy-data-id")
    @Operation(summary = "获得能源数据详情列表")
    @Parameter(name = "energyDataId", description = "能源数据主表ID")
    @PreAuthorize("@ss.hasPermission('carbon:energy-data:query')")
    public CommonResult<List<CarbonEnergyDetailDO>> getEnergyDetailListByEnergyDataId(@RequestParam("energyDataId") Long energyDataId) {
        return success(energyDataService.getEnergyDetailListByEnergyDataId(energyDataId));
    }

}