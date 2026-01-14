package cn.iocoder.yudao.module.carbon.controller.admin.measureunit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;

@Schema(description = "管理后台 - 计量单位新增/修改 Request VO")
@Data
public class CarbonMeasureUnitSaveReqVO {

    @Schema(description = "单位ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "7952")
    private Long id;

    @Schema(description = "单位编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "单位编码不能为空")
    private String measureCode;

    @Schema(description = "单位名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "单位名称不能为空")
    private String measureName;

    @Schema(description = "是否是主单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否是主单位不能为空")
    private Integer primaryFlag;

    @Schema(description = "主单位ID", example = "9270")
    private Long primaryId;

    @Schema(description = "与主单位换算比例")
    private Double changeRate;

    @Schema(description = "是否启用", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否启用不能为空")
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

}