package cn.iocoder.yudao.module.carbon.controller.open.equipmentEmission;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.carbon.controller.admin.equipmentEmission.vo.EquipmentEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.controller.open.equipmentEmission.vo.OpenEquipmentEmissionSaveReqVO;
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
@RequestMapping("/admin-api/carbon/open/equipment-emission")
@Validated
public class OpenEquipmentEmissionController {

    @Resource
    private EquipmentEmissionService equipmentEmissionService;

    @PostMapping("/create")
    @Operation(summary = "创建设备碳排放数据")
    @OpenApiAnnotation
    public CommonResult<Long> createEquipmentEmissionByOpen(@Valid @RequestBody OpenEquipmentEmissionSaveReqVO createReqVO) {
        return success(equipmentEmissionService.createEquipmentEmissionByOpen(createReqVO));
    }
}
