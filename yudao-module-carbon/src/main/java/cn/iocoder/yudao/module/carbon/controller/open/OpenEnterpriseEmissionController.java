package cn.iocoder.yudao.module.carbon.controller.open;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.carbon.controller.admin.enterpriseEmission.vo.EnterpriseEmissionPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.enterpriseEmission.vo.EnterpriseEmissionRespVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.enterpriseEmission.EnterpriseEmissionDO;
import cn.iocoder.yudao.module.carbon.framework.annotation.OpenApiAnnotation;
import cn.iocoder.yudao.module.carbon.service.enterpriseEmission.EnterpriseEmissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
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


    @GetMapping("/page")
    @Operation(summary = "获得企业碳排放数据分页")
    @OpenApiAnnotation
    public CommonResult<PageResult<EnterpriseEmissionRespVO>> getEnterpriseEmissionPage(@Valid EnterpriseEmissionPageReqVO pageReqVO) {
        PageResult<EnterpriseEmissionDO> pageResult = enterpriseEmissionService.getEnterpriseEmissionPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, EnterpriseEmissionRespVO.class));
    }

}
