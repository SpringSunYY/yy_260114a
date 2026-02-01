package cn.iocoder.yudao.module.carbon.job;

import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.carbon.service.enterpriseEmission.EnterpriseEmissionService;
import cn.iocoder.yudao.module.infra.service.job.JobLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

import static cn.iocoder.yudao.module.infra.enums.job.JobLogStatusEnum.SUCCESS;


@Slf4j
@Component
public class EnterpriseEmissionDepositJob implements JobHandler {

    @Resource
    private EnterpriseEmissionService enterpriseEmissionService;

    @Override
    @TenantIgnore
    public String execute(String param) {
        log.info("开始执行企业碳排放数据存证定时任务");
        Integer count = 0;
        try {
            count = enterpriseEmissionService.batchDepositEnterpriseEmission();
            log.info("企业碳排放数据存证定时任务执行完成，成功处理 {} 条数据", count);
        } catch (Exception e) {
            log.error("企业碳排放数据存证定时任务执行异常", e);
        }
        return String.format("定时执行清理定时任务日志数量 %s 个", count);
    }

}
