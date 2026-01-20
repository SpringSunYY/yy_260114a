package cn.iocoder.yudao.module.carbon.controller.open.productEmission;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.carbon.controller.open.productEmission.vo.OpenProductEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.framework.annotation.OpenApiAnnotation;
import cn.iocoder.yudao.module.carbon.service.productEmission.ProductEmissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;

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
