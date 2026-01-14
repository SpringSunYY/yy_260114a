package cn.iocoder.yudao.module.carbon.controller.admin.product.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 产品信息分页 Request VO")
@Data
public class CarbonProductPageReqVO extends PageParam {

    @Schema(description = "企业ID", example = "2583")
    private Long enterpriseId;

    @Schema(description = "统一社会信用代码")
    private String enterpriseCode;

    @Schema(description = "产品编码")
    private String productCode;

    @Schema(description = "产品名称", example = "赵六")
    private String productName;

    @Schema(description = "产品类型", example = "2")
    private String productType;

    @Schema(description = "材料类型", example = "2")
    private String materialType;

    @Schema(description = "产品规格")
    private String specifications;

    @Schema(description = "计量单位")
    private String unit;

    @Schema(description = "生产工艺流程")
    private String productionProcess;

    @Schema(description = "状态: 1-正常 0-停用", example = "1")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}