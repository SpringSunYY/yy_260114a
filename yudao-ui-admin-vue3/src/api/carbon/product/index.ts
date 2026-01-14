import request from '@/config/axios'
import type { Dayjs } from 'dayjs'

/** 产品-物料关联信息 */
export interface ProductMaterial {
  id: number // 主键ID
  enterpriseId?: number // 企业ID
  productId?: number // 产品ID
  materialId?: number // 物料ID
  materialType?: string // 物料类型: RAW-原材料 AUX-辅料
  materialUsage?: number // 单件产品物料用量
  wasteRate: number // 废料率
  isMainMaterial: boolean // 是否主要物料
  processStage: string // 使用工序阶段
  remark: string // 备注
}

/** 产品信息信息 */
export interface Product {
  id: number // 主键ID
  enterpriseId?: number // 企业ID
  enterpriseCode?: string // 统一信用代码
  productCode?: string // 产品编码
  productName?: string // 产品名称
  productType: string // 产品类型
  materialType: string // 材料类型
  specifications: string // 产品规格
  unit: string // 计量单位
  productionProcess: string // 生产工艺流程
  status: number // 状态: 1-正常 0-停用
  productmaterials?: ProductMaterial[]
}

// 产品信息 API
export const ProductApi = {
  // 查询产品信息分页
  getProductPage: async (params: any) => {
    return await request.get({ url: `/carbon/product/page`, params })
  },

  // 查询产品信息详情
  getProduct: async (id: number) => {
    return await request.get({ url: `/carbon/product/get?id=` + id })
  },

  // 新增产品信息
  createProduct: async (data: Product) => {
    return await request.post({ url: `/carbon/product/create`, data })
  },

  // 修改产品信息
  updateProduct: async (data: Product) => {
    return await request.put({ url: `/carbon/product/update`, data })
  },

  // 删除产品信息
  deleteProduct: async (id: number) => {
    return await request.delete({ url: `/carbon/product/delete?id=` + id })
  },

  /** 批量删除产品信息 */
  deleteProductList: async (ids: number[]) => {
    return await request.delete({ url: `/carbon/product/delete-list?ids=${ids.join(',')}` })
  },

  // 导出产品信息 Excel
  exportProduct: async (params) => {
    return await request.download({ url: `/carbon/product/export-excel`, params })
  },

  // ==================== 子表（产品-物料关联） ====================

  // 获得产品-物料关联列表
  getProductMaterialListByProductId: async (productId) => {
    return await request.get({
      url: `/carbon/product/product-material/list-by-product-id?productId=` + productId
    })
  }
}
