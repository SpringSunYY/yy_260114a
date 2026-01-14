import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 能源类型字典信息 */
export interface EnergyType {
          id: number; // 主键ID
          energyCode?: string; // 能源类型编码
          energyName?: string; // 能源类型名称
          energyUnit?: string; // 计量单位
          energyCategory: string; // 能源分类：electricity-电力，water-水，fuel-燃料，renewable-可再生能源
          coefficient?: number; // 转换为标准煤系数
          status?: number; // 状态：0-停用 1-启用
          sort: number; // 排序
          remark: string; // 备注
  }

// 能源类型字典 API
export const EnergyTypeApi = {
  // 查询能源类型字典分页
  getEnergyTypePage: async (params: any) => {
    return await request.get({ url: `/carbon/energy-type/page`, params })
  },

  // 查询能源类型字典详情
  getEnergyType: async (id: number) => {
    return await request.get({ url: `/carbon/energy-type/get?id=` + id })
  },

  // 新增能源类型字典
  createEnergyType: async (data: EnergyType) => {
    return await request.post({ url: `/carbon/energy-type/create`, data })
  },

  // 修改能源类型字典
  updateEnergyType: async (data: EnergyType) => {
    return await request.put({ url: `/carbon/energy-type/update`, data })
  },

  // 删除能源类型字典
  deleteEnergyType: async (id: number) => {
    return await request.delete({ url: `/carbon/energy-type/delete?id=` + id })
  },

  /** 批量删除能源类型字典 */
  deleteEnergyTypeList: async (ids: number[]) => {
    return await request.delete({ url: `/carbon/energy-type/delete-list?ids=${ids.join(',')}` })
  },

  // 导出能源类型字典 Excel
  exportEnergyType: async (params) => {
    return await request.download({ url: `/carbon/energy-type/export-excel`, params })
  },
}