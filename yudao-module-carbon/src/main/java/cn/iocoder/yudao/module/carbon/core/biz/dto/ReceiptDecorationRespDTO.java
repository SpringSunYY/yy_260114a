package cn.iocoder.yudao.module.carbon.core.biz.dto;

import com.antfinancial.mychain.baas.tool.restclient.model.ReceiptDecoration;
import lombok.*;


/**
 * 上链交易回执存证 Response DTO
 *
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReceiptDecorationRespDTO extends ReceiptDecoration {

    private boolean txFinish;

    private boolean txSuccess;

}