package cn.iocoder.yudao.module.carbon.dal.mysql.apiKey;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.carbon.dal.dataobject.apiKey.ApiKeyDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.carbon.controller.admin.apiKey.vo.*;

/**
 * APIKEY信息 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface ApiKeyMapper extends BaseMapperX<ApiKeyDO> {

    default PageResult<ApiKeyDO> selectPage(ApiKeyPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ApiKeyDO>()
                .eqIfPresent(ApiKeyDO::getId, reqVO.getId())
                .likeIfPresent(ApiKeyDO::getName, reqVO.getName())
                .eqIfPresent(ApiKeyDO::getStatus, reqVO.getStatus())
                .likeIfPresent(ApiKeyDO::getCreator, reqVO.getCreator())
                .betweenIfPresent(ApiKeyDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ApiKeyDO::getId));
    }

    default ApiKeyDO selectByAccessKeyId(String accessKeyId) {
        return selectOne(ApiKeyDO::getAccessKeyId, accessKeyId);
    }

}