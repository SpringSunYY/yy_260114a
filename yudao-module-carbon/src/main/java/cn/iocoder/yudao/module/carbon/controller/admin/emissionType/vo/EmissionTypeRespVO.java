package cn.iocoder.yudao.module.carbon.controller.admin.emissionType.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 碳排放类型配置 Response VO")
@Data
@ExcelIgnoreUnannotated
public class EmissionTypeRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "8582")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "排放类型编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("排放类型编码")
    private String typeCode;

    @Schema(description = "排放类型名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("排放类型名称")
    private String typeName;

    @Schema(description = "父级类型编码")
    @ExcelProperty("父级类型编码")
    private String parentCode;

    @Schema(description = "适用层级", example = "1")
    @ExcelProperty(value = "适用层级", converter = DictConvert.class)
    @DictFormat("carbon_data_scope") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer levelType;

    @Schema(description = "单位")
    @ExcelProperty("单位")
    private String unit;

    @Schema(description = "描述", example = "随便")
    @ExcelProperty("描述")
    private String description;

    @Schema(description = "计算公式")
    @ExcelProperty("计算公式")
    private String calculationFormula;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "创建人", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建人")
    private String creator;

}
