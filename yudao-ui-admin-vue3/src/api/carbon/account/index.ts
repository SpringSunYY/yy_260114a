import request from '@/config/axios'
import type { Dayjs } from 'dayjs'

/** 碳排账户配置信息 */
export interface Account {
  id: number // 主键ID
  accountName?: string // 账户名称
  account?: string // 账户地址
  chainId?: string // 链编号
  kmsId?: string // KMS密钥
  accessId?: string // 访问编号
  accessKeyPath?: string // 访问密钥路径
  restUrl?: string // REST接口地址
  status?: number // 状态：0-禁用，1-启用
  defaultGas: number // 默认gas值
  configType?: string // 配置类型：KMS密钥托管、SELF非托管
  description: string // 描述
  metadata: string // 扩展配置
  lastUseTime: string | Dayjs // 最后使用时间
  totalDepositCount: number // 总存证次数
  successDepositCount: number // 成功存证次数
}

// 碳排账户配置 API
export const AccountApi = {
  // 查询碳排账户配置分页
  getAccountPage: async (params: any) => {
    return await request.get({ url: `/carbon/account/page`, params })
  },

  // 查询碳排账户配置详情
  getAccount: async (id: number) => {
    return await request.get({ url: `/carbon/account/get?id=` + id })
  },

  // 新增碳排账户配置
  createAccount: async (data: Account) => {
    return await request.post({ url: `/carbon/account/create`, data })
  },

  // 修改碳排账户配置
  updateAccount: async (data: Account) => {
    return await request.put({ url: `/carbon/account/update`, data })
  },

  // 删除碳排账户配置
  deleteAccount: async (id: number) => {
    return await request.delete({ url: `/carbon/account/delete?id=` + id })
  },

  /** 批量删除碳排账户配置 */
  deleteAccountList: async (ids: number[]) => {
    return await request.delete({ url: `/carbon/account/delete-list?ids=${ids.join(',')}` })
  },

  // 导出碳排账户配置 Excel
  exportAccount: async (params) => {
    return await request.download({ url: `/carbon/account/export-excel`, params })
  }
}
