package cn.iocoder.yudao.module.carbon.controller.admin.emissionType.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Schema(description = "管理后台 - 碳排放类型配置新增/修改 Request VO")
@Data
public class EmissionTypeSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "8582")
    private Long id;

    @Schema(description = "排放类型编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "排放类型编码不能为空")
    private String typeCode;

    @Schema(description = "排放类型名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "排放类型名称不能为空")
    private String typeName;

    @Schema(description = "父级类型编码")
    private String parentCode;

    @Schema(description = "适用层级", example = "1")
    private Integer levelType;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "描述", example = "随便")
    private String description;

    @Schema(description = "计算公式")
    private String calculationFormula;

}
