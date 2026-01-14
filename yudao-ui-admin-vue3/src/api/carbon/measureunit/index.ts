import request from '@/config/axios'
import type { Dayjs } from 'dayjs'

/** 计量单位信息 */
export interface MeasureUnit {
  id: number // 单位ID
  measureCode?: string // 单位编码
  measureName?: string // 单位名称
  primaryFlag?: number // 是否是主单位
  primaryId: number // 主单位ID
  changeRate: number // 与主单位换算比例
  enableFlag?: number // 是否启用
  remark: string // 备注
  attr1: string // 预留字段1
  attr2: string // 预留字段2
  attr3: number // 预留字段3
  attr4: number // 预留字段4
}

// 计量单位 API
export const MeasureUnitApi = {
  // 查询计量单位分页
  getMeasureUnitPage: async (params: any) => {
    return await request.get({ url: `/carbon/measure-unit/page`, params })
  },

  // 查询计量单位详情
  getMeasureUnit: async (id: number) => {
    return await request.get({ url: `/carbon/measure-unit/get?id=` + id })
  },

  // 新增计量单位
  createMeasureUnit: async (data: MeasureUnit) => {
    return await request.post({ url: `/carbon/measure-unit/create`, data })
  },

  // 修改计量单位
  updateMeasureUnit: async (data: MeasureUnit) => {
    return await request.put({ url: `/carbon/measure-unit/update`, data })
  },

  // 删除计量单位
  deleteMeasureUnit: async (id: number) => {
    return await request.delete({ url: `/carbon/measure-unit/delete?id=` + id })
  },

  /** 批量删除计量单位 */
  deleteMeasureUnitList: async (ids: number[]) => {
    return await request.delete({ url: `/carbon/measure-unit/delete-list?ids=${ids.join(',')}` })
  },

  // 导出计量单位 Excel
  exportMeasureUnit: async (params) => {
    return await request.download({ url: `/carbon/measure-unit/export-excel`, params })
  }
}
