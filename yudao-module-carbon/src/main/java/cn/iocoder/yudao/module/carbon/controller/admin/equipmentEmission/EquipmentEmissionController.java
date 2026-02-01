package cn.iocoder.yudao.module.carbon.controller.admin.equipmentEmission;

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

import cn.iocoder.yudao.module.carbon.controller.admin.equipmentEmission.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.equipmentEmission.EquipmentEmissionDO;
import cn.iocoder.yudao.module.carbon.service.equipmentEmission.EquipmentEmissionService;

@Tag(name = "管理后台 - 设备碳排放数据")
@RestController
@RequestMapping("/carbon/equipment-emission")
@Validated
public class EquipmentEmissionController {

    @Resource
    private EquipmentEmissionService equipmentEmissionService;

    @PostMapping("/create")
    @Operation(summary = "创建设备碳排放数据")
    @PreAuthorize("@ss.hasPermission('carbon:equipment-emission:create')")
    public CommonResult<Long> createEquipmentEmission(@Valid @RequestBody EquipmentEmissionSaveReqVO createReqVO) {
        return success(equipmentEmissionService.createEquipmentEmission(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新设备碳排放数据")
    @PreAuthorize("@ss.hasPermission('carbon:equipment-emission:update')")
    public CommonResult<Boolean> updateEquipmentEmission(@Valid @RequestBody EquipmentEmissionSaveReqVO updateReqVO) {
        equipmentEmissionService.updateEquipmentEmission(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除设备碳排放数据")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('carbon:equipment-emission:delete')")
    public CommonResult<Boolean> deleteEquipmentEmission(@RequestParam("id") Long id) {
        equipmentEmissionService.deleteEquipmentEmission(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除设备碳排放数据")
                @PreAuthorize("@ss.hasPermission('carbon:equipment-emission:delete')")
    public CommonResult<Boolean> deleteEquipmentEmissionList(@RequestParam("ids") List<Long> ids) {
        equipmentEmissionService.deleteEquipmentEmissionListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得设备碳排放数据")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:equipment-emission:query')")
    public CommonResult<EquipmentEmissionRespVO> getEquipmentEmission(@RequestParam("id") Long id) {
        EquipmentEmissionDO equipmentEmission = equipmentEmissionService.getEquipmentEmission(id);
        return success(BeanUtils.toBean(equipmentEmission, EquipmentEmissionRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得设备碳排放数据分页")
    @PreAuthorize("@ss.hasPermission('carbon:equipment-emission:query')")
    public CommonResult<PageResult<EquipmentEmissionRespVO>> getEquipmentEmissionPage(@Valid EquipmentEmissionPageReqVO pageReqVO) {
        PageResult<EquipmentEmissionDO> pageResult = equipmentEmissionService.getEquipmentEmissionPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, EquipmentEmissionRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出设备碳排放数据 Excel")
    @PreAuthorize("@ss.hasPermission('carbon:equipment-emission:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportEquipmentEmissionExcel(@Valid EquipmentEmissionPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<EquipmentEmissionDO> list = equipmentEmissionService.getEquipmentEmissionPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "设备碳排放数据.xls", "数据", EquipmentEmissionRespVO.class,
                        BeanUtils.toBean(list, EquipmentEmissionRespVO.class));
    }

    @PostMapping("/deposit")
    @Operation(summary = "提交设备碳排放存证")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:equipment-emission:deposit')")
    public CommonResult<Long> depositEquipmentEmission(@Valid @RequestParam("id") Long id) {
        return success(equipmentEmissionService.depositEquipmentEmission(id));
    }

    @PostMapping("/batch-deposit")
    @Operation(summary = "批量提交设备碳排放存证（处理depositStatus为0的数据）")
    @PreAuthorize("@ss.hasPermission('carbon:equipment-emission:deposit')")
    public CommonResult<Integer> batchDepositEquipmentEmission() {
        return success(equipmentEmissionService.batchDepositEquipmentEmission());
    }

}