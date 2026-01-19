package cn.iocoder.yudao.module.carbon.controller.open.enterpriseEmission;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.carbon.controller.open.enterpriseEmission.vo.OpenEnterpriseEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.framework.annotation.OpenApiAnnotation;
import cn.iocoder.yudao.module.carbon.service.enterpriseEmission.EnterpriseEmissionService;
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

/**
 * 外部企业排放信息 API
 *
 * @Project: carbon
 * @Author: YY
 * @CreateTime: 2026-01-19  16:11
 * @Version: 1.0
 */
@Tag(name = "外部接口 - 企业碳排放数据")
@RestController
@RequestMapping("/admin-api/carbon/open/enterprise-emission")
@Validated
public class OpenEnterpriseEmissionController {
    @Resource
    private EnterpriseEmissionService enterpriseEmissionService;


    @PostMapping("/create")
    @Operation(summary = "创建企业碳排放数据")
    @OpenApiAnnotation
    public CommonResult<Long> createEnterpriseEmission(@Valid @RequestBody OpenEnterpriseEmissionSaveReqVO createReqVO) {
        return success(enterpriseEmissionService.createEnterpriseEmissionByOpen(createReqVO));
    }

}
