package cn.iocoder.yudao.module.carbon.controller.admin.energytype.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 能源类型字典 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CarbonEnergyTypeRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2052")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "能源类型编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("能源类型编码")
    private String energyCode;

    @Schema(description = "能源类型名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("能源类型名称")
    private String energyName;

    @Schema(description = "计量单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "计量单位", converter = DictConvert.class)
    @DictFormat("carbon_workshop_type") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String energyUnit;

    @Schema(description = "能源分类：electricity-电力，water-水，fuel-燃料，renewable-可再生能源")
    @DictFormat("'carbon_energy_category'")
    private String energyCategory;

    @Schema(description = "转换为标准煤系数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("转换为标准煤系数")
    private BigDecimal coefficient;

    @Schema(description = "状态：0-停用 1-启用", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("状态")
    @DictFormat("'carbon_energy_type'")
    private Integer status;

    @Schema(description = "排序")
    @ExcelProperty("排序")
    private Integer sort;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
