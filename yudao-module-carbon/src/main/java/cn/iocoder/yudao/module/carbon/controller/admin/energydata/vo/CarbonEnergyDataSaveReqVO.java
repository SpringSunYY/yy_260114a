package cn.iocoder.yudao.module.carbon.controller.admin.energydata.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import javax.validation.constraints.*;
import java.math.BigDecimal;
import cn.iocoder.yudao.module.carbon.dal.dataobject.energydata.CarbonEnergyDetailDO;

@Schema(description = "管理后台 - 能源数据新增/修改 Request VO")
@Data
public class CarbonEnergyDataSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "31823")
    private Long id;

    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "17063")
    @NotNull(message = "企业ID不能为空")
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

    @Schema(description = "能源数据JSON", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "能源数据不能为空")
    private String energyDataJson;

    @Schema(description = "总能耗（标准煤，吨）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "总能耗（标准煤，吨）不能为空")
    private BigDecimal totalEnergy;

    @Schema(description = "总能源成本（元）")
    private BigDecimal totalCost;

    @Schema(description = "总用量（原始单位）")
    private BigDecimal totalUsage;

    @Schema(description = "数据来源")
    private String dataSource;

    @Schema(description = "数据质量等级: 1-高 2-中 3-低")
    private Integer dataQuality;

    @Schema(description = "数据状态: 0-草稿 1-提交 2-审核通过 3-审核驳回", example = "1")
    private Integer dataStatus;

    @Schema(description = "存证记录ID", example = "19909")
    private Long depositRecordId;

    @Schema(description = "存证状态: 0-未存证 1-存证中 2-存证成功 3-存证失败", example = "2")
    private Integer depositStatus;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "扩展数据")
    private String extData;

    @Schema(description = "能源数据详情列表")
    private List<CarbonEnergyDetailDO> energyDetails;

}