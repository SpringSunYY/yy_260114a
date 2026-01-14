package cn.iocoder.yudao.module.web3j.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import cn.iocoder.yudao.module.web3j.dal.dataobject.Balance;
import org.apache.ibatis.annotations.Mapper;

/**
 * ETH余额表(tb_balance) Mapper
 */
@Mapper
public interface BalanceMapper extends BaseMapper<Balance> {
}
