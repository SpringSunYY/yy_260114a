
package cn.iocoder.yudao.module.web3j.controller;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.web3j.service.TokenService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.error;
import jakarta.annotation.Resource;
import java.math.BigInteger;

import io.swagger.v3.oas.annotations.tags.Tag;
/**
 * Token 相关接口
 */
@RestController
@RequestMapping("/web3j/token")
@Tag(name = "Token管理", description = "ERC20 Token相关接口")
public class TokenController {

    @Resource
    private TokenService tokenService;

    @Operation(summary = "ERC20 Token 转账")
    @org.springframework.web.bind.annotation.PostMapping("/transfer")
    public CommonResult<String> transferToken(@RequestParam String to, @RequestParam BigInteger amount) {
        try {
            String txHash = tokenService.transferToken(to, amount);
            return success(txHash);
        } catch (Exception e) {
            return error(500, "Token转账失败: " + e.getMessage());
        }
    }
    
    @Operation(summary = "查询指定地址的ERC20余额")
    @GetMapping("/balance")
    public CommonResult<BigInteger> getTokenBalance(@RequestParam String address) {
        try {
            BigInteger balance = tokenService.getBalance(address);
            return success(balance);
        } catch (Exception e) {
            return error(500, "查询Token余额失败: " + e.getMessage());
        }
    }

    @Operation(summary = "查询代币symbol")
    @GetMapping("/symbol")
    public CommonResult<String> getSymbol() {
        try {
            String symbol = tokenService.getSymbol();
            return success(symbol);
        } catch (Exception e) {
            return error(500, "查询symbol失败: " + e.getMessage());
        }
    }

    @Operation(summary = "查询代币名称")
    @GetMapping("/name")
    public CommonResult<String> getName() {
        try {
            String name = tokenService.getName();
            return success(name);
        } catch (Exception e) {
            return error(500, "查询name失败: " + e.getMessage());
        }
    }

    @Operation(summary = "查询代币decimals")
    @GetMapping("/decimals")
    public CommonResult<BigInteger> getDecimals() {
        try {
            BigInteger decimals = tokenService.getDecimals();
            return success(decimals);
        } catch (Exception e) {
            return error(500, "查询decimals失败: " + e.getMessage());
        }
    }
}
