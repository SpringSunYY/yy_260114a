package cn.iocoder.yudao.module.carbon.core.biz;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.carbon.core.biz.dto.CarbonEnergyDataPageReqDTO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.CarbonEnergyDataRespDTO;


public interface CarbonEnergyDataCommonApi {

    CommonResult<CarbonEnergyDataRespDTO> getEnergyData(Long id);

    CommonResult<PageResult<CarbonEnergyDataRespDTO>> getEnergyDataPage(CarbonEnergyDataPageReqDTO dataReq);
}
