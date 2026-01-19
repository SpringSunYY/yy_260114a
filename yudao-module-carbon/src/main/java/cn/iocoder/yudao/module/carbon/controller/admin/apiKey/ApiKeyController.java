package cn.iocoder.yudao.module.carbon.controller.admin.apiKey;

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

import cn.iocoder.yudao.module.carbon.controller.admin.apiKey.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.apiKey.ApiKeyDO;
import cn.iocoder.yudao.module.carbon.service.apiKey.ApiKeyService;

@Tag(name = "管理后台 - APIKEY信息")
@RestController
@RequestMapping("/carbon/api-key")
@Validated
public class ApiKeyController {

    @Resource
    private ApiKeyService apiKeyService;

    @PostMapping("/create")
    @Operation(summary = "创建APIKEY信息")
    @PreAuthorize("@ss.hasPermission('carbon:api-key:create')")
    public CommonResult<Long> createApiKey(@Valid @RequestBody ApiKeySaveReqVO createReqVO) {
        return success(apiKeyService.createApiKey(createReqVO));
    }

    @PutMapping("/reset")
    @PreAuthorize("@ss.hasPermission('carbon:api-key:create')")
    @Operation(summary = "重置APIKEY-SK信息")
    public CommonResult<Integer> resetApiKeySK(@Valid @RequestBody ApiKeyRestSKReqVO reqVO) {
        return success(apiKeyService.resetApiKeySK(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新APIKEY信息")
    @PreAuthorize("@ss.hasPermission('carbon:api-key:update')")
    public CommonResult<Boolean> updateApiKey(@Valid @RequestBody ApiKeySaveReqVO updateReqVO) {
        apiKeyService.updateApiKey(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除APIKEY信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('carbon:api-key:delete')")
    public CommonResult<Boolean> deleteApiKey(@RequestParam("id") Long id) {
        apiKeyService.deleteApiKey(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除APIKEY信息")
                @PreAuthorize("@ss.hasPermission('carbon:api-key:delete')")
    public CommonResult<Boolean> deleteApiKeyList(@RequestParam("ids") List<Long> ids) {
        apiKeyService.deleteApiKeyListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得APIKEY信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('carbon:api-key:query')")
    public CommonResult<ApiKeyRespVO> getApiKey(@RequestParam("id") Long id) {
        ApiKeyDO apiKey = apiKeyService.getApiKey(id);
        return success(BeanUtils.toBean(apiKey, ApiKeyRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得APIKEY信息分页")
    @PreAuthorize("@ss.hasPermission('carbon:api-key:query')")
    public CommonResult<PageResult<ApiKeyRespVO>> getApiKeyPage(@Valid ApiKeyPageReqVO pageReqVO) {
        PageResult<ApiKeyDO> pageResult = apiKeyService.getApiKeyPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ApiKeyRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出APIKEY信息 Excel")
    @PreAuthorize("@ss.hasPermission('carbon:api-key:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportApiKeyExcel(@Valid ApiKeyPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ApiKeyDO> list = apiKeyService.getApiKeyPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "APIKEY信息.xls", "数据", ApiKeyRespVO.class,
                        BeanUtils.toBean(list, ApiKeyRespVO.class));
    }

}
