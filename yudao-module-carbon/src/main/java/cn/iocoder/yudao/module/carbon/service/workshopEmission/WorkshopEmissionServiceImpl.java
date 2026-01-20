package cn.iocoder.yudao.module.carbon.service.workshopEmission;

import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.carbon.controller.admin.workshopEmission.vo.WorkshopEmissionPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.workshopEmission.vo.WorkshopEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.controller.open.workshopEmission.vo.OpenWorkshopEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.workshopEmission.WorkshopEmissionDO;
import cn.iocoder.yudao.module.carbon.dal.mysql.workshopEmission.WorkshopEmissionMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.*;

/**
 * 车间碳排放汇总 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class WorkshopEmissionServiceImpl implements WorkshopEmissionService {

    @Resource
    private WorkshopEmissionMapper workshopEmissionMapper;

    @Override
    public Long createWorkshopEmission(WorkshopEmissionSaveReqVO createReqVO) {

        // 插入
        WorkshopEmissionDO workshopEmission = BeanUtils.toBean(createReqVO, WorkshopEmissionDO.class);
        validateBase(workshopEmission);
        workshopEmissionMapper.insert(workshopEmission);

        // 返回
        return workshopEmission.getId();
    }

    @Override
    public Long createWorkshopEmissionByOpen(OpenWorkshopEmissionSaveReqVO createReqVO) {
                // 插入
        WorkshopEmissionDO workshopEmission = BeanUtils.toBean(createReqVO, WorkshopEmissionDO.class);
        validateBase(workshopEmission);
        workshopEmissionMapper.insert(workshopEmission);
        // 返回
        return workshopEmission.getId();
    }

    private static void validateBase(WorkshopEmissionDO emissionDO) {
        //基础校验
        if (ObjectUtil.isNotNull(emissionDO.getReportStartDate()) && ObjectUtil.isNotNull(emissionDO.getReportEndDate())) {
            //判断开始时间是否小于结束时间
            if (emissionDO.getReportStartDate().isAfter(emissionDO.getReportEndDate())) {
                throw exception(WORKSHOP_EMISSION_REPORT_DATE_ERROR);
            }
        }
    }

    @Override
    public void updateWorkshopEmission(WorkshopEmissionSaveReqVO updateReqVO) {
        // 校验存在
        validateWorkshopEmissionExists(updateReqVO.getId());
        // 更新
        WorkshopEmissionDO updateObj = BeanUtils.toBean(updateReqVO, WorkshopEmissionDO.class);
        validateBase(updateObj);
        workshopEmissionMapper.updateById(updateObj);
    }

    @Override
    public void deleteWorkshopEmission(Long id) {
        // 校验存在
        validateWorkshopEmissionExists(id);
        // 删除
        workshopEmissionMapper.deleteById(id);
    }

    @Override
    public void deleteWorkshopEmissionListByIds(List<Long> ids) {
        // 删除
        workshopEmissionMapper.deleteByIds(ids);
    }


    private void validateWorkshopEmissionExists(Long id) {
        if (workshopEmissionMapper.selectById(id) == null) {
            throw exception(WORKSHOP_EMISSION_NOT_EXISTS);
        }
    }

    @Override
    public WorkshopEmissionDO getWorkshopEmission(Long id) {
        return workshopEmissionMapper.selectById(id);
    }

    @Override
    public PageResult<WorkshopEmissionDO> getWorkshopEmissionPage(WorkshopEmissionPageReqVO pageReqVO) {
        return workshopEmissionMapper.selectPage(pageReqVO);
    }

}
