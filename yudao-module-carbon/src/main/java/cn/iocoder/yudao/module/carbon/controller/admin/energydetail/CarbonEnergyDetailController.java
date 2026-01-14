package cn.iocoder.yudao.module.carbon.controller.admin.energydetail;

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

import cn.iocoder.yudao.module.carbon.controller.admin.energydetail.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.energydata.CarbonEnergyDetailDO;
import cn.iocoder.yudao.module.carbon.service.energydetail.CarbonEnergyDetailService;

@Tag(name = "管理后台 - 能源数据详情")
@RestController
@RequestMapping("/carbon/energy-detail")
@Validated
public class CarbonEnergyDetailController {

    @Resource
    private CarbonEnergyDetailService energyDetailService;

    @PostMapping("/create")
    @Operation(summary = "创建能源数据详情")
    @PreAuthorize("@ss.hasPermission('carbon:energy-detail:create')")
    public CommonResult<Long> createEnergyDetail(@Valid @RequestBody CarbonEnergyDetailSaveReqVO createReqVO) {
        return success(energyDetailService.createEnergyDetail(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新能源数据详情")
    @PreAuthorize("@ss.hasPermission('carbon:energy-detail:update')")
    public CommonResult<Boolean> updateEnergyDetail(@Valid @RequestBody CarbonEnergyDetailSaveReqVO updateReqVO) {
        energyDetailService.updateEnergyDetail(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除能源数据详情")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('carbon:energy-detail:delete')")
    public CommonResult<Boolean> deleteEnergyDetail(@RequestParam("id") Long id) {
        energyDetailService.deleteEnergyDetail(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除能源数据详情")
                @PreAuthorize("@ss.hasPermission('carbon:energy-detail:delete')")
    public CommonResult<Boolean> deleteEnergyDetailList(@RequestParam("ids") List<Long> ids) {
        energyDetailService.deleteEnergyDetailListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得能源数据详情")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:energy-detail:query')")
    public CommonResult<CarbonEnergyDetailRespVO> getEnergyDetail(@RequestParam("id") Long id) {
        CarbonEnergyDetailDO energyDetail = energyDetailService.getEnergyDetail(id);
        return success(BeanUtils.toBean(energyDetail, CarbonEnergyDetailRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得能源数据详情分页")
    @PreAuthorize("@ss.hasPermission('carbon:energy-detail:query')")
    public CommonResult<PageResult<CarbonEnergyDetailRespVO>> getEnergyDetailPage(@Valid CarbonEnergyDetailPageReqVO pageReqVO) {
        PageResult<CarbonEnergyDetailDO> pageResult = energyDetailService.getEnergyDetailPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CarbonEnergyDetailRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出能源数据详情 Excel")
    @PreAuthorize("@ss.hasPermission('carbon:energy-detail:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportEnergyDetailExcel(@Valid CarbonEnergyDetailPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CarbonEnergyDetailDO> list = energyDetailService.getEnergyDetailPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "能源数据详情.xls", "数据", CarbonEnergyDetailRespVO.class,
                        BeanUtils.toBean(list, CarbonEnergyDetailRespVO.class));
    }

}