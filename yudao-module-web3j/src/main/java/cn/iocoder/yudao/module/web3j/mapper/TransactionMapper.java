package cn.iocoder.yudao.module.web3j.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import cn.iocoder.yudao.module.web3j.dal.dataobject.Transaction;
import org.apache.ibatis.annotations.Mapper;

/**
 * 交易流水表(tb_transaction) Mapper
 */
@Mapper
public interface TransactionMapper extends BaseMapper<Transaction> {
}
