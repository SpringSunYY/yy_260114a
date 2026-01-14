import request from '@/config/axios'
import type { Dayjs } from 'dayjs'

/** 设备信息信息 */
export interface Equipment {
  id: number // 主键ID
  enterpriseId?: number // 企业ID
  enterpriseCode?: string // 统一信用代码
  workshopId: number // 所属车间ID
  workshopCode: string // 车间编码
  equipmentCode?: string // 设备编码
  equipmentName?: string // 设备名称
  equipmentType: string // 设备类型
  isKeyEquipment: boolean // 是否关键设备
  status: number // 状态: 1-正常 2-故障 3-维护 0-停用
  specifications: string // 设备规格
  manufacturer: string // 生产厂家
  model: string // 设备型号
  power: number // 额定功率（kW）
  installDate: string | Dayjs // 安装日期
  commissionDate: string | Dayjs // 投产日期
  annualRunningHours: number // 年运行小时数（h）
  carbonEmissionFactor: number // 碳排放因子（tCO₂e/kWh）
  dataSource: string // 数据来源
  blockHash: string // 上链哈希值
  chainStatus: number // 上链状态：0-未上链 1-已上链 2-上链失败
  chainTransactionId: string // 链上交易ID
  chainTime: string | Dayjs // 上链时间
}

// 设备信息 API
export const EquipmentApi = {
  // 查询设备信息分页
  getEquipmentPage: async (params: any) => {
    return await request.get({ url: `/carbon/equipment/page`, params })
  },

  // 查询设备信息详情
  getEquipment: async (id: number) => {
    return await request.get({ url: `/carbon/equipment/get?id=` + id })
  },

  // 新增设备信息
  createEquipment: async (data: Equipment) => {
    return await request.post({ url: `/carbon/equipment/create`, data })
  },

  // 修改设备信息
  updateEquipment: async (data: Equipment) => {
    return await request.put({ url: `/carbon/equipment/update`, data })
  },

  // 删除设备信息
  deleteEquipment: async (id: number) => {
    return await request.delete({ url: `/carbon/equipment/delete?id=` + id })
  },

  /** 批量删除设备信息 */
  deleteEquipmentList: async (ids: number[]) => {
    return await request.delete({ url: `/carbon/equipment/delete-list?ids=${ids.join(',')}` })
  },

  // 导出设备信息 Excel
  exportEquipment: async (params) => {
    return await request.download({ url: `/carbon/equipment/export-excel`, params })
  }
}
