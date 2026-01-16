package cn.iocoder.yudao.module.carbon.service.enterpriseEmission;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.object.ObjectUtils;
import cn.iocoder.yudao.framework.common.util.string.StrUtils;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.carbon.controller.admin.enterpriseEmission.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.enterpriseEmission.EnterpriseEmissionDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.carbon.dal.mysql.enterpriseEmission.EnterpriseEmissionMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.*;

/**
 * 企业碳排放数据 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class EnterpriseEmissionServiceImpl implements EnterpriseEmissionService {

    @Resource
    private EnterpriseEmissionMapper enterpriseEmissionMapper;

    @Override
    public Long createEnterpriseEmission(EnterpriseEmissionSaveReqVO createReqVO) {
        validateBase(createReqVO);
        // 插入
        EnterpriseEmissionDO enterpriseEmission = BeanUtils.toBean(createReqVO, EnterpriseEmissionDO.class);
        enterpriseEmissionMapper.insert(enterpriseEmission);

        // 返回
        return enterpriseEmission.getId();
    }

    private static void validateBase(EnterpriseEmissionSaveReqVO createReqVO) {
        //基础校验
        if (ObjectUtil.isNotNull(createReqVO.getReportStartDate())&&ObjectUtil.isNotNull(createReqVO.getReportEndDate())) {
            //判断开始时间是否小于结束时间
            if (createReqVO.getReportStartDate().isAfter(createReqVO.getReportEndDate())) {
                throw exception(ENTERPRISE_EMISSION_REPORT_DATE_ERROR);
            }
        }
    }

    @Override
    public void updateEnterpriseEmission(EnterpriseEmissionSaveReqVO updateReqVO) {
        validateBase(updateReqVO);
        // 校验存在
        validateEnterpriseEmissionExists(updateReqVO.getId());
        // 更新
        EnterpriseEmissionDO updateObj = BeanUtils.toBean(updateReqVO, EnterpriseEmissionDO.class);
        enterpriseEmissionMapper.updateById(updateObj);
    }

    @Override
    public void deleteEnterpriseEmission(Long id) {
        // 校验存在
        validateEnterpriseEmissionExists(id);
        // 删除
        enterpriseEmissionMapper.deleteById(id);
    }

    @Override
        public void deleteEnterpriseEmissionListByIds(List<Long> ids) {
        // 删除
        enterpriseEmissionMapper.deleteByIds(ids);
        }


    private void validateEnterpriseEmissionExists(Long id) {
        if (enterpriseEmissionMapper.selectById(id) == null) {
            throw exception(ENTERPRISE_EMISSION_NOT_EXISTS);
        }
    }

    @Override
    public EnterpriseEmissionDO getEnterpriseEmission(Long id) {
        return enterpriseEmissionMapper.selectById(id);
    }

    @Override
    public PageResult<EnterpriseEmissionDO> getEnterpriseEmissionPage(EnterpriseEmissionPageReqVO pageReqVO) {
        return enterpriseEmissionMapper.selectPage(pageReqVO);
    }

}
