package cn.iocoder.yudao.module.web3j.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import cn.iocoder.yudao.module.web3j.dal.dataobject.Block;
import org.apache.ibatis.annotations.Mapper;

/**
 * 区块表(tb_block) Mapper
 */
@Mapper
public interface BlockMapper extends BaseMapper<Block> {
}
