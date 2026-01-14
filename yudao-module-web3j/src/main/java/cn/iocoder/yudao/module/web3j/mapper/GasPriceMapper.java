package cn.iocoder.yudao.module.web3j.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import cn.iocoder.yudao.module.web3j.dal.dataobject.GasPrice;
import org.apache.ibatis.annotations.Mapper;

/**
 * Gas价格表(tb_gas_price) Mapper
 */
@Mapper
public interface GasPriceMapper extends BaseMapper<GasPrice> {
}
