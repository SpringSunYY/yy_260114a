package cn.iocoder.yudao.module.carbon.service.account;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.carbon.controller.admin.account.vo.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.account.CarbonAccountDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.carbon.dal.mysql.account.CarbonAccountMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.*;

/**
 * 碳排账户配置 Service 实现类
 *
 * @author 陈虎
 */
@Service
@Validated
public class CarbonAccountServiceImpl implements CarbonAccountService {

    @Resource
    private CarbonAccountMapper accountMapper;

    @Override
    public Long createAccount(CarbonAccountSaveReqVO createReqVO) {
        // 插入
        CarbonAccountDO account = BeanUtils.toBean(createReqVO, CarbonAccountDO.class);
        accountMapper.insert(account);

        // 返回
        return account.getId();
    }

    @Override
    public void updateAccount(CarbonAccountSaveReqVO updateReqVO) {
        // 校验存在
        validateAccountExists(updateReqVO.getId());
        // 更新
        CarbonAccountDO updateObj = BeanUtils.toBean(updateReqVO, CarbonAccountDO.class);
        accountMapper.updateById(updateObj);
    }

    @Override
    public void deleteAccount(Long id) {
        // 校验存在
        validateAccountExists(id);
        // 删除
        accountMapper.deleteById(id);
    }

    @Override
        public void deleteAccountListByIds(List<Long> ids) {
        // 删除
        accountMapper.deleteByIds(ids);
        }


    private void validateAccountExists(Long id) {
        if (accountMapper.selectById(id) == null) {
            throw exception(ACCOUNT_NOT_EXISTS);
        }
    }

    @Override
    public CarbonAccountDO getAccount(Long id) {
        return accountMapper.selectById(id);
    }

    @Override
    public PageResult<CarbonAccountDO> getAccountPage(CarbonAccountPageReqVO pageReqVO) {
        return accountMapper.selectPage(pageReqVO);
    }

}