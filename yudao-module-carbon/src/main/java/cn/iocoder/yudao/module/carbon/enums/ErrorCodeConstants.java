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

}