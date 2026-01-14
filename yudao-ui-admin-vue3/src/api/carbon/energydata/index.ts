import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 能源数据详情信息 */
export interface EnergyDetail {
          id: number; // 主键ID
          energyDataId?: number; // 能源数据主表ID
          energyTypeCode?: string; // 能源类型编码
          energyTypeName?: string; // 能源类型名称
          energyUnit?: string; // 计量单位
          usageAmount?: number; // 用量
          energyCost: number; // 能源成本（元）
          standardCoefficient?: number; // 折标系数
          standardAmount?: number; // 折标量（标准煤，吨）
          remark: string; // 备注
}

/** 能源数据信息 */
export interface EnergyData {
          id: number; // 主键ID
          enterpriseId?: number; // 企业ID
          enterpriseCode?: string; // 企业统一社会信用代码
          dataScope?: string; // 数据范围：enterprise-企业，workshop-车间，equipment-设备，product-产品
          dataBusinessId: number; // 数据业务ID
          reportDate?: string | Dayjs; // 报告日期
          energyDataJson?: string; // 能源数据JSON，格式：{"能源编码": {"usage": 用量, "cost": 成本}}
          totalEnergy?: number; // 总能耗（标准煤，吨）
          totalCost: number; // 总能源成本（元）
          totalUsage: number; // 总用量（原始单位）
          dataSource: string; // 数据来源
          dataQuality: number; // 数据质量等级: 1-高 2-中 3-低
          dataStatus: number; // 数据状态: 0-草稿 1-提交 2-审核通过 3-审核驳回
          depositRecordId: number; // 存证记录ID
          depositStatus: number; // 存证状态: 0-未存证 1-存证中 2-存证成功 3-存证失败
          remark: string; // 备注
          extData: string; // 扩展数据
            energydetails?: EnergyDetail[]
}

// 能源数据 API
export const EnergyDataApi = {
  // 查询能源数据分页
  getEnergyDataPage: async (params: any) => {
    return await request.get({ url: `/carbon/energy-data/page`, params })
  },

  // 查询能源数据详情
  getEnergyData: async (id: number) => {
    return await request.get({ url: `/carbon/energy-data/get?id=` + id })
  },

  // 新增能源数据
  createEnergyData: async (data: EnergyData) => {
    return await request.post({ url: `/carbon/energy-data/create`, data })
  },

  // 修改能源数据
  updateEnergyData: async (data: EnergyData) => {
    return await request.put({ url: `/carbon/energy-data/update`, data })
  },

  // 删除能源数据
  deleteEnergyData: async (id: number) => {
    return await request.delete({ url: `/carbon/energy-data/delete?id=` + id })
  },

  /** 批量删除能源数据 */
  deleteEnergyDataList: async (ids: number[]) => {
    return await request.delete({ url: `/carbon/energy-data/delete-list?ids=${ids.join(',')}` })
  },

  // 导出能源数据 Excel
  exportEnergyData: async (params) => {
    return await request.download({ url: `/carbon/energy-data/export-excel`, params })
  },

// ==================== 子表（能源数据详情） ====================

  // 获得能源数据详情列表
  getEnergyDetailListByEnergyDataId: async (energyDataId) => {
    return await request.get({ url: `/carbon/energy-data/energy-detail/list-by-energy-data-id?energyDataId=` + energyDataId })
  },
}