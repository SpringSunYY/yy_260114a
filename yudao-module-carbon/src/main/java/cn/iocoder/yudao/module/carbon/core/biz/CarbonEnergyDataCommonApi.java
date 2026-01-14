package cn.iocoder.yudao.module.carbon.core.biz;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.carbon.core.biz.dto.CarbonEnergyDataPahPageReqDTO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.CarbonEnergyDataReqDTO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.CarbonEnergyDataRespDTO;

/**
 * IoT 设备通用 API
 *
 * @author haohao
 */
public interface CarbonEnergyDataCommonApi {



    /**
     * 获取能源数据信息
     *
     * @param id 能源数据请求
     * @return 能源数据信息
     */
    CommonResult<CarbonEnergyDataRespDTO> getEnergyData(Long id);

    CommonResult<PageResult<CarbonEnergyDataRespDTO>> getEnergyDataPage(CarbonEnergyDataPahPageReqDTO dataReq);
}
