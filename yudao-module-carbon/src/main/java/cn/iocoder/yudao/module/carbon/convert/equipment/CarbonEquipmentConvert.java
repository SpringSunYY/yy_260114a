package cn.iocoder.yudao.module.carbon.convert.equipment;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.carbon.controller.admin.equipment.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.equipment.CarbonEquipmentDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface CarbonEquipmentConvert {

    CarbonEquipmentConvert INSTANCE = Mappers.getMapper(CarbonEquipmentConvert.class);


    CarbonEquipmentRespVO convert(CarbonEquipmentDO bean);

    List<CarbonEquipmentRespVO> convertList(List<CarbonEquipmentDO> list);

    PageResult<CarbonEquipmentRespVO> convertPage(PageResult<CarbonEquipmentDO> page);


}