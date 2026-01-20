package cn.iocoder.yudao.module.carbon.controller.open.emissionDetail;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.carbon.controller.open.emissionDetail.vo.OpenEmissionDetailSaveReqVO;
import cn.iocoder.yudao.module.carbon.framework.annotation.OpenApiAnnotation;
import cn.iocoder.yudao.module.carbon.service.emissionDetail.EmissionDetailService;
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

@Tag(name = "外部接口 - 碳排放明细")
@RestController
@RequestMapping("/admin-api/carbon/open/emission-detail")
@Validated
public class OpenEmissionDetailController {

    @Resource
    private EmissionDetailService emissionDetailService;

    @PostMapping("/create")
    @Operation(summary = "创建碳排放明细")
    @OpenApiAnnotation
    public CommonResult<Long> createEmissionDetail(@Valid @RequestBody OpenEmissionDetailSaveReqVO createReqVO) {
        return success(emissionDetailService.createEmissionDetailByOpen(createReqVO));
    }

}
