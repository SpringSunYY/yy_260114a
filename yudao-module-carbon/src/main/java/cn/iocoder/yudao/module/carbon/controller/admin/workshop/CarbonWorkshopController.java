package cn.iocoder.yudao.module.carbon.controller.admin.workshop;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.ip.core.utils.AreaUtils;
import cn.iocoder.yudao.module.carbon.controller.admin.enterprise.vo.CarbonEnterpriseRespVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.enterprise.CarbonEnterpriseDO;
import cn.iocoder.yudao.module.carbon.service.enterprise.CarbonEnterpriseService;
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

import cn.iocoder.yudao.module.carbon.controller.admin.workshop.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.workshop.CarbonWorkshopDO;
import cn.iocoder.yudao.module.carbon.service.workshop.CarbonWorkshopService;

@Tag(name = "管理后台 - 车间信息")
@RestController
@RequestMapping("/carbon/workshop")
@Validated
public class CarbonWorkshopController {

    @Resource
    private CarbonWorkshopService workshopService;
    @Resource
    private CarbonEnterpriseService enterpriseService;

    @PostMapping("/create")
    @Operation(summary = "创建车间信息")
    @PreAuthorize("@ss.hasPermission('carbon:workshop:create')")
    public CommonResult<Long> createWorkshop(@Valid @RequestBody CarbonWorkshopSaveReqVO createReqVO) {
        return success(workshopService.createWorkshop(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新车间信息")
    @PreAuthorize("@ss.hasPermission('carbon:workshop:update')")
    public CommonResult<Boolean> updateWorkshop(@Valid @RequestBody CarbonWorkshopSaveReqVO updateReqVO) {
        workshopService.updateWorkshop(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除车间信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('carbon:workshop:delete')")
    public CommonResult<Boolean> deleteWorkshop(@RequestParam("id") Long id) {
        workshopService.deleteWorkshop(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除车间信息")
                @PreAuthorize("@ss.hasPermission('carbon:workshop:delete')")
    public CommonResult<Boolean> deleteWorkshopList(@RequestParam("ids") List<Long> ids) {
        workshopService.deleteWorkshopListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得车间信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:workshop:query')")
    public CommonResult<CarbonWorkshopRespVO> getWorkshop(@RequestParam("id") Long id) {
        CarbonWorkshopDO workshop = workshopService.getWorkshop(id);
        CarbonWorkshopRespVO workshopRespVO = BeanUtils.toBean(workshop, CarbonWorkshopRespVO.class);
        workshopRespVO.setEnterpriseName(enterpriseService.getEnterprise(workshop.getEnterpriseId()).getName());
        return success(workshopRespVO);
    }

    @GetMapping("/page")
    @Operation(summary = "获得车间信息分页")
    @PreAuthorize("@ss.hasPermission('carbon:workshop:query')")
    public CommonResult<PageResult<CarbonWorkshopRespVO>> getWorkshopPage(@Valid CarbonWorkshopPageReqVO pageReqVO) {
        PageResult<CarbonWorkshopDO> pageResult = workshopService.getWorkshopPage(pageReqVO);
        return success(new PageResult<>(buildWorkshopList(pageResult.getList()), pageResult.getTotal()));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出车间信息 Excel")
    @PreAuthorize("@ss.hasPermission('carbon:workshop:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportWorkshopExcel(@Valid CarbonWorkshopPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CarbonWorkshopDO> list = workshopService.getWorkshopPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "车间信息.xls", "数据", CarbonWorkshopRespVO.class,
                buildWorkshopList(list));
    }

    private List<CarbonWorkshopRespVO> buildWorkshopList(List<CarbonWorkshopDO> list) {
        if (CollUtil.isEmpty(list)) {
            return java.util.Collections.emptyList();
        }

        // 设置地址并转换成 VO
        return BeanUtils.toBean(list, CarbonWorkshopRespVO.class, workshop -> {
            workshop.setEnterpriseName(enterpriseService.getEnterprise(workshop.getEnterpriseId()).getName());
        });
    }

}