package cn.iocoder.yudao.module.carbon.controller.admin.material.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 物料基础信息新增/修改 Request VO")
@Data
public class CarbonMaterialSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "22200")
    private Long id;

    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10474")
    @NotNull(message = "企业ID不能为空")
    private Long enterpriseId;

    @Schema(description = "统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "统一社会信用代码不能为空")
    private String enterpriseCode;

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "物料编码不能为空")
    private String materialCode;

    @Schema(description = "物料名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "物料名称不能为空")
    private String materialName;

    @Schema(description = "物料类型: RAW-原材料 AUX-辅料", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "物料类型: RAW-原材料 AUX-辅料不能为空")
    private String materialType;

    @Schema(description = "排放类型编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "排放类型编码不能为空")
    private String emissionTypeCode;

    @Schema(description = "物料规格")
    private String specifications;

    @Schema(description = "计量单位")
    private String unit;

    @Schema(description = "默认排放因子")
    private BigDecimal defaultEmissionFactor;

    @Schema(description = "供应商")
    private String supplier;

    @Schema(description = "采购价格（元/单位）", example = "22558")
    private BigDecimal purchasePrice;

    @Schema(description = "存储位置")
    private String storageLocation;

    @Schema(description = "安全库存")
    private BigDecimal safetyStock;

    @Schema(description = "状态: 1-正常 0-停用", example = "2")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}