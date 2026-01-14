package cn.iocoder.yudao.module.carbon.controller.admin.enterprise;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.collection.MapUtils;
import cn.iocoder.yudao.framework.common.util.number.NumberUtils;
import cn.iocoder.yudao.framework.ip.core.utils.AreaUtils;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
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
import java.util.stream.Stream;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSetByFlatMap;

import cn.iocoder.yudao.module.carbon.controller.admin.enterprise.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.enterprise.CarbonEnterpriseDO;
import cn.iocoder.yudao.module.carbon.service.enterprise.CarbonEnterpriseService;

@Tag(name = "管理后台 - 碳排企业信息")
@RestController
@RequestMapping("/carbon/enterprise")
@Validated
public class CarbonEnterpriseController {

    @Resource
    private CarbonEnterpriseService enterpriseService;

    @PostMapping("/create")
    @Operation(summary = "创建碳排企业信息")
    @PreAuthorize("@ss.hasPermission('carbon:enterprise:create')")
    public CommonResult<Long> createEnterprise(@Valid @RequestBody CarbonEnterpriseSaveReqVO createReqVO) {
        return success(enterpriseService.createEnterprise(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新碳排企业信息")
    @PreAuthorize("@ss.hasPermission('carbon:enterprise:update')")
    public CommonResult<Boolean> updateEnterprise(@Valid @RequestBody CarbonEnterpriseSaveReqVO updateReqVO) {
        enterpriseService.updateEnterprise(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除碳排企业信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('carbon:enterprise:delete')")
    public CommonResult<Boolean> deleteEnterprise(@RequestParam("id") Long id) {
        enterpriseService.deleteEnterprise(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除碳排企业信息")
                @PreAuthorize("@ss.hasPermission('carbon:enterprise:delete')")
    public CommonResult<Boolean> deleteEnterpriseList(@RequestParam("ids") List<Long> ids) {
        enterpriseService.deleteEnterpriseListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得碳排企业信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:enterprise:query')")
    public CommonResult<CarbonEnterpriseRespVO> getEnterprise(@RequestParam("id") Long id) {
        CarbonEnterpriseDO enterprise = enterpriseService.getEnterprise(id);
        CarbonEnterpriseRespVO respVO = BeanUtils.toBean(enterprise, CarbonEnterpriseRespVO.class);
        respVO.setAreaName(AreaUtils.format(respVO.getArea(), "/"));
        return success(respVO);
    }

    @GetMapping("/page")
    @Operation(summary = "获得碳排企业信息分页")
    @PreAuthorize("@ss.hasPermission('carbon:enterprise:query')")
    public CommonResult<PageResult<CarbonEnterpriseRespVO>> getEnterprisePage(@Valid CarbonEnterprisePageReqVO pageReqVO) {
        PageResult<CarbonEnterpriseDO> pageResult = enterpriseService.getEnterprisePage(pageReqVO);
        return success(new PageResult<>(buildEnterpriseList(pageResult.getList()), pageResult.getTotal()));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出碳排企业信息 Excel")
    @PreAuthorize("@ss.hasPermission('carbon:enterprise:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportEnterpriseExcel(@Valid CarbonEnterprisePageReqVO pageReqVO,
              HttpServletResponse response) {
        try {
            pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
            List<CarbonEnterpriseDO> list = enterpriseService.getEnterprisePage(pageReqVO).getList();
            // 导出 Excel
            ExcelUtils.write(response, "碳排企业信息.xls", "数据", CarbonEnterpriseRespVO.class,
                    buildEnterpriseList(list));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private List<CarbonEnterpriseRespVO> buildEnterpriseList(List<CarbonEnterpriseDO> list) {
        if (CollUtil.isEmpty(list)) {
            return java.util.Collections.emptyList();
        }

        // 设置地址并转换成 VO
        return BeanUtils.toBean(list, CarbonEnterpriseRespVO.class, enterpriseVO -> {
            enterpriseVO.setAreaName(AreaUtils.format(enterpriseVO.getArea(), "/"));
        });
    }

}