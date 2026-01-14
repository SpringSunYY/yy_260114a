package cn.iocoder.yudao.module.carbon.convert.enterprise;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.carbon.controller.admin.enterprise.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.enterprise.CarbonEnterpriseDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CarbonEnterpriseConvert {

    CarbonEnterpriseConvert INSTANCE = Mappers.getMapper(CarbonEnterpriseConvert.class);

    CarbonEnterpriseDO convert(CarbonEnterpriseCreateReqVO bean);

    CarbonEnterpriseDO convert(CarbonEnterpriseUpdateReqVO bean);

    CarbonEnterpriseRespVO convert(CarbonEnterpriseDO bean);

    List<CarbonEnterpriseRespVO> convertList(List<CarbonEnterpriseDO> list);

    PageResult<CarbonEnterpriseRespVO> convertPage(PageResult<CarbonEnterpriseDO> page);

}