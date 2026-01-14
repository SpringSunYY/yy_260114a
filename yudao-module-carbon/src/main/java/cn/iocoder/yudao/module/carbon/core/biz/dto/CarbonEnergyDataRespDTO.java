package cn.iocoder.yudao.module.carbon.core.biz.dto;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.module.carbon.dal.dataobject.energydata.CarbonEnergyDetailDO;
import cn.iocoder.yudao.module.carbon.enums.DictTypeConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static cn.iocoder.yudao.module.carbon.enums.DictTypeConstants.CARBON_DATA_SCOPE;

@Schema(description = "管理后台 - 能源数据 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CarbonEnergyDataRespDTO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "31823")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "17063")
    @ExcelProperty("企业ID")
    private Long enterpriseId;

    @Schema(description = "企业统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("企业统一社会信用代码")
    private String enterpriseCode;

    @Schema(description = "业务数据类型：1-企业，2-车间，3-设备，4-产品", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "业务数据类型", converter = DictConvert.class)
    @DictFormat(CARBON_DATA_SCOPE)
    private String dataScope;

    @Schema(description = "业务数据编号", example = "8308")
    @ExcelProperty("业务数据编号")
    private Long dataBusinessId;

    @Schema(description = "报告日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("报告日期")
    private LocalDateTime reportDate;

    @Schema(description = "总能耗（标准煤，吨）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("总能耗（标准煤，吨）")
    private BigDecimal totalEnergy;

    @Schema(description = "总能源成本（元）")
    @ExcelProperty("总能源成本（元）")
    private BigDecimal totalCost;

    @Schema(description = "总用量（原始单位）")
    @ExcelProperty("总用量（原始单位）")
    private BigDecimal totalUsage;

    @Schema(description = "数据来源")
    @ExcelProperty("数据来源")
    private String dataSource;

    @Schema(description = "数据质量等级: 1-高 2-中 3-低")
    @ExcelProperty(value = "数据质量等级", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.CARBON_DATA_QUALITY)
    private Integer dataQuality;

    @Schema(description = "数据状态: 1-草稿 2-提交 3-审核通过 4-审核驳回", example = "1")
    @ExcelProperty(value = "数据状态", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.CARBON_DATA_STATUS)
    private Integer dataStatus;

    @Schema(description = "存证记录ID", example = "19909")
    @ExcelProperty("存证记录ID")
    private Long depositRecordId;

    @Schema(description = "存证状态: 0-未存证 1-存证中 2-存证成功 3-存证失败", example = "2")
    @ExcelProperty(value = "存证状态", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.CHAIN_DEPOSIT_STATUS)
    private Integer depositStatus;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "扩展数据")
    @ExcelProperty("扩展数据")
    private String extData;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "能源数据详情列表")
    private List<CarbonEnergyDetailDO> energyDetails;

}
