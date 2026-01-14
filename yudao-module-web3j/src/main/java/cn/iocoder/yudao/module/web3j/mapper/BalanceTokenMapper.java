package cn.iocoder.yudao.module.web3j.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import cn.iocoder.yudao.module.web3j.dal.dataobject.BalanceToken;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERC20余额表(tb_balance_token) Mapper
 */
@Mapper
public interface BalanceTokenMapper extends BaseMapper<BalanceToken> {
}
