import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 碳排企业信息信息 */
export interface Enterprise {
          id: number; // 企业ID
          code?: string; // 统一社会信用代码
          name?: string; // 企业名称
          industryCode: string; // 行业代码
          area?: number; // 所在地区（省市县三级）
          address: string; // 详细地址
          contactPerson: string; // 联系人
          contactPhone: string; // 联系电话
          email: string; // 邮箱
          status: number; // 状态: 1-正常 0-停用
  }

// 碳排企业信息 API
export const EnterpriseApi = {
  // 查询碳排企业信息分页
  getEnterprisePage: async (params: any) => {
    return await request.get({ url: `/carbon/enterprise/page`, params })
  },

  // 查询碳排企业信息详情
  getEnterprise: async (id: number) => {
    return await request.get({ url: `/carbon/enterprise/get?id=` + id })
  },

  // 新增碳排企业信息
  createEnterprise: async (data: Enterprise) => {
    return await request.post({ url: `/carbon/enterprise/create`, data })
  },

  // 修改碳排企业信息
  updateEnterprise: async (data: Enterprise) => {
    return await request.put({ url: `/carbon/enterprise/update`, data })
  },

  // 删除碳排企业信息
  deleteEnterprise: async (id: number) => {
    return await request.delete({ url: `/carbon/enterprise/delete?id=` + id })
  },

  /** 批量删除碳排企业信息 */
  deleteEnterpriseList: async (ids: number[]) => {
    return await request.delete({ url: `/carbon/enterprise/delete-list?ids=${ids.join(',')}` })
  },

  // 导出碳排企业信息 Excel
  exportEnterprise: async (params) => {
    return await request.download({ url: `/carbon/enterprise/export-excel`, params })
  },
}