package cn.iocoder.yudao.module.carbon.service.enterprise;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.carbon.controller.admin.enterprise.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.enterprise.CarbonEnterpriseDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.carbon.dal.mysql.enterprise.CarbonEnterpriseMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.*;

/**
 * 碳排企业信息 Service 实现类
 *
 * @author 陈虎
 */
@Service
@Validated
public class CarbonEnterpriseServiceImpl implements CarbonEnterpriseService {

    @Resource
    private CarbonEnterpriseMapper enterpriseMapper;

    @Override
    public Long createEnterprise(CarbonEnterpriseSaveReqVO createReqVO) {
        // 插入
        CarbonEnterpriseDO enterprise = BeanUtils.toBean(createReqVO, CarbonEnterpriseDO.class);
        enterpriseMapper.insert(enterprise);

        // 返回
        return enterprise.getId();
    }

    @Override
    public void updateEnterprise(CarbonEnterpriseSaveReqVO updateReqVO) {
        // 校验存在
        validateEnterpriseExists(updateReqVO.getId());
        // 更新
        CarbonEnterpriseDO updateObj = BeanUtils.toBean(updateReqVO, CarbonEnterpriseDO.class);
        enterpriseMapper.updateById(updateObj);
    }

    @Override
    public void deleteEnterprise(Long id) {
        // 校验存在
        validateEnterpriseExists(id);
        // 删除
        enterpriseMapper.deleteById(id);
    }

    @Override
        public void deleteEnterpriseListByIds(List<Long> ids) {
        // 删除
        enterpriseMapper.deleteByIds(ids);
        }


    private void validateEnterpriseExists(Long id) {
        if (enterpriseMapper.selectById(id) == null) {
            throw exception(ENTERPRISE_NOT_EXISTS);
        }
    }

    @Override
    public CarbonEnterpriseDO getEnterprise(Long id) {
        return enterpriseMapper.selectById(id);
    }

    @Override
    public PageResult<CarbonEnterpriseDO> getEnterprisePage(CarbonEnterprisePageReqVO pageReqVO) {
        return enterpriseMapper.selectPage(pageReqVO);
    }

}