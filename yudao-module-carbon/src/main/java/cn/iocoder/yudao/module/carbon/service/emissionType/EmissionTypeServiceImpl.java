package cn.iocoder.yudao.module.carbon.service.emissionType;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.carbon.controller.admin.emissionType.vo.EmissionTypePageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.emissionType.vo.EmissionTypeSaveReqVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.emissionType.EmissionTypeDO;
import cn.iocoder.yudao.module.carbon.dal.mysql.emissionType.EmissionTypeMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.EMISSION_TYPE_NOT_EXISTS;

/**
 * 碳排放类型配置 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class EmissionTypeServiceImpl implements EmissionTypeService {

    @Resource
    private EmissionTypeMapper emissionTypeMapper;

    @Override
    public Long createEmissionType(EmissionTypeSaveReqVO createReqVO) {
        // 插入
        EmissionTypeDO emissionType = BeanUtils.toBean(createReqVO, EmissionTypeDO.class);
        emissionTypeMapper.insert(emissionType);

        // 返回
        return emissionType.getId();
    }

    @Override
    public void updateEmissionType(EmissionTypeSaveReqVO updateReqVO) {
        // 校验存在
        validateEmissionTypeExists(updateReqVO.getId());
        // 更新
        EmissionTypeDO updateObj = BeanUtils.toBean(updateReqVO, EmissionTypeDO.class);
        emissionTypeMapper.updateById(updateObj);
    }

    @Override
    public void deleteEmissionType(Long id) {
        // 校验存在
        validateEmissionTypeExists(id);
        // 删除
        emissionTypeMapper.deleteById(id);
    }

    @Override
    public void deleteEmissionTypeListByIds(List<Long> ids) {
        // 删除
        emissionTypeMapper.deleteByIds(ids);
    }


    private void validateEmissionTypeExists(Long id) {
        if (emissionTypeMapper.selectById(id) == null) {
            throw exception(EMISSION_TYPE_NOT_EXISTS);
        }
    }

    @Override
    public EmissionTypeDO getEmissionType(Long id) {
        return emissionTypeMapper.selectById(id);
    }

    @Override
    public PageResult<EmissionTypeDO> getEmissionTypePage(EmissionTypePageReqVO pageReqVO) {
        return emissionTypeMapper.selectPage(pageReqVO);
    }

}
