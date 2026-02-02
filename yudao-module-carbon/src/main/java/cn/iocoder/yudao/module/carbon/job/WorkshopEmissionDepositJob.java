package cn.iocoder.yudao.module.carbon.job;

import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.framework.tenant.core.job.TenantJob;
import cn.iocoder.yudao.module.carbon.service.workshopEmission.WorkshopEmissionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Slf4j
@Component
public class WorkshopEmissionDepositJob implements JobHandler {

    @Resource
    private WorkshopEmissionService workshopEmissionService;

    @Override
    @TenantIgnore
    public String execute(String param) {
        log.info("开始执行车间碳排放汇总存证定时任务");
        Integer count = 0;
        try {
            count = workshopEmissionService.batchDepositWorkshopEmission();
            log.info("车间碳排放汇总存证定时任务执行完成，成功处理 {} 条数据", count);
        } catch (Exception e) {
            log.error("车间碳排放汇总存证定时任务执行异常", e);
        }
        return String.format("定时执行车间碳排放汇总存证任务，处理数量 %s 个", count);
    }

}