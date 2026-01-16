package cn.iocoder.yudao.module.carbon.controller.admin.workshopEmission;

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

import cn.iocoder.yudao.module.carbon.controller.admin.workshopEmission.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.workshopEmission.WorkshopEmissionDO;
import cn.iocoder.yudao.module.carbon.service.workshopEmission.WorkshopEmissionService;

@Tag(name = "管理后台 - 车间碳排放汇总")
@RestController
@RequestMapping("/carbon/workshop-emission")
@Validated
public class WorkshopEmissionController {

    @Resource
    private WorkshopEmissionService workshopEmissionService;

    @PostMapping("/create")
    @Operation(summary = "创建车间碳排放汇总")
    @PreAuthorize("@ss.hasPermission('carbon:workshop-emission:create')")
    public CommonResult<Long> createWorkshopEmission(@Valid @RequestBody WorkshopEmissionSaveReqVO createReqVO) {
        return success(workshopEmissionService.createWorkshopEmission(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新车间碳排放汇总")
    @PreAuthorize("@ss.hasPermission('carbon:workshop-emission:update')")
    public CommonResult<Boolean> updateWorkshopEmission(@Valid @RequestBody WorkshopEmissionSaveReqVO updateReqVO) {
        workshopEmissionService.updateWorkshopEmission(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除车间碳排放汇总")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('carbon:workshop-emission:delete')")
    public CommonResult<Boolean> deleteWorkshopEmission(@RequestParam("id") Long id) {
        workshopEmissionService.deleteWorkshopEmission(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除车间碳排放汇总")
                @PreAuthorize("@ss.hasPermission('carbon:workshop-emission:delete')")
    public CommonResult<Boolean> deleteWorkshopEmissionList(@RequestParam("ids") List<Long> ids) {
        workshopEmissionService.deleteWorkshopEmissionListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得车间碳排放汇总")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:workshop-emission:query')")
    public CommonResult<WorkshopEmissionRespVO> getWorkshopEmission(@RequestParam("id") Long id) {
        WorkshopEmissionDO workshopEmission = workshopEmissionService.getWorkshopEmission(id);
        return success(BeanUtils.toBean(workshopEmission, WorkshopEmissionRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得车间碳排放汇总分页")
    @PreAuthorize("@ss.hasPermission('carbon:workshop-emission:query')")
    public CommonResult<PageResult<WorkshopEmissionRespVO>> getWorkshopEmissionPage(@Valid WorkshopEmissionPageReqVO pageReqVO) {
        PageResult<WorkshopEmissionDO> pageResult = workshopEmissionService.getWorkshopEmissionPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, WorkshopEmissionRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出车间碳排放汇总 Excel")
    @PreAuthorize("@ss.hasPermission('carbon:workshop-emission:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportWorkshopEmissionExcel(@Valid WorkshopEmissionPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<WorkshopEmissionDO> list = workshopEmissionService.getWorkshopEmissionPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "车间碳排放汇总.xls", "数据", WorkshopEmissionRespVO.class,
                        BeanUtils.toBean(list, WorkshopEmissionRespVO.class));
    }

}