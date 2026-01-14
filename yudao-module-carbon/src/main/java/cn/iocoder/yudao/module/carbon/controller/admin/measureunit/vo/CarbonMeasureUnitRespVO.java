package cn.iocoder.yudao.module.carbon.controller.admin.measureunit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 计量单位 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CarbonMeasureUnitRespVO {

    @Schema(description = "单位ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "7952")
    @ExcelProperty("单位ID")
    private Long id;

    @Schema(description = "单位编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("单位编码")
    private String measureCode;

    @Schema(description = "单位名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("单位名称")
    private String measureName;

    @Schema(description = "是否是主单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "是否是主单位", converter = DictConvert.class)
    @DictFormat("common_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer primaryFlag;

    @Schema(description = "主单位ID", example = "9270")
    @ExcelProperty("主单位ID")
    private Long primaryId;

    @Schema(description = "与主单位换算比例")
    @ExcelProperty("与主单位换算比例")
    private Double changeRate;

    @Schema(description = "是否启用", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "是否启用", converter = DictConvert.class)
    @DictFormat("common_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer enableFlag;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "预留字段1")
    @ExcelProperty("预留字段1")
    private String attr1;

    @Schema(description = "预留字段2")
    @ExcelProperty("预留字段2")
    private String attr2;

    @Schema(description = "预留字段3")
    @ExcelProperty("预留字段3")
    private Integer attr3;

    @Schema(description = "预留字段4")
    @ExcelProperty("预留字段4")
    private Integer attr4;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}