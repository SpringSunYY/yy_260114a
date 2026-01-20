package cn.iocoder.yudao.module.carbon.service.emissionDetail;

import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.carbon.controller.admin.emissionDetail.vo.EmissionDetailPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.emissionDetail.vo.EmissionDetailSaveReqVO;
import cn.iocoder.yudao.module.carbon.controller.open.emissionDetail.vo.OpenEmissionDetailSaveReqVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.emissionDetail.EmissionDetailDO;
import cn.iocoder.yudao.module.carbon.dal.mysql.emissionDetail.EmissionDetailMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.EMISSION_DETAIL_NOT_EXISTS;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.EMISSION_DETAIL_REPORT_DATE_ERROR;

/**
 * 碳排放明细 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class EmissionDetailServiceImpl implements EmissionDetailService {

    @Resource
    private EmissionDetailMapper emissionDetailMapper;

    @Override
    public Long createEmissionDetail(EmissionDetailSaveReqVO createReqVO) {
        // 插入
        EmissionDetailDO emissionDetail = BeanUtils.toBean(createReqVO, EmissionDetailDO.class);
        validateBase(emissionDetail);
        emissionDetailMapper.insert(emissionDetail);

        // 返回
        return emissionDetail.getId();
    }

    @Override
    public Long createEmissionDetailByOpen(OpenEmissionDetailSaveReqVO createReqVO) {
        // 插入
        EmissionDetailDO emissionDetail = BeanUtils.toBean(createReqVO, EmissionDetailDO.class);
        validateBase(emissionDetail);
        emissionDetailMapper.insert(emissionDetail);

        // 返回
        return emissionDetail.getId();
    }

    private static void validateBase(EmissionDetailDO createReqVO) {
        //基础校验
        if (ObjectUtil.isNotNull(createReqVO.getReportStartDate()) && ObjectUtil.isNotNull(createReqVO.getReportEndDate())) {
            //判断开始时间是否小于结束时间
            if (createReqVO.getReportStartDate().isAfter(createReqVO.getReportEndDate())) {
                throw exception(EMISSION_DETAIL_REPORT_DATE_ERROR);
            }
        }
    }

    @Override
    public void updateEmissionDetail(EmissionDetailSaveReqVO updateReqVO) {
        // 校验存在
        validateEmissionDetailExists(updateReqVO.getId());
        // 更新
        EmissionDetailDO updateObj = BeanUtils.toBean(updateReqVO, EmissionDetailDO.class);
        validateBase(updateObj);
        emissionDetailMapper.updateById(updateObj);
    }

    @Override
    public void deleteEmissionDetail(Long id) {
        // 校验存在
        validateEmissionDetailExists(id);
        // 删除
        emissionDetailMapper.deleteById(id);
    }

    @Override
    public void deleteEmissionDetailListByIds(List<Long> ids) {
        // 删除
        emissionDetailMapper.deleteByIds(ids);
    }


    private void validateEmissionDetailExists(Long id) {
        if (emissionDetailMapper.selectById(id) == null) {
            throw exception(EMISSION_DETAIL_NOT_EXISTS);
        }
    }

    @Override
    public EmissionDetailDO getEmissionDetail(Long id) {
        return emissionDetailMapper.selectById(id);
    }

    @Override
    public PageResult<EmissionDetailDO> getEmissionDetailPage(EmissionDetailPageReqVO pageReqVO) {
        return emissionDetailMapper.selectPage(pageReqVO);
    }

}
