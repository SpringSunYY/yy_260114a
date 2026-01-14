package cn.iocoder.yudao.module.web3j.service;

import cn.iocoder.yudao.module.web3j.dal.dataobject.Event;
import cn.iocoder.yudao.module.web3j.mapper.EventMapper;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;

@Service
public class EventService {

    @Resource
    private EventMapper eventMapper;

    /**
     * 保存合约事件
     */
    public void saveEvent(Event event) {
        eventMapper.insert(event);
    }

}
