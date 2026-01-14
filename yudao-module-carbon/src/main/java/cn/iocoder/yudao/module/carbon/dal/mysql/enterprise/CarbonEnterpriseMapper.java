package cn.iocoder.yudao.module.carbon.dal.mysql.enterprise;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.carbon.dal.dataobject.enterprise.CarbonEnterpriseDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.carbon.controller.admin.enterprise.vo.*;

/**
 * 碳排企业信息 Mapper
 *
 * @author 陈虎
 */
@Mapper
public interface CarbonEnterpriseMapper extends BaseMapperX<CarbonEnterpriseDO> {

    default PageResult<CarbonEnterpriseDO> selectPage(CarbonEnterprisePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarbonEnterpriseDO>()
                .eqIfPresent(CarbonEnterpriseDO::getCode, reqVO.getCode())
                .likeIfPresent(CarbonEnterpriseDO::getName, reqVO.getName())
                .eqIfPresent(CarbonEnterpriseDO::getIndustryCode, reqVO.getIndustryCode())
                .eqIfPresent(CarbonEnterpriseDO::getArea, reqVO.getArea())
                .eqIfPresent(CarbonEnterpriseDO::getAddress, reqVO.getAddress())
                .eqIfPresent(CarbonEnterpriseDO::getContactPerson, reqVO.getContactPerson())
                .eqIfPresent(CarbonEnterpriseDO::getContactPhone, reqVO.getContactPhone())
                .eqIfPresent(CarbonEnterpriseDO::getEmail, reqVO.getEmail())
                .eqIfPresent(CarbonEnterpriseDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(CarbonEnterpriseDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonEnterpriseDO::getId));
    }

}