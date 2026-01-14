package cn.iocoder.yudao.module.carbon.dal.mysql.energydata;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.carbon.controller.admin.energydata.vo.CarbonEnergyDataPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.energydetail.vo.CarbonEnergyDetailPageReqVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.energydata.CarbonEnergyDataDO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.energydata.CarbonEnergyDetailDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 能源数据详情 Mapper
 *
 * @author 陈虎
 */
@Mapper
public interface CarbonEnergyDetailMapper extends BaseMapperX<CarbonEnergyDetailDO> {

    default List<CarbonEnergyDetailDO> selectListByEnergyDataId(Long energyDataId) {
        return selectList(CarbonEnergyDetailDO::getEnergyDataId, energyDataId);
    }

    default int deleteByEnergyDataId(Long energyDataId) {
        return delete(CarbonEnergyDetailDO::getEnergyDataId, energyDataId);
    }

	default int deleteByEnergyDataIds(List<Long> energyDataIds) {
	    return deleteBatch(CarbonEnergyDetailDO::getEnergyDataId, energyDataIds);
	}

    default PageResult<CarbonEnergyDetailDO> selectPage(CarbonEnergyDetailPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarbonEnergyDetailDO>()
                .eqIfPresent(CarbonEnergyDetailDO::getEnergyDataId, reqVO.getEnergyDataId())
                .eqIfPresent(CarbonEnergyDetailDO::getEnergyTypeCode, reqVO.getEnergyTypeCode())
                .likeIfPresent(CarbonEnergyDetailDO::getEnergyTypeName, reqVO.getEnergyTypeName())
                .orderByDesc(CarbonEnergyDetailDO::getId));
    }

}
