package cn.iocoder.yudao.module.carbon.controller.admin.emissionDetail;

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

import cn.iocoder.yudao.module.carbon.controller.admin.emissionDetail.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.emissionDetail.EmissionDetailDO;
import cn.iocoder.yudao.module.carbon.service.emissionDetail.EmissionDetailService;

@Tag(name = "管理后台 - 碳排放明细")
@RestController
@RequestMapping("/carbon/emission-detail")
@Validated
public class EmissionDetailController {

    @Resource
    private EmissionDetailService emissionDetailService;

    @PostMapping("/create")
    @Operation(summary = "创建碳排放明细")
    @PreAuthorize("@ss.hasPermission('carbon:emission-detail:create')")
    public CommonResult<Long> createEmissionDetail(@Valid @RequestBody EmissionDetailSaveReqVO createReqVO) {
        return success(emissionDetailService.createEmissionDetail(createReqVO));
    }
    @PutMapping("/update")
    @Operation(summary = "更新碳排放明细")
    @PreAuthorize("@ss.hasPermission('carbon:emission-detail:update')")
    public CommonResult<Boolean> updateEmissionDetail(@Valid @RequestBody EmissionDetailSaveReqVO updateReqVO) {
        emissionDetailService.updateEmissionDetail(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除碳排放明细")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('carbon:emission-detail:delete')")
    public CommonResult<Boolean> deleteEmissionDetail(@RequestParam("id") Long id) {
        emissionDetailService.deleteEmissionDetail(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除碳排放明细")
                @PreAuthorize("@ss.hasPermission('carbon:emission-detail:delete')")
    public CommonResult<Boolean> deleteEmissionDetailList(@RequestParam("ids") List<Long> ids) {
        emissionDetailService.deleteEmissionDetailListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得碳排放明细")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:emission-detail:query')")
    public CommonResult<EmissionDetailRespVO> getEmissionDetail(@RequestParam("id") Long id) {
        EmissionDetailDO emissionDetail = emissionDetailService.getEmissionDetail(id);
        return success(BeanUtils.toBean(emissionDetail, EmissionDetailRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得碳排放明细分页")
    @PreAuthorize("@ss.hasPermission('carbon:emission-detail:query')")
    public CommonResult<PageResult<EmissionDetailRespVO>> getEmissionDetailPage(@Valid EmissionDetailPageReqVO pageReqVO) {
        PageResult<EmissionDetailDO> pageResult = emissionDetailService.getEmissionDetailPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, EmissionDetailRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出碳排放明细 Excel")
    @PreAuthorize("@ss.hasPermission('carbon:emission-detail:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportEmissionDetailExcel(@Valid EmissionDetailPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<EmissionDetailDO> list = emissionDetailService.getEmissionDetailPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "碳排放明细.xls", "数据", EmissionDetailRespVO.class,
                        BeanUtils.toBean(list, EmissionDetailRespVO.class));
    }

}
