import request from '@/config/axios'
import type { Dayjs } from 'dayjs'

/** 物料基础信息信息 */
export interface Material {
  id: number // 主键ID
  enterpriseId?: number // 企业ID
  enterpriseCode?: string // 统一信用代码
  materialCode?: string // 物料编码
  materialName?: string // 物料名称
  materialType?: string // 物料类型: RAW-原材料 AUX-辅料
  emissionTypeCode?: string // 排放类型编码
  specifications: string // 物料规格
  unit: string // 计量单位
  defaultEmissionFactor: number // 默认排放因子
  supplier: string // 供应商
  purchasePrice: number // 采购价格（元/单位）
  storageLocation: string // 存储位置
  safetyStock: number // 安全库存
  status: number // 状态: 1-正常 0-停用
  remark: string // 备注
}

// 物料基础信息 API
export const MaterialApi = {
  // 查询物料基础信息分页
  getMaterialPage: async (params: any) => {
    return await request.get({ url: `/carbon/material/page`, params })
  },

  // 查询物料基础信息详情
  getMaterial: async (id: number) => {
    return await request.get({ url: `/carbon/material/get?id=` + id })
  },

  // 新增物料基础信息
  createMaterial: async (data: Material) => {
    return await request.post({ url: `/carbon/material/create`, data })
  },

  // 修改物料基础信息
  updateMaterial: async (data: Material) => {
    return await request.put({ url: `/carbon/material/update`, data })
  },

  // 删除物料基础信息
  deleteMaterial: async (id: number) => {
    return await request.delete({ url: `/carbon/material/delete?id=` + id })
  },

  /** 批量删除物料基础信息 */
  deleteMaterialList: async (ids: number[]) => {
    return await request.delete({ url: `/carbon/material/delete-list?ids=${ids.join(',')}` })
  },

  // 导出物料基础信息 Excel
  exportMaterial: async (params) => {
    return await request.download({ url: `/carbon/material/export-excel`, params })
  }
}
