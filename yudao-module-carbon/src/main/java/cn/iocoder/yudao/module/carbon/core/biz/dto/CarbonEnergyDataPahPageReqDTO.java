package cn.iocoder.yudao.module.carbon.core.biz.dto;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 能源数据新增/修改 Request VO")
@Data
public class CarbonEnergyDataPahPageReqDTO extends PageParam {

    @Schema(description = "企业编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "17063")
    @NotNull(message = "企业编号不能为空")
    private Long enterpriseId;

    @Schema(description = "企业统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "企业统一社会信用代码不能为空")
    private String enterpriseCode;

    @Schema(description = "数据范围：enterprise-企业，workshop-车间，equipment-设备，product-产品", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "数据业务类型不能为空")
    private String dataScope;

    @Schema(description = "数据业务编号", example = "8308")
    private Long dataBusinessId;

    @Schema(description = "报告日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "报告日期不能为空")
    private LocalDateTime reportDate;

    @Schema(description = "存证状态: 0-未存证 1-存证中 2-存证成功 3-存证失败", example = "2")
    private Integer depositStatus;


}