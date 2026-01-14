import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 产品-物料关联信息 */
export interface ProductMaterial {
          id: number; // 主键ID
          enterpriseId?: number; // 企业ID
          productId?: number; // 产品ID
          materialId?: number; // 物料ID
          materialType?: string; // 物料类型: RAW-原材料 AUX-辅料
          materialUsage?: number; // 单件产品物料用量
          wasteRate: number; // 废料率
          isMainMaterial: boolean; // 是否主要物料
          processStage: string; // 使用工序阶段
          remark: string; // 备注
  }

// 产品-物料关联 API
export const ProductMaterialApi = {
  // 查询产品-物料关联分页
  getProductMaterialPage: async (params: any) => {
    return await request.get({ url: `/carbon/product-material/page`, params })
  },

  // 查询产品-物料关联详情
  getProductMaterial: async (id: number) => {
    return await request.get({ url: `/carbon/product-material/get?id=` + id })
  },

  // 新增产品-物料关联
  createProductMaterial: async (data: ProductMaterial) => {
    return await request.post({ url: `/carbon/product-material/create`, data })
  },

  // 修改产品-物料关联
  updateProductMaterial: async (data: ProductMaterial) => {
    return await request.put({ url: `/carbon/product-material/update`, data })
  },

  // 删除产品-物料关联
  deleteProductMaterial: async (id: number) => {
    return await request.delete({ url: `/carbon/product-material/delete?id=` + id })
  },

  /** 批量删除产品-物料关联 */
  deleteProductMaterialList: async (ids: number[]) => {
    return await request.delete({ url: `/carbon/product-material/delete-list?ids=${ids.join(',')}` })
  },

  // 导出产品-物料关联 Excel
  exportProductMaterial: async (params) => {
    return await request.download({ url: `/carbon/product-material/export-excel`, params })
  },
}