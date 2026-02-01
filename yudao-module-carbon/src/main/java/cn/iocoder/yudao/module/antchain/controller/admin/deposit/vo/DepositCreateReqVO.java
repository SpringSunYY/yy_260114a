package cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo;


import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;
import org.apache.ibatis.type.JdbcType;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.Map;

@Data
@ToString(callSuper = true)
@Schema(description = "管理后台 - 创建存证请求 VO")
public class DepositCreateReqVO {

    @Schema(description = "业务类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "contract")
    @NotBlank(message = "业务类型不能为空")
    @Size(max = 50, message = "业务类型长度不能超过50个字符")
    private String bizType;

    @Schema(description = "业务编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "CT20231201001")
    @NotBlank(message = "业务编号不能为空")
    @Size(max = 100, message = "业务ID长度不能超过100个字符")
    private String bizId;

    @Schema(description = "业务流水号", example = "SN202312010001")
    @Size(max = 100, message = "业务流水号长度不能超过100个字符")
    private String bizNo;

    @Schema(description = "存证内容", requiredMode = Schema.RequiredMode.REQUIRED, example = "合同编号：CT20231201001，签约方：xxx，签约时间：2023-12-01")
    @NotBlank(message = "存证内容不能为空")
    private String content;

    @Schema(description = "文件存储路径（可选）", example = "oss://contract/2023/12/01/contract.pdf")
    @Size(max = 500, message = "文件存储路径长度不能超过500个字符")
    private String filePath;

    @Schema(description = "文件哈希值（当有文件时必填）", example = "a1b2c3d4e5f6...")
    @Size(max = 256, message = "文件哈希值长度不能超过256个字符")
    private String fileHash;

    @Schema(description = "扩展元数据（JSON格式）", example = "{\"contractAmount\":\"1000000\",\"contractParty\":\"xxx公司\"}")
    private Map<String, Object> metadata;

    @Schema(description = "存证时间（默认当前时间）", example = "2025-12-18 10:00:00")
    private LocalDateTime depositTime;

    @Schema(description = "备注", example = "重要合同存证")
    @Size(max = 500, message = "备注长度不能超过500个字符")
    private String remark;

    @Schema(description = "创建者", example = "创建者")
    private String creator;

//    @Schema(description = "租户ID", example = "1")
//    private String tenantId;

//    @Schema(description = "链ID（默认使用默认链）", example = "a00e36c5")
//    @Size(max = 50, message = "链ID长度不能超过50个字符")
//    private String chainId;
//
//    @Schema(description = "账户名（默认使用默认账户）", example = "能碳数据可信存证")
//    @Size(max = 100, message = "账户名长度不能超过100个字符")
//    private String account;

//    @Schema(description = "是否异步存证", example = "true")
//    private Boolean async = true;

//    @Schema(description = "是否立即验证内容", example = "false")
//    private Boolean verifyImmediately = false;
//
//    @Schema(description = "存证超时时间（秒）", example = "300")
//    @NotNull(message = "存证超时时间不能为空")
//    private Integer timeout = 300;

//    @Schema(description = "回调URL（异步存证完成后回调）", example = "https://api.example.com/callback/deposit")
//    @Size(max = 500, message = "回调URL长度不能超过500个字符")
//    private String callbackUrl;


}
