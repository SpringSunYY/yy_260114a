package cn.iocoder.yudao.module.carbon.controller.admin.measureunit.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 计量单位分页 Request VO")
@Data
public class CarbonMeasureUnitPageReqVO extends PageParam {

    @Schema(description = "单位编码")
    private String measureCode;

    @Schema(description = "单位名称", example = "王五")
    private String measureName;

    @Schema(description = "是否是主单位")
    private Integer primaryFlag;

    @Schema(description = "主单位ID", example = "9270")
    private Long primaryId;

    @Schema(description = "与主单位换算比例")
    private Double changeRate;

    @Schema(description = "是否启用")
    private Integer enableFlag;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "预留字段1")
    private String attr1;

    @Schema(description = "预留字段2")
    private String attr2;

    @Schema(description = "预留字段3")
    private Integer attr3;

    @Schema(description = "预留字段4")
    private Integer attr4;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}