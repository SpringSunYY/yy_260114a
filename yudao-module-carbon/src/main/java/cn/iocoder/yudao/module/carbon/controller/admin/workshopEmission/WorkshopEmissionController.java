package cn.iocoder.yudao.module.carbon.controller.admin.workshopEmission;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.carbon.controller.admin.workshopEmission.vo.WorkshopEmissionPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.workshopEmission.vo.WorkshopEmissionRespVO;
import cn.iocoder.yudao.module.carbon.controller.admin.workshopEmission.vo.WorkshopEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.workshopEmission.WorkshopEmissionDO;
import cn.iocoder.yudao.module.carbon.service.workshopEmission.WorkshopEmissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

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

    @PostMapping("/deposit")
    @Operation(summary = "提交车间碳排放存证")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:workshop-emission:deposit')")
    public CommonResult<Long> depositWorkshopEmission(@Valid @RequestParam("id") Long id) {
        return success(workshopEmissionService.depositWorkshopEmission(id));
    }

    @PostMapping("/batch-deposit")
    @Operation(summary = "批量提交车间碳排放存证（处理depositStatus为0的数据）")
    @PreAuthorize("@ss.hasPermission('carbon:workshop-emission:deposit')")
    public CommonResult<Integer> batchDepositWorkshopEmission() {
        return success(workshopEmissionService.batchDepositWorkshopEmission());
    }

}
