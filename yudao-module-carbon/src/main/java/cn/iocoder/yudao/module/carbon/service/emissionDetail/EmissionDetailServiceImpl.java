package cn.iocoder.yudao.module.carbon.service.emissionDetail;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.exception.ErrorCode;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.carbon.controller.admin.emissionDetail.vo.EmissionDetailPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.emissionDetail.vo.EmissionDetailSaveReqVO;
import cn.iocoder.yudao.module.carbon.controller.open.emissionDetail.vo.OpenEmissionDetailSaveReqVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.emissionDetail.EmissionDetailDO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.emissionType.EmissionTypeDO;
import cn.iocoder.yudao.module.carbon.dal.mysql.emissionDetail.EmissionDetailMapper;
import cn.iocoder.yudao.module.carbon.dal.mysql.emissionType.EmissionTypeMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.*;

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

    @Resource
    private EmissionTypeMapper emissionTypeMapper;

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

    private void processSourceTypes(ErrorCode errorCode, Set<String> typeSources, Set<String> types) {
        if (typeSources.isEmpty()) {
            throw exception(errorCode);
        }
        if (typeSources.size() < types.size()) {
            types.removeAll(typeSources);
            if (!types.isEmpty()) {
                throw exception(errorCode, "缺少数据:{}", types.iterator().next().toString());
            }
        }
    }


    @Override
    public void createEmissionDetailList(Long sourceId, String sourceCode, String sourceType,
                                         LocalDateTime reportStartTime, LocalDateTime reportEndTime,
                                         List<EmissionDetailDO> list) {
        list.forEach(vo -> {
            vo.setSourceId(sourceId);
            vo.setSourceCode(sourceCode);
            vo.setSourceType(sourceType);
            if (ObjectUtil.isNotNull(reportEndTime)) {
                vo.setReportEndDate(reportEndTime);
            }
            if (ObjectUtil.isNotNull(reportStartTime)) {
                vo.setReportStartDate(reportStartTime);
            }
        });
        //校验type，从vo里面获取
        Set<String> types = list.stream()
                .map(EmissionDetailDO::getEmissionType)
                .collect(Collectors.toSet());
        if (!types.isEmpty()) {
            Set<String> typeIds = emissionTypeMapper
                    .selectList(new LambdaQueryWrapperX<EmissionTypeDO>()
                            .in(EmissionTypeDO::getTypeCode, types)).stream()
                    .map(EmissionTypeDO::getTypeCode)
                    .collect(Collectors.toSet());
            processSourceTypes(EMISSION_TYPE_NOT_EXISTS, typeIds, types);
        }
        emissionDetailMapper.insertOrUpdate(list);
    }

    @Override
    public void updateEmissionDetailList(Long sourceId, String sourceCode, String sourceType,
                                         LocalDateTime reportStartTime, LocalDateTime reportEndTime,
                                         List<EmissionDetailDO> list) {
        initDataAndProcess(sourceId, sourceCode, sourceType, reportStartTime, reportEndTime, list);
        List<EmissionDetailDO> oldList = emissionDetailMapper.selectList(
                new LambdaQueryWrapperX<EmissionDetailDO>()
                        .eqIfPresent(EmissionDetailDO::getSourceId, sourceId)
                        .eqIfPresent(EmissionDetailDO::getSourceCode, sourceCode)
                        .eqIfPresent(EmissionDetailDO::getSourceType, sourceType)
        );
        // 计算差异列表
        Set<Long> newIds = list.stream()
                .filter(item -> item.getId() != null)
                .map(EmissionDetailDO::getId)
                .collect(Collectors.toSet());

        Set<Long> oldIds = oldList.stream()
                .map(EmissionDetailDO::getId)
                .collect(Collectors.toSet());

        // 新增的记录 - 在新列表中存在但在旧列表中不存在
        List<EmissionDetailDO> addList = list.stream()
                .filter(item -> item.getId() == null || !oldIds.contains(item.getId()))
                .collect(Collectors.toList());

        // 删除的记录 - 在旧列表中存在但在新列表中不存在
        List<EmissionDetailDO> delList = oldList.stream()
                .filter(item -> !newIds.contains(item.getId()))
                .collect(Collectors.toList());

        // 更新的记录 - 在新旧列表中都存在
        List<EmissionDetailDO> updateList = list.stream()
                .filter(item -> item.getId() != null && oldIds.contains(item.getId()))
                .peek(item -> item.clean()) // 清理不需要更新的字段
                .collect(Collectors.toList());

        // 执行批量操作
        if (CollUtil.isNotEmpty(addList)) {
            emissionDetailMapper.insertBatch(addList);
        }
        if (CollUtil.isNotEmpty(updateList)) {
            emissionDetailMapper.updateBatch(updateList);
        }
        if (CollUtil.isNotEmpty(delList)) {
            emissionDetailMapper.deleteByIds(convertList(delList, EmissionDetailDO::getId));
        }
    }

    private void initDataAndProcess(Long sourceId, String sourceCode, String sourceType, LocalDateTime reportStartTime, LocalDateTime reportEndTime, List<EmissionDetailDO> list) {
        list.forEach(vo -> {
            vo.setSourceId(sourceId);
            vo.setSourceCode(sourceCode);
            vo.setSourceType(sourceType);
            if (ObjectUtil.isNotNull(reportEndTime)) {
                vo.setReportEndDate(reportEndTime);
            }
            if (ObjectUtil.isNotNull(reportStartTime)) {
                vo.setReportStartDate(reportStartTime);
            }
        });
        //校验type，从vo里面获取
        Set<String> types = list.stream()
                .map(EmissionDetailDO::getEmissionType)
                .collect(Collectors.toSet());
        if (!types.isEmpty()) {
            Set<String> typeIds = emissionTypeMapper
                    .selectList(new LambdaQueryWrapperX<EmissionTypeDO>()
                            .in(EmissionTypeDO::getTypeCode, types)).stream()
                    .map(EmissionTypeDO::getTypeCode)
                    .collect(Collectors.toSet());
            processSourceTypes(EMISSION_TYPE_NOT_EXISTS, typeIds, types);
        }
    }

    @Override
    public void deleteEmissionDetailList(Long sourceId, String sourceCode, String sourceType) {
        emissionDetailMapper.delete(new LambdaQueryWrapperX<EmissionDetailDO>()
                .eqIfPresent(EmissionDetailDO::getSourceId, sourceId)
                .eqIfPresent(EmissionDetailDO::getSourceCode, sourceCode)
                .eqIfPresent(EmissionDetailDO::getSourceType, sourceType)
        );
    }
}
