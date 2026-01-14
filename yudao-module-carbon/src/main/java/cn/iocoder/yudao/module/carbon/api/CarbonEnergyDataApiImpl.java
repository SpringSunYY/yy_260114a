package cn.iocoder.yudao.module.carbon.api;

import cn.iocoder.yudao.framework.common.enums.RpcConstants;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.carbon.controller.admin.energydata.vo.CarbonEnergyDataPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.energydata.vo.CarbonEnergyDataRespVO;
import cn.iocoder.yudao.module.carbon.core.biz.CarbonEnergyDataCommonApi;
import cn.iocoder.yudao.module.carbon.core.biz.dto.CarbonEnergyDataPahPageReqDTO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.CarbonEnergyDataReqDTO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.CarbonEnergyDataRespDTO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.energydata.CarbonEnergyDataDO;
import cn.iocoder.yudao.module.carbon.service.energydata.CarbonEnergyDataService;
import org.springframework.context.annotation.Primary;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * 能源数据信息 API 实现类
 *
 * @author 陈虎
 */
@RestController
@Validated
@Primary
public class CarbonEnergyDataApiImpl implements CarbonEnergyDataCommonApi {

    @Resource
    private CarbonEnergyDataService energyDataService;

    @Override
    @GetMapping("/energy/get")
    @PermitAll
    public
    CommonResult<CarbonEnergyDataRespDTO> getEnergyData(Long id){
        CarbonEnergyDataDO energyData = energyDataService.getEnergyData(id);
        return success(BeanUtils.toBean(energyData, CarbonEnergyDataRespDTO.class));
    }
    @Override
    @GetMapping("/energy/getEnergyPage")
    @PermitAll
    public CommonResult<PageResult<CarbonEnergyDataRespDTO>> getEnergyDataPage(CarbonEnergyDataPahPageReqDTO dataReq) {
        CarbonEnergyDataPageReqVO pageReqVO = BeanUtils.toBean(dataReq, CarbonEnergyDataPageReqVO.class);

        PageResult<CarbonEnergyDataDO> pageResult = energyDataService.getEnergyDataPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CarbonEnergyDataRespDTO.class));
    }

}