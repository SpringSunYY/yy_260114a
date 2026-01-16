package cn.iocoder.yudao.module.carbon.controller.admin.emissionType.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 碳排放类型配置分页 Request VO")
@Data
public class EmissionTypePageReqVO extends PageParam {

    @Schema(description = "排放类型编码")
    private String typeCode;

    @Schema(description = "排放类型名称", example = "芋艿")
    private String typeName;

    @Schema(description = "父级类型编码")
    private String parentCode;

    @Schema(description = "适用层级", example = "1")
    private Integer levelType;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "计算公式")
    private String calculationFormula;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "创建人")
    private String creator;

}
