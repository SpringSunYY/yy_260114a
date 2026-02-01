package cn.iocoder.yudao.module.carbon.job;

import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.carbon.service.productEmission.ProductEmissionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Slf4j
@Component
public class ProductEmissionDepositJob implements JobHandler {

    @Resource
    private ProductEmissionService productEmissionService;

    @Override
    @TenantIgnore
    public String execute(String param) {
        log.info("开始执行产品碳排放数据存证定时任务");
        Integer count = 0;
        try {
            count = productEmissionService.batchDepositProductEmission();
            log.info("产品碳排放数据存证定时任务执行完成，成功处理 {} 条数据", count);
        } catch (Exception e) {
            log.error("产品碳排放数据存证定时任务执行异常", e);
        }
        return String.format("定时执行产品碳排放数据存证任务，处理数量 %s 个", count);
    }

}