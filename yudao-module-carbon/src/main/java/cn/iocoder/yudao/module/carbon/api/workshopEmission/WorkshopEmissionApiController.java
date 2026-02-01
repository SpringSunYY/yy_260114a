package cn.iocoder.yudao.module.carbon.api.workshopEmission;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.carbon.api.workshopEmission.vo.WorkshopEmissionApiSaveReqVO;
import cn.iocoder.yudao.module.carbon.framework.annotation.OpenApiAnnotation;
import cn.iocoder.yudao.module.carbon.service.workshopEmission.WorkshopEmissionService;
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

@Tag(name = "外部接口 - 车间碳排放汇总")
@RestController
@RequestMapping("/api/carbon/workshop-emission")
@Validated
public class WorkshopEmissionApiController {

    @Resource
    private WorkshopEmissionService workshopEmissionService;

    @PostMapping("/create")
    @Operation(summary = "创建车间碳排放汇总")
    @OpenApiAnnotation
    public CommonResult<Long> createWorkshopEmission(@Valid @RequestBody WorkshopEmissionApiSaveReqVO createReqVO) {
        return success(workshopEmissionService.createWorkshopEmissionByApi(createReqVO));
    }
}
