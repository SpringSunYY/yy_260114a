package cn.iocoder.yudao.module.carbon.service.deposit;

import java.util.*;
import javax.validation.*;

import cn.iocoder.yudao.module.carbon.controller.admin.deposit.vo.DepositRecordPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.deposit.vo.DepositRecordSaveReqVO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.deposit.DepositRecordDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 蚂蚁链存证记录 Service 接口
 *
 * @author 陈虎
 */
public interface DepositRecordService {

    /**
     * 创建蚂蚁链存证记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createRecord(@Valid DepositRecordSaveReqVO createReqVO);

    /**
     * 更新蚂蚁链存证记录
     *
     * @param updateReqVO 更新信息
     */
    void updateRecord(@Valid DepositRecordSaveReqVO updateReqVO);

    /**
     * 删除蚂蚁链存证记录
     *
     * @param id 编号
     */
    void deleteRecord(Long id);

    /**
    * 批量删除蚂蚁链存证记录
    *
    * @param ids 编号
    */
    void deleteRecordListByIds(List<Long> ids);

    /**
     * 获得蚂蚁链存证记录
     *
     * @param id 编号
     * @return 蚂蚁链存证记录
     */
    DepositRecordDO getRecord(Long id);

    /**
     * 获得蚂蚁链存证记录分页
     *
     * @param pageReqVO 分页查询
     * @return 蚂蚁链存证记录分页
     */
    PageResult<DepositRecordDO> getRecordPage(DepositRecordPageReqVO pageReqVO);

    /**
     * 同步链上存证状态
     *
     * @param hash 存证哈希值
     */
    void syncChainStatus(@Valid @RequestParam(name = "hash") String hash);

    /**
     * 创建存证-外部接口
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDeposit(DepositRecordSaveReqVO createReqVO);

}