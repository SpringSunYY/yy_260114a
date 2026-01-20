package cn.iocoder.yudao.module.carbon.controller.open.productEmission;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.carbon.controller.admin.productEmission.vo.ProductEmissionPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.productEmission.vo.ProductEmissionRespVO;
import cn.iocoder.yudao.module.carbon.controller.admin.productEmission.vo.ProductEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.controller.open.productEmission.vo.OpenProductEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.productEmission.ProductEmissionDO;
import cn.iocoder.yudao.module.carbon.framework.annotation.OpenApiAnnotation;
import cn.iocoder.yudao.module.carbon.service.productEmission.ProductEmissionService;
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

@Tag(name = "管理后台 - 产品碳排放数据")
@RestController
@RequestMapping("/admin-api/carbon/open/product-emission")
@Validated
public class OpenProductEmissionController {

    @Resource
    private ProductEmissionService productEmissionService;

    @PostMapping("/create")
    @Operation(summary = "创建产品碳排放数据")
    @OpenApiAnnotation
    public CommonResult<Long> createProductEmission(@Valid @RequestBody OpenProductEmissionSaveReqVO createReqVO) {
        return success(productEmissionService.createProductEmissionByOpen(createReqVO));
    }
}
