package cn.iocoder.yudao.module.carbon.controller.admin.product.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import javax.validation.constraints.*;
import cn.iocoder.yudao.module.carbon.dal.dataobject.productmaterial.CarbonProductMaterialDO;

@Schema(description = "管理后台 - 产品信息新增/修改 Request VO")
@Data
public class CarbonProductSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "9999")
    private Long id;

    @Schema(description = "企业ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2583")
    @NotNull(message = "企业ID不能为空")
    private Long enterpriseId;

    @Schema(description = "统一社会信用代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "统一社会信用代码不能为空")
    private String enterpriseCode;

    @Schema(description = "产品编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "产品编码不能为空")
    private String productCode;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "产品名称不能为空")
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

    @Schema(description = "产品-物料关联列表")
    private List<CarbonProductMaterialDO> productMaterials;

}