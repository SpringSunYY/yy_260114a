package cn.iocoder.yudao.module.carbon.controller.admin.emissionType;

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

import cn.iocoder.yudao.module.carbon.controller.admin.emissionType.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.emissionType.EmissionTypeDO;
import cn.iocoder.yudao.module.carbon.service.emissionType.EmissionTypeService;

@Tag(name = "管理后台 - 碳排放类型配置")
@RestController
@RequestMapping("/carbon/emission-type")
@Validated
public class EmissionTypeController {

    @Resource
    private EmissionTypeService emissionTypeService;

    @PostMapping("/create")
    @Operation(summary = "创建碳排放类型配置")
    @PreAuthorize("@ss.hasPermission('carbon:emission-type:create')")
    public CommonResult<Long> createEmissionType(@Valid @RequestBody EmissionTypeSaveReqVO createReqVO) {
        return success(emissionTypeService.createEmissionType(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新碳排放类型配置")
    @PreAuthorize("@ss.hasPermission('carbon:emission-type:update')")
    public CommonResult<Boolean> updateEmissionType(@Valid @RequestBody EmissionTypeSaveReqVO updateReqVO) {
        emissionTypeService.updateEmissionType(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除碳排放类型配置")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('carbon:emission-type:delete')")
    public CommonResult<Boolean> deleteEmissionType(@RequestParam("id") Long id) {
        emissionTypeService.deleteEmissionType(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除碳排放类型配置")
                @PreAuthorize("@ss.hasPermission('carbon:emission-type:delete')")
    public CommonResult<Boolean> deleteEmissionTypeList(@RequestParam("ids") List<Long> ids) {
        emissionTypeService.deleteEmissionTypeListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得碳排放类型配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:emission-type:query')")
    public CommonResult<EmissionTypeRespVO> getEmissionType(@RequestParam("id") Long id) {
        EmissionTypeDO emissionType = emissionTypeService.getEmissionType(id);
        return success(BeanUtils.toBean(emissionType, EmissionTypeRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得碳排放类型配置分页")
    @PreAuthorize("@ss.hasPermission('carbon:emission-type:query')")
    public CommonResult<PageResult<EmissionTypeRespVO>> getEmissionTypePage(@Valid EmissionTypePageReqVO pageReqVO) {
        PageResult<EmissionTypeDO> pageResult = emissionTypeService.getEmissionTypePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, EmissionTypeRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出碳排放类型配置 Excel")
    @PreAuthorize("@ss.hasPermission('carbon:emission-type:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportEmissionTypeExcel(@Valid EmissionTypePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<EmissionTypeDO> list = emissionTypeService.getEmissionTypePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "碳排放类型配置.xls", "数据", EmissionTypeRespVO.class,
                        BeanUtils.toBean(list, EmissionTypeRespVO.class));
    }

}