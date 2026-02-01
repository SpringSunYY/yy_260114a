package cn.iocoder.yudao.module.carbon.api.equipmentEmission;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.carbon.api.equipmentEmission.vo.EquipmentEmissionApiReqVO;
import cn.iocoder.yudao.module.carbon.framework.annotation.OpenApiAnnotation;
import cn.iocoder.yudao.module.carbon.service.equipmentEmission.EquipmentEmissionService;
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

@Tag(name = "外部接口 - 设备碳排放数据")
@RestController
@RequestMapping("/api/carbon/equipment-emission")
@Validated
public class EquipmentEmissionApiController {

    @Resource
    private EquipmentEmissionService equipmentEmissionService;

    @PostMapping("/create")
    @Operation(summary = "创建设备碳排放数据")
    @OpenApiAnnotation
    public CommonResult<Long> createEquipmentEmissionByOpen(@Valid @RequestBody EquipmentEmissionApiReqVO createReqVO) {
        return success(equipmentEmissionService.createEquipmentEmissionByApi(createReqVO));
    }
}
