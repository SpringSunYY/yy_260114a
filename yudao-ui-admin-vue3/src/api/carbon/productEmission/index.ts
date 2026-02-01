import request from '@/config/axios'
import type { Dayjs } from 'dayjs'
import { EmissionDetail } from '@/api/carbon/emissionDetail'

/** 产品碳排放数据信息 */
export interface ProductEmission {
  id: number // 主键ID
  enterpriseId: number // 企业ID
  enterpriseCode?: string // 企业统一社会信用代码
  enterpriseName?: string // 企业名称
  productId: number // 产品ID
  productCode?: string // 产品编码
  productName?: string // 产品名称
  productSpec: string // 产品规格
  productModel: string // 产品型号
  productCategory: string // 产品类别
  reportDate: string | Dayjs // 上报日期
  reportStartDate: string | Dayjs
  reportEndDate: string | Dayjs
  productionBatch: string // 生产批次
  productionDate: string | Dayjs // 生产日期
  rawMaterialEmission: number // 原材料阶段排放
  productionEmission: number // 生产阶段排放
  transportEmission: number // 运输阶段排放
  usePhaseEmission: number // 使用阶段排放
  endOfLifeEmission: number // 废弃处置排放
  materialEmission: number // 材料碳排放
  energyEmission: number // 能源碳排放
  processEmission: number // 过程碳排放
  transportationEmission: number // 运输碳排放
  packagingEmission: number // 包装碳排放
  wasteEmission: number // 废弃物处理排放
  productWeight: number // 产品重量（kg）
  weightUnit: string // 重量单位
  productVolume: number // 产品体积（m³）
  serviceLife: number // 使用寿命（年）
  functionalUnit: string // 功能单位
  functionalQuantity: number // 功能单位数量
  productionQuantity: number // 生产数量
  qualifiedQuantity: number // 合格品数量
  productionDuration: number // 生产时长（小时）
  productionWorkshop: string // 生产车间
  productionLine: string // 生产线
  calculationMethod: string // 计算方法
  calculationStandard: string // 计算标准
  dataCutoff: string // 数据取舍规则
  allocationMethod: string // 分配方法
  systemBoundary: string // 系统边界描述
  remark: string // 备注
  dataStatus: number // 数据状态
  depositRecordId: number // 存证记录ID
  depositStatus: number // 存证状态
  emissionDetails?: EmissionDetail[]
}

// 产品碳排放数据 API
export const ProductEmissionApi = {
  // 查询产品碳排放数据分页
  getProductEmissionPage: async (params: any) => {
    return await request.get({ url: `/carbon/product-emission/page`, params })
  },

  // 查询产品碳排放数据详情
  getProductEmission: async (id: number) => {
    return await request.get({ url: `/carbon/product-emission/get?id=` + id })
  },

  // 新增产品碳排放数据
  createProductEmission: async (data: ProductEmission) => {
    return await request.post({ url: `/carbon/product-emission/create`, data })
  },

  // 修改产品碳排放数据
  updateProductEmission: async (data: ProductEmission) => {
    return await request.put({ url: `/carbon/product-emission/update`, data })
  },

  // 删除产品碳排放数据
  deleteProductEmission: async (id: number) => {
    return await request.delete({ url: `/carbon/product-emission/delete?id=` + id })
  },

  /** 批量删除产品碳排放数据 */
  deleteProductEmissionList: async (ids: number[]) => {
    return await request.delete({
      url: `/carbon/product-emission/delete-list?ids=${ids.join(',')}`
    })
  },

  // 导出产品碳排放数据 Excel
  exportProductEmission: async (params) => {
    return await request.download({ url: `/carbon/product-emission/export-excel`, params })
  },

  // 产品碳排放数据上链
  depositProductEmission: async (id) => {
    return await request.post({ url: `/carbon/workshop-emission/deposit?id=` + id })
  }
}
