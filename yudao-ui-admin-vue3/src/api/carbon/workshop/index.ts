import request from '@/config/axios'
import type { Dayjs } from 'dayjs'

/** 车间信息信息 */
export interface Workshop {
  id: number // 主键ID
  enterpriseId?: number // 企业ID
  enterpriseCode?: string // 统一信用代码
  workshopCode?: string // 车间编码
  workshopName?: string // 车间名称
  workshopType: string // 车间类型
  area: number // 车间面积（平方米）
  manager: string // 车间负责人
  phone: string // 联系电话
  location: string // 车间位置
  productionLineCount: number // 生产线数量
  employeeCount: number // 员工数量
  status: number // 状态: 1-正常 2-停产 3-检修 0-停用
  commissionDate: string | Dayjs // 投产日期
  description: string // 车间描述
}

// 车间信息 API
export const WorkshopApi = {
  // 查询车间信息分页
  getWorkshopPage: async (params: any) => {
    return await request.get({ url: `/carbon/workshop/page`, params })
  },

  // 查询车间信息详情
  getWorkshop: async (id: number) => {
    return await request.get({ url: `/carbon/workshop/get?id=` + id })
  },

  // 新增车间信息
  createWorkshop: async (data: Workshop) => {
    return await request.post({ url: `/carbon/workshop/create`, data })
  },

  // 修改车间信息
  updateWorkshop: async (data: Workshop) => {
    return await request.put({ url: `/carbon/workshop/update`, data })
  },

  // 删除车间信息
  deleteWorkshop: async (id: number) => {
    return await request.delete({ url: `/carbon/workshop/delete?id=` + id })
  },

  /** 批量删除车间信息 */
  deleteWorkshopList: async (ids: number[]) => {
    return await request.delete({ url: `/carbon/workshop/delete-list?ids=${ids.join(',')}` })
  },

  // 导出车间信息 Excel
  exportWorkshop: async (params) => {
    return await request.download({ url: `/carbon/workshop/export-excel`, params })
  }
}
