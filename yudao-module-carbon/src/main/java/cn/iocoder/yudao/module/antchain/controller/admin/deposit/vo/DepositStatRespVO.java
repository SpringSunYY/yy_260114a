package cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString
@Schema(description = "管理后台 - 存证统计响应 VO")
public class DepositStatRespVO {

    @Schema(description = "统计时间段")
    private String timeRange;

    @Schema(description = "总存证数量", example = "100")
    private Long totalCount;

    @Schema(description = "成功数量", example = "95")
    private Long successCount;

    @Schema(description = "失败数量", example = "5")
    private Long failureCount;

    @Schema(description = "成功率", example = "95.0")
    private Double successRate;

    @Schema(description = "总gas消耗", example = "2100000")
    private Long totalGasUsed;

    @Schema(description = "平均gas消耗", example = "21000")
    private Long avgGasUsed;

    @Schema(description = "平均耗时（毫秒）", example = "5300")
    private Long avgCostTime;

    @Schema(description = "按业务类型统计")
    private List<BizTypeStat> bizTypeStats;

    @Schema(description = "按账户统计")
    private List<AccountStat> accountStats;

    @Schema(description = "按时间统计")
    private List<TimeStat> timeStats;

    @Schema(description = "错误统计")
    private List<ErrorStat> errorStats;

    // 内部统计类
    @Data
    @ToString
    @Schema(description = "业务类型统计")
    public static class BizTypeStat {
        @Schema(description = "业务类型", example = "contract")
        private String bizType;

        @Schema(description = "业务类型名称", example = "合同")
        private String bizTypeName;

        @Schema(description = "数量", example = "50")
        private Long count;

        @Schema(description = "占比", example = "50.0")
        private Double ratio;
    }

    @Data
    @ToString
    @Schema(description = "账户统计")
    public static class AccountStat {
        @Schema(description = "账户名", example = "能碳数据可信存证")
        private String account;

        @Schema(description = "数量", example = "50")
        private Long count;

        @Schema(description = "成功率", example = "96.0")
        private Double successRate;

        @Schema(description = "平均gas消耗", example = "21000")
        private Long avgGasUsed;
    }

    @Data
    @ToString
    @Schema(description = "时间统计")
    public static class TimeStat {
        @Schema(description = "时间点", example = "2023-12-01")
        private String timePoint;

        @Schema(description = "数量", example = "10")
        private Long count;

        @Schema(description = "平均耗时", example = "5300")
        private Long avgCostTime;
    }

    @Data
    @ToString
    @Schema(description = "错误统计")
    public static class ErrorStat {
        @Schema(description = "错误码", example = "ACCOUNT_CONFIG_ERROR")
        private String errorCode;

        @Schema(description = "错误描述", example = "账户配置错误")
        private String errorDesc;

        @Schema(description = "数量", example = "3")
        private Long count;

        @Schema(description = "占比", example = "60.0")
        private Double ratio;
    }
}
