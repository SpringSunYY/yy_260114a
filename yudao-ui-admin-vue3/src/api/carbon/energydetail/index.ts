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

// 能源数据详情 API
export const EnergyDetailApi = {
  // 查询能源数据详情分页
  getEnergyDetailPage: async (params: any) => {
    return await request.get({ url: `/carbon/energy-detail/page`, params })
  },

  // 查询能源数据详情详情
  getEnergyDetail: async (id: number) => {
    return await request.get({ url: `/carbon/energy-detail/get?id=` + id })
  },

  // 新增能源数据详情
  createEnergyDetail: async (data: EnergyDetail) => {
    return await request.post({ url: `/carbon/energy-detail/create`, data })
  },

  // 修改能源数据详情
  updateEnergyDetail: async (data: EnergyDetail) => {
    return await request.put({ url: `/carbon/energy-detail/update`, data })
  },

  // 删除能源数据详情
  deleteEnergyDetail: async (id: number) => {
    return await request.delete({ url: `/carbon/energy-detail/delete?id=` + id })
  },

  /** 批量删除能源数据详情 */
  deleteEnergyDetailList: async (ids: number[]) => {
    return await request.delete({ url: `/carbon/energy-detail/delete-list?ids=${ids.join(',')}` })
  },

  // 导出能源数据详情 Excel
  exportEnergyDetail: async (params) => {
    return await request.download({ url: `/carbon/energy-detail/export-excel`, params })
  },
}