package cn.iocoder.yudao.module.carbon.service.deposit;

import cn.iocoder.yudao.module.antchain.service.query.QueryChainDataFlowforkmsService;
import cn.iocoder.yudao.module.carbon.controller.admin.deposit.vo.DepositRecordPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.deposit.vo.DepositRecordSaveReqVO;
import com.antfinancial.mychain.baas.tool.restclient.response.ReplyTransaction;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import javax.validation.Valid;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.*;

import cn.iocoder.yudao.module.carbon.dal.dataobject.deposit.DepositRecordDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.carbon.dal.mysql.deposit.DepositRecordMapper;
import org.springframework.web.bind.annotation.RequestParam;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.DEPOSIT_RECORD_NOT_EXISTS;


/**
 * 蚂蚁链存证记录 Service 实现类
 *
 * @author 陈虎
 */
@Service
@Validated
public class DepositRecordServiceImpl implements DepositRecordService {

    @Resource
    private DepositRecordMapper recordMapper;

    @Resource
    private QueryChainDataFlowforkmsService queryChainDataFlowforkmsService;

    @Override
    public Long createRecord(DepositRecordSaveReqVO createReqVO) {
        // 插入
        DepositRecordDO record = BeanUtils.toBean(createReqVO, DepositRecordDO.class);
        recordMapper.insert(record);
        // 返回
        return record.getId();
    }

    @Override
    public void updateRecord(DepositRecordSaveReqVO updateReqVO) {
        // 校验存在
        validateRecordExists(updateReqVO.getId());
        // 更新
        DepositRecordDO updateObj = BeanUtils.toBean(updateReqVO, DepositRecordDO.class);
        recordMapper.updateById(updateObj);
    }

    @Override
    public void deleteRecord(Long id) {
        // 校验存在
        validateRecordExists(id);
        // 删除
        recordMapper.deleteById(id);
    }

    @Override
        public void deleteRecordListByIds(List<Long> ids) {
        // 删除
        recordMapper.deleteByIds(ids);
        }


    private void validateRecordExists(Long id) {
        if (recordMapper.selectById(id) == null) {
            throw exception(DEPOSIT_RECORD_NOT_EXISTS);
        }
    }

    @Override
    public PageResult<DepositRecordDO> getRecordPage(DepositRecordPageReqVO pageReqVO) {
        return recordMapper.selectPage(pageReqVO);
    }


    @Override
    public DepositRecordDO getRecord(Long id) {
        return recordMapper.selectById(id);
    }

    @Override
    @Transactional
    public void syncChainStatus(@Valid @RequestParam(name = "hash") String hash){
        recordMapper.selectByHash(hash);
        ReplyTransaction transaction = queryChainDataFlowforkmsService.queryTransaction(hash);
        queryChainDataFlowforkmsService.queryTransaction(hash);
    }

    @Override
    public Long createDeposit(DepositRecordSaveReqVO createReqVO) {
        // 插入
        DepositRecordDO record = BeanUtils.toBean(createReqVO, DepositRecordDO.class);
        recordMapper.insert(record);

        // 返回
        return record.getId();
    }

}