package cn.iocoder.yudao.module.carbon.dal.mysql.account;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.carbon.dal.dataobject.account.CarbonAccountDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.carbon.controller.admin.account.vo.*;

/**
 * 碳排账户配置 Mapper
 *
 * @author 陈虎
 */
@Mapper
public interface CarbonAccountMapper extends BaseMapperX<CarbonAccountDO> {

    default PageResult<CarbonAccountDO> selectPage(CarbonAccountPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarbonAccountDO>()
                .likeIfPresent(CarbonAccountDO::getAccountName, reqVO.getAccountName())
                .eqIfPresent(CarbonAccountDO::getChainId, reqVO.getChainId())
                .eqIfPresent(CarbonAccountDO::getKmsId, reqVO.getKmsId())
                .eqIfPresent(CarbonAccountDO::getAccessId, reqVO.getAccessId())
                .eqIfPresent(CarbonAccountDO::getAccessKeyPath, reqVO.getAccessKeyPath())
                .eqIfPresent(CarbonAccountDO::getRestUrl, reqVO.getRestUrl())
                .eqIfPresent(CarbonAccountDO::getStatus, reqVO.getStatus())
                .eqIfPresent(CarbonAccountDO::getDefaultGas, reqVO.getDefaultGas())
                .eqIfPresent(CarbonAccountDO::getConfigType, reqVO.getConfigType())
                .eqIfPresent(CarbonAccountDO::getDescription, reqVO.getDescription())
                .eqIfPresent(CarbonAccountDO::getMetadata, reqVO.getMetadata())
                .betweenIfPresent(CarbonAccountDO::getLastUseTime, reqVO.getLastUseTime())
                .eqIfPresent(CarbonAccountDO::getTotalDepositCount, reqVO.getTotalDepositCount())
                .eqIfPresent(CarbonAccountDO::getSuccessDepositCount, reqVO.getSuccessDepositCount())
                .betweenIfPresent(CarbonAccountDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonAccountDO::getId));
    }

}