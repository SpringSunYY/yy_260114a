package cn.iocoder.yudao.module.carbon.enums;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;

/**
 * 字典类型的枚举类
 *
 * @author 陈虎
 */
public interface DictTypeConstants {

    String CARBON_ENTERPRISE_INDUSTRY = "carbon_enterprise_industry"; // 所属行业

    String CARBON_COMMON_STATUS = "carbon_common_status"; // 企业状态 1-正常 0-停用

    String CARBON_WORKSHOP_STATUS = "carbon_workshop_status"; // 车间状态: 1-正常 2-停产 3-检修 0-停用

    String CARBON_WORKSHOP_TYPE = "carbon_workshop_type"; // 车间类型

    String CARBON_EQUIPMENT_STATUS = "carbon_equipment_status"; // 设备状态: 1-正常 2-故障 3-维护 0-停用

    String CARBON_EQUIPMENT_TYPE = "carbon_equipment_type"; // 设备类型

    String CARBON_MATERIAL_TYPE = "carbon_material_type";   // 物料类型

    String CARBON_ENERGY_CATEGORY = "carbon_energy_category";  // 能源分类: electricity-电力，water-水，fuel-燃料，renewable-可再生能源

    String CARBON_DATA_SCOPE = "carbon_data_scope"; // 业务数据类型：1-企业，2-车间，3-设备，4-产品

    String CARBON_DATA_QUALITY = "carbon_data_quality"; // 数据质量等级: 1-高 2-中 3-低

    String CARBON_DATA_STATUS = "carbon_data_status";   // 数据状态: 1-草稿 2-提交 3-审核通过 4-审核驳回

    String CHAIN_DEPOSIT_STATUS = "chain_deposit_status"; // 存证状态: 0-未存证 1-存证中 2-存证成功 3-存证失败

    String CARBON_DEPOSIT_BIZ_TYPE = "carbon_deposit_biz_type"; // 存证业务类型：enterprise_energy企业能耗、workshop_energy车间能耗、equipment_energy设备能耗、enterprise_emission企业碳排、workshop_emission车间碳排、equipment_emission设备碳排、product_emission产品碳排

    String CHAIN_DEPOSIT_VERIFY_STATUS = "chain_deposit_verify_status"; // 存证验证状态: 0-未验证 1-验证通过 2-验证失败
}

