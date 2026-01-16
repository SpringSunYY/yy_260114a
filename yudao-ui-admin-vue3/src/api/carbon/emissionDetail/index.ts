import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 碳排放明细信息 */
export interface EmissionDetail {
          id: number; // 主键ID
          enterpriseId?: number; // 企业ID
          enterpriseCode?: string; // 企业统一社会信用代码
          sourceType?: string; // 来源类型
          sourceId?: number; // 来源ID
          sourceCode?: number; // 来源编码
          emissionType?: string; // 排放类型编码
          reportDate: string | Dayjs; // 报告日期
          reportStartDate: string | Dayjs; // 周开始日期（冗余来源表）
          reportEndDate: string | Dayjs; // 周结束日期（冗余来源表）
          activityData: number; // 活动数据
          activityUnit: string; // 活动数据单位
          emissionFactor: number; // 排放因子
          emissionAmount?: number; // 排放量
          calculationMethod: string; // 计算方法
          dataSource: string; // 数据来源
          dataQuality: number; // 数据质量等级: 1-高 2-中 3-低
          verificationStatus: number; // 核查状态
          dataStatus: number; // 数据状态
          depositRecordId: number; // 存证记录ID
          depositStatus: number; // 存证状态
          remark: string; // 备注
          extData: string; // 扩展数据
  }

// 碳排放明细 API
export const EmissionDetailApi = {
  // 查询碳排放明细分页
  getEmissionDetailPage: async (params: any) => {
    return await request.get({ url: `/carbon/emission-detail/page`, params })
  },

  // 查询碳排放明细详情
  getEmissionDetail: async (id: number) => {
    return await request.get({ url: `/carbon/emission-detail/get?id=` + id })
  },

  // 新增碳排放明细
  createEmissionDetail: async (data: EmissionDetail) => {
    return await request.post({ url: `/carbon/emission-detail/create`, data })
  },

  // 修改碳排放明细
  updateEmissionDetail: async (data: EmissionDetail) => {
    return await request.put({ url: `/carbon/emission-detail/update`, data })
  },

  // 删除碳排放明细
  deleteEmissionDetail: async (id: number) => {
    return await request.delete({ url: `/carbon/emission-detail/delete?id=` + id })
  },

  /** 批量删除碳排放明细 */
  deleteEmissionDetailList: async (ids: number[]) => {
    return await request.delete({ url: `/carbon/emission-detail/delete-list?ids=${ids.join(',')}` })
  },

  // 导出碳排放明细 Excel
  exportEmissionDetail: async (params) => {
    return await request.download({ url: `/carbon/emission-detail/export-excel`, params })
  }
}