package cn.iocoder.yudao.module.carbon.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

/**
 * ErrorCodeConstants - 错误码枚举类
 *
 * @author 芋道源码
 */
public interface ErrorCodeConstants {

    // ========== 碳排企业信息模块 ==========
    ErrorCode ENTERPRISE_NOT_EXISTS = new ErrorCode(1001000101, "碳排企业信息不存在");
    ErrorCode ENTERPRISE_CODE_EXISTS = new ErrorCode(1001001002, "统一社会信用代码已存在");

    // ========== 车间信息模块 ==========
    ErrorCode WORKSHOP_NOT_EXISTS = new ErrorCode(1002000201, "车间信息不存在");
    ErrorCode WORKSHOP_CODE_EXISTS = new ErrorCode(1002000202, "车间编码已存在");
    ErrorCode WORKSHOP_NAME_EXISTS = new ErrorCode(1002000203, "车间名称已存在");

    // ========== 设备信息模块 ==========
    ErrorCode EQUIPMENT_NOT_EXISTS = new ErrorCode(1003000301, "设备信息不存在");
    ErrorCode EQUIPMENT_CODE_EXISTS = new ErrorCode(1003000302, "设备编码已存在");

    ErrorCode EQUIPMENT_STATUS_INVALID = new ErrorCode(1003000303, "设备状态值不合法");


    ErrorCode MATERIAL_NOT_EXISTS = new ErrorCode(1003000401, "物料基础信息不存在");

    ErrorCode PRODUCT_MATERIAL_NOT_EXISTS = new ErrorCode(1003000402, "产品物料不存在");

    ErrorCode PRODUCT_NOT_EXISTS = new ErrorCode(1003000502, "产品不存在");

    ErrorCode MEASURE_UNIT_NOT_EXISTS = new ErrorCode(1003000601, "计量单位不存在");

    ErrorCode ENERGY_TYPE_NOT_EXISTS = new ErrorCode(100300701, "能源类型字典不存在");

    // ========== 能源数据详情 ==========
    ErrorCode ENERGY_DETAIL_NOT_EXISTS = new ErrorCode(100300801, "能源数据详情不存在");

    ErrorCode ENERGY_DATA_NOT_EXISTS = new ErrorCode(100300901, "能源数据不存在");

    // ========== 碳排放类型配置 ==========
    ErrorCode EMISSION_TYPE_NOT_EXISTS = new ErrorCode(1004000101, "碳排放类型配置不存在");

    // ========== 企业碳排放数据 ==========
    ErrorCode ENTERPRISE_EMISSION_NOT_EXISTS = new ErrorCode(1005000101, "企业碳排放数据不存在");
    ErrorCode ENTERPRISE_EMISSION_REPORT_DATE_ERROR = new ErrorCode(1005000102, "报表开始时间不能小于结束时间");

    // ========== 车间碳排放数据 ==========
    ErrorCode WORKSHOP_EMISSION_NOT_EXISTS = new ErrorCode(1006000101, "车间碳排放数据不存在");
    ErrorCode WORKSHOP_EMISSION_REPORT_DATE_ERROR = new ErrorCode(1006000102, "报表开始时间不能小于结束时间");

    // ========== 设备碳排放数据 ==========
    ErrorCode EQUIPMENT_EMISSION_NOT_EXISTS = new ErrorCode(1007000101, "设备碳排放数据不存在");
    ErrorCode EQUIPMENT_EMISSION_REPORT_DATE_ERROR = new ErrorCode(1007000102, "报表开始时间不能小于结束时间");

    // ========== 碳排放明细 ==========
    ErrorCode EMISSION_DETAIL_NOT_EXISTS = new ErrorCode(1008000101, "碳排放明细不存在");
    ErrorCode EMISSION_DETAIL_REPORT_DATE_ERROR = new ErrorCode(1008000102, "报表开始时间不能小于结束时间");

    // ========== 产品碳排放数据 ==========
    ErrorCode PRODUCT_EMISSION_NOT_EXISTS = new ErrorCode(1009000101, "产品碳排放数据不存在");

    // ========== APIKEY信息 ==========
    ErrorCode API_KEY_NOT_EXISTS = new ErrorCode(1001000101, "APIKEY信息不存在");
    ErrorCode API_KEY_STATUS_DISABLED = new ErrorCode(1001000102, "APIKEY状态异常");

    ErrorCode DEPOSIT_RECORD_NOT_EXISTS = new ErrorCode(1001000101, "碳排存证信息不存在");

    // ========== 碳排账户配置 TODO 补充编号 ==========
    ErrorCode ACCOUNT_NOT_EXISTS = new ErrorCode(1001001101, "碳排账户配置不存在");

}
