package cn.iocoder.yudao.module.web3j.service;

import cn.iocoder.yudao.module.web3j.dal.dataobject.Transaction;
import cn.iocoder.yudao.module.web3j.mapper.TransactionMapper;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;

@Service
public class TransactionService {

    @Resource
    private TransactionMapper transactionMapper;

    /**
     * 保存链上交易流水
     */
    public void saveTransaction(Transaction tx) {
        transactionMapper.insert(tx);
    }

}
