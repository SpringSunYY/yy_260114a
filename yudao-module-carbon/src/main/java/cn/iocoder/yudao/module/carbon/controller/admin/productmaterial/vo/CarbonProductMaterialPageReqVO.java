package cn.iocoder.yudao.module.carbon.controller.admin.productmaterial.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 产品-物料关联分页 Request VO")
@Data
public class CarbonProductMaterialPageReqVO extends PageParam {

    @Schema(description = "企业ID", example = "15656")
    private Long enterpriseId;

    @Schema(description = "产品ID", example = "10572")
    private Long productId;

    @Schema(description = "物料ID", example = "31330")
    private Long materialId;

    @Schema(description = "物料类型: RAW-原材料 AUX-辅料", example = "2")
    private String materialType;

    @Schema(description = "单件产品物料用量")
    private BigDecimal materialUsage;

    @Schema(description = "废料率")
    private BigDecimal wasteRate;

    @Schema(description = "是否主要物料")
    private Boolean isMainMaterial;

    @Schema(description = "使用工序阶段")
    private String processStage;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}