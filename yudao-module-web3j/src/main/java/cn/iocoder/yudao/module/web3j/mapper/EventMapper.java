package cn.iocoder.yudao.module.web3j.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import cn.iocoder.yudao.module.web3j.dal.dataobject.Event;
import org.apache.ibatis.annotations.Mapper;

/**
 * 合约事件表(tb_event) Mapper
 */
@Mapper
public interface EventMapper extends BaseMapper<Event> {
}
