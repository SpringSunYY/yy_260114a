import request from '@/config/axios'
import type { Dayjs } from 'dayjs'
import { EmissionDetail } from '@/api/carbon/emissionDetail'

/** 企业碳排放数据信息 */
export interface EnterpriseEmission {
  id: number // 主键ID
  enterpriseId: number // 企业ID
  enterpriseCode?: string // 企业统一社会信用代码
  enterpriseName?: string // 企业名称
  reportDate: string | Dayjs // 报告日期
  reportStartDate: string | Dayjs // 报告开始日期
  reportEndDate: string | Dayjs // 报告结束日期
  totalEmission?: number // 总碳排放
  energyEmission: number // 能源碳排放（吨CO2当量）
  materialEmission: number // 物料碳排放（吨CO2当量）
  rawMaterialEmission: number // 原材料碳排放
  auxiliaryMaterialEmission: number // 辅料碳排放
  processEmission: number // 过程碳排放（吨CO2当量）
  calculationMethod: string // 计算方法
  totalOutputValue: number // 工业总产值（万元）
  addedValue: number // 工业增加值（万元）
  totalEmployees: number // 职工总数
  totalFloorArea: number // 建筑面积
  quotaAllocation: number // 配额分配量
  quotaConsumption: number // 配额消耗量
  quotaBalance: number // 配额结余
  dataSource: string // 数据来源
  dataQuality: number // 数据质量等级: 1-高 2-中 3-低
  dataStatus: number // 数据状态
  depositRecordId: number // 存证记录ID
  depositStatus: number // 存证状态
  remark: string // 备注
  extData: string // 扩展数据
  emissionDetails?: EmissionDetail[]
}

// 企业碳排放数据 API
export const EnterpriseEmissionApi = {
  // 查询企业碳排放数据分页
  getEnterpriseEmissionPage: async (params: any) => {
    return await request.get({ url: `/carbon/enterprise-emission/page`, params })
  },

  // 查询企业碳排放数据详情
  getEnterpriseEmission: async (id: number) => {
    return await request.get({ url: `/carbon/enterprise-emission/get?id=` + id })
  },

  // 新增企业碳排放数据
  createEnterpriseEmission: async (data: EnterpriseEmission) => {
    return await request.post({ url: `/carbon/enterprise-emission/create`, data })
  },

  // 修改企业碳排放数据
  updateEnterpriseEmission: async (data: EnterpriseEmission) => {
    return await request.put({ url: `/carbon/enterprise-emission/update`, data })
  },

  // 删除企业碳排放数据
  deleteEnterpriseEmission: async (id: number) => {
    return await request.delete({ url: `/carbon/enterprise-emission/delete?id=` + id })
  },

  /** 批量删除企业碳排放数据 */
  deleteEnterpriseEmissionList: async (ids: number[]) => {
    return await request.delete({
      url: `/carbon/enterprise-emission/delete-list?ids=${ids.join(',')}`
    })
  },

  // 导出企业碳排放数据 Excel
  exportEnterpriseEmission: async (params) => {
    return await request.download({ url: `/carbon/enterprise-emission/export-excel`, params })
  },

  // 企业碳排放数据上链
  depositEnterpriseEmission: async (id) => {
    return await request.post({ url: `/carbon/enterprise-emission/deposit?id=` + id })
  }
}
