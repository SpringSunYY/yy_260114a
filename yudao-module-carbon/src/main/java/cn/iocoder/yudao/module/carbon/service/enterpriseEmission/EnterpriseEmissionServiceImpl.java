package cn.iocoder.yudao.module.carbon.service.enterpriseEmission;

import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.carbon.controller.admin.enterpriseEmission.vo.EnterpriseEmissionPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.enterpriseEmission.vo.EnterpriseEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.controller.open.enterpriseEmission.vo.OpenEnterpriseEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.EmissionDetailDto;
import cn.iocoder.yudao.module.carbon.dal.dataobject.enterpriseEmission.EnterpriseEmissionDO;
import cn.iocoder.yudao.module.carbon.dal.mysql.enterpriseEmission.EnterpriseEmissionMapper;
import cn.iocoder.yudao.module.carbon.enums.CarbonEmissionDetailSourceTypeEnum;
import cn.iocoder.yudao.module.carbon.service.emissionDetail.EmissionDetailService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.ENTERPRISE_EMISSION_NOT_EXISTS;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.ENTERPRISE_EMISSION_REPORT_DATE_ERROR;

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

    @Resource
    private EmissionDetailService emissionDetailService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createEnterpriseEmission(EnterpriseEmissionSaveReqVO createReqVO) {
        // 插入
        EnterpriseEmissionDO enterpriseEmission = BeanUtils.toBean(createReqVO, EnterpriseEmissionDO.class);
        validateBase(enterpriseEmission);
        enterpriseEmissionMapper.insert(enterpriseEmission);
        // 更新子表
        EmissionDetailDto emissionDetailDto = initEmissionDetail(enterpriseEmission);
        emissionDetailService.createEmissionDetailList(emissionDetailDto, createReqVO.getEmissionDetails());

        // 返回
        return enterpriseEmission.getId();
    }

    private static EmissionDetailDto initEmissionDetail(EnterpriseEmissionDO enterpriseEmission) {
        EmissionDetailDto emissionDetailDto = new EmissionDetailDto();
        emissionDetailDto.setSourceType(CarbonEmissionDetailSourceTypeEnum.CARBON_EMISSION_DETAIL_SOURCE_TYPE_ENTERPRISE.getValue());
        emissionDetailDto.setSourceId(enterpriseEmission.getId());
        emissionDetailDto.setSourceCode(enterpriseEmission.getEnterpriseCode());
        emissionDetailDto.setEnterpriseId(enterpriseEmission.getEnterpriseId());
        emissionDetailDto.setEnterpriseCode(enterpriseEmission.getEnterpriseCode());
        emissionDetailDto.setReportDate(enterpriseEmission.getReportDate());
        emissionDetailDto.setReportStartDate(enterpriseEmission.getReportStartDate());
        emissionDetailDto.setReportEndDate(enterpriseEmission.getReportEndDate());
        return emissionDetailDto;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createEnterpriseEmissionByOpen(OpenEnterpriseEmissionSaveReqVO createReqVO) {
        EnterpriseEmissionDO enterpriseEmission = BeanUtils.toBean(createReqVO, EnterpriseEmissionDO.class);
        validateBase(enterpriseEmission);
        enterpriseEmissionMapper.insert(enterpriseEmission);
        // 更新子表
        EmissionDetailDto emissionDetailDto = initEmissionDetail(enterpriseEmission);
        emissionDetailService.createEmissionDetailList(emissionDetailDto, createReqVO.getEmissionDetails());

        // 返回
        return enterpriseEmission.getId();
    }

    private static void validateBase(EnterpriseEmissionDO emissionDO) {
        //基础校验
        if (ObjectUtil.isNotNull(emissionDO.getReportStartDate())
                && ObjectUtil.isNotNull(emissionDO.getReportEndDate())) {
            //判断开始时间是否小于结束时间
            if (emissionDO.getReportStartDate().isAfter(emissionDO.getReportEndDate())) {
                throw exception(ENTERPRISE_EMISSION_REPORT_DATE_ERROR);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateEnterpriseEmission(EnterpriseEmissionSaveReqVO updateReqVO) {
        // 校验存在
        validateEnterpriseEmissionExists(updateReqVO.getId());
        // 更新
        EnterpriseEmissionDO updateObj = BeanUtils.toBean(updateReqVO, EnterpriseEmissionDO.class);
        validateBase(updateObj);
        enterpriseEmissionMapper.updateById(updateObj);
        // 更新子表
        EmissionDetailDto emissionDetailDto = initEmissionDetail(updateObj);
        emissionDetailService.createEmissionDetailList(emissionDetailDto, updateReqVO.getEmissionDetails());

    }

    @Override
    public void deleteEnterpriseEmission(Long id) {
        // 校验存在
        EnterpriseEmissionDO enterpriseEmissionDO = validateEnterpriseEmissionExists(id);
        emissionDetailService.deleteEmissionDetailList(enterpriseEmissionDO.getId(), enterpriseEmissionDO.getEnterpriseCode(),
                CarbonEmissionDetailSourceTypeEnum.CARBON_EMISSION_DETAIL_SOURCE_TYPE_ENTERPRISE.getValue());
        // 删除
        enterpriseEmissionMapper.deleteById(id);
    }

    @Override
    public void deleteEnterpriseEmissionListByIds(List<Long> ids) {
        ids.forEach(id -> {
            // 校验存在
            EnterpriseEmissionDO enterpriseEmissionDO = validateEnterpriseEmissionExists(id);
            emissionDetailService.deleteEmissionDetailList(enterpriseEmissionDO.getId(), enterpriseEmissionDO.getEnterpriseCode(),
                    CarbonEmissionDetailSourceTypeEnum.CARBON_EMISSION_DETAIL_SOURCE_TYPE_ENTERPRISE.getValue());
        });
        // 删除
        enterpriseEmissionMapper.deleteByIds(ids);
    }


    private EnterpriseEmissionDO validateEnterpriseEmissionExists(Long id) {
        EnterpriseEmissionDO enterpriseEmissionDO = enterpriseEmissionMapper.selectById(id);
        if (enterpriseEmissionDO == null) {
            throw exception(ENTERPRISE_EMISSION_NOT_EXISTS);
        }
        return enterpriseEmissionDO;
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
