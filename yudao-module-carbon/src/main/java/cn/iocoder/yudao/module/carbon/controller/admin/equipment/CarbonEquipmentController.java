package cn.iocoder.yudao.module.carbon.controller.admin.equipment;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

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

import cn.iocoder.yudao.module.carbon.controller.admin.equipment.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.equipment.CarbonEquipmentDO;
import cn.iocoder.yudao.module.carbon.service.equipment.CarbonEquipmentService;

@Tag(name = "管理后台 - 设备信息")
@RestController
@RequestMapping("/carbon/equipment")
@Validated
public class CarbonEquipmentController {

    @Resource
    private CarbonEquipmentService equipmentService;

    @PostMapping("/create")
    @Operation(summary = "创建设备信息")
    @PreAuthorize("@ss.hasPermission('carbon:equipment:create')")
    public CommonResult<Long> createEquipment(@Valid @RequestBody CarbonEquipmentSaveReqVO createReqVO) {
        return success(equipmentService.createEquipment(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新设备信息")
    @PreAuthorize("@ss.hasPermission('carbon:equipment:update')")
    public CommonResult<Boolean> updateEquipment(@Valid @RequestBody CarbonEquipmentSaveReqVO updateReqVO) {
        equipmentService.updateEquipment(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除设备信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('carbon:equipment:delete')")
    public CommonResult<Boolean> deleteEquipment(@RequestParam("id") Long id) {
        equipmentService.deleteEquipment(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除设备信息")
                @PreAuthorize("@ss.hasPermission('carbon:equipment:delete')")
    public CommonResult<Boolean> deleteEquipmentList(@RequestParam("ids") List<Long> ids) {
        equipmentService.deleteEquipmentListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得设备信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:equipment:query')")
    public CommonResult<CarbonEquipmentRespVO> getEquipment(@RequestParam("id") Long id) {
        CarbonEquipmentDO equipment = equipmentService.getEquipment(id);
        return success(BeanUtils.toBean(equipment, CarbonEquipmentRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得设备信息分页")
    @PreAuthorize("@ss.hasPermission('carbon:equipment:query')")
    public CommonResult<PageResult<CarbonEquipmentRespVO>> getEquipmentPage(@Valid CarbonEquipmentPageReqVO pageReqVO) {
        PageResult<CarbonEquipmentDO> pageResult = equipmentService.getEquipmentPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CarbonEquipmentRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出设备信息 Excel")
    @PreAuthorize("@ss.hasPermission('carbon:equipment:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportEquipmentExcel(@Valid CarbonEquipmentPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CarbonEquipmentDO> list = equipmentService.getEquipmentPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "设备信息.xls", "数据", CarbonEquipmentRespVO.class,
                        BeanUtils.toBean(list, CarbonEquipmentRespVO.class));
    }

    // ----------------- 链上信息 API -----------------
    @PutMapping("/updateChainInfo")
    @Operation(summary = "更新并返回设备链上信息")
    @PreAuthorize("@ss.hasPermission('carbon:equipment:update')")
    public CommonResult<Boolean> updateChainInfo(@Valid @RequestBody CarbonEquipmentChainUpdateReqVO reqVO) {
        equipmentService.updateChainInfo(reqVO);
        return success(true);
    }

    @GetMapping("/getChainInfo")
    @Operation(summary = "获取设备链上信息")
    @PreAuthorize("@ss.hasPermission('carbon:equipment:query')")
    public CommonResult<CarbonEquipmentChainInfoRespVO> getChainInfo(@RequestParam("id") Long id) {
        CarbonEquipmentChainInfoRespVO resp = equipmentService.getChainInfo(id);
        return success(resp);
    }

}