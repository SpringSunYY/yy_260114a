package cn.iocoder.yudao.module.carbon.controller.admin.material.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;
import static cn.iocoder.yudao.module.carbon.enums.DictTypeConstants.CARBON_MATERIAL_TYPE;
import static cn.iocoder.yudao.module.carbon.enums.DictTypeConstants.CARBON_WORKSHOP_STATUS;

@Schema(description = "管理后台 - 物料基础信息分页 Request VO")
@Data
public class CarbonMaterialPageReqVO extends PageParam {

    @Schema(description = "企业ID", example = "10474")
    private Long enterpriseId;

    @Schema(description = "统一社会信用代码")
    private String enterpriseCode;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称", example = "王五")
    private String materialName;

    @Schema(description = "物料类型: RAW-原材料 AUX-辅料", example = "1")
    @DictFormat(CARBON_MATERIAL_TYPE)
    private String materialType;

    @Schema(description = "排放类型编码")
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

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}