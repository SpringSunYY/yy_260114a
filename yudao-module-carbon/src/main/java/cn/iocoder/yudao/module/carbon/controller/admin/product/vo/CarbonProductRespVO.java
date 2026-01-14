package cn.iocoder.yudao.module.carbon.controller.admin.product.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 产品信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CarbonProductRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "9999")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2583")
    @ExcelProperty("企业ID")
    private Long enterpriseId;

    @Schema(description = "统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("统一社会信用代码")
    private String enterpriseCode;

    @Schema(description = "产品编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("产品编码")
    private String productCode;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("产品名称")
    private String productName;

    @Schema(description = "产品类型", example = "2")
    @ExcelProperty("产品类型")
    private String productType;

    @Schema(description = "材料类型", example = "2")
    @ExcelProperty("材料类型")
    private String materialType;

    @Schema(description = "产品规格")
    @ExcelProperty("产品规格")
    private String specifications;

    @Schema(description = "计量单位")
    @ExcelProperty("计量单位")
    private String unit;

    @Schema(description = "生产工艺流程")
    @ExcelProperty("生产工艺流程")
    private String productionProcess;

    @Schema(description = "状态: 1-正常 0-停用", example = "1")
    @ExcelProperty("状态: 1-正常 0-停用")
    private Integer status;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
