package cn.iocoder.yudao.module.carbon.controller.admin.workshop.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import javax.validation.constraints.*;
import java.math.BigDecimal;

import static cn.iocoder.yudao.module.carbon.enums.DictTypeConstants.*;

@Schema(description = "管理后台 - 车间信息新增/修改 Request VO")
@Data
public class CarbonWorkshopSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6827")
    private Long id;

    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "9482")
    @NotNull(message = "企业ID不能为空")
    private Long enterpriseId;

    @Schema(description = "统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "统一社会信用代码不能为空")
    private String enterpriseCode;

    @Schema(description = "车间编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "车间编码不能为空")
    private String workshopCode;

    @Schema(description = "车间名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "车间名称不能为空")
    private String workshopName;

    @Schema(description = "车间类型", example = "2")
    @DictFormat(CARBON_WORKSHOP_TYPE)
    private String workshopType;

    @Schema(description = "车间面积（平方米）")
    private BigDecimal area;

    @Schema(description = "车间负责人")
    private String manager;

    @Schema(description = "联系电话")
    private String phone;

    @Schema(description = "车间位置")
    private String location;

    @Schema(description = "生产线数量", example = "3927")
    private Integer productionLineCount;

    @Schema(description = "员工数量", example = "29925")
    private Integer employeeCount;

    //状态: 1-正常 2-停产 3-检修 0-停用
    @Schema(description = "状态", example = "2")
    @DictFormat(CARBON_WORKSHOP_STATUS)
    private Integer status;

    @Schema(description = "投产日期")
    private LocalDateTime commissionDate;

    @Schema(description = "车间描述", example = "你猜")
    private String description;

}