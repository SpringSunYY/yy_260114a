package cn.iocoder.yudao.module.carbon.controller.admin.energytype.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.module.carbon.enums.DictTypeConstants;
import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 能源类型字典分页 Request VO")
@Data
public class CarbonEnergyTypePageReqVO extends PageParam {

    @Schema(description = "能源类型编码")
    private String energyCode;

    @Schema(description = "能源类型名称", example = "张三")
    private String energyName;

    @Schema(description = "计量单位")
    private String energyUnit;

    @Schema(description = "能源分类：electricity-电力，water-水，fuel-燃料，renewable-可再生能源")
    @DictFormat(DictTypeConstants.CARBON_ENERGY_CATEGORY)
    private String energyCategory;

    @Schema(description = "转换为标准煤系数")
    private BigDecimal coefficient;

    @Schema(description = "状态：0-停用 1-启用", example = "2")
    @DictFormat(DictTypeConstants.CARBON_COMMON_STATUS)
    private Integer status;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}