import request from '@/config/axios'
import type { Dayjs } from 'dayjs'

/** 蚂蚁链存证记录信息 */
export interface Record {
  id: number // 主键ID
  bizType?: string // 业务类型：CONTRACT合同、INVOICE发票、CERTIFICATE证书等
  bizId?: string // 业务编号
  bizNo: string // 业务流水号
  orderId?: string // 蚂蚁链订单ID，唯一索引
  txHash: string // 交易哈希
  chainId?: string // 链ID
  account?: string // 账户名
  kmsId?: string // KMS密钥ID
  depositContent: string // 原始存证内容（加密存储）
  contentHash?: string // 内容哈希值，用于校验
  fileKey: string // 文件存储路径/键（如OSS key）
  fileHash: string // 文件哈希值
  depositStatus?: number // 存证状态：0-待存证，1-存证中，2-存证成功，3-存证失败
  verifyStatus?: number // 验证状态：0-未验证，1-验证通过，2-验证失败
  blockNumber: number // 区块高度
  blockTime: string | Dayjs // 区块时间
  gasUsed: number // gas消耗
  resultCode: number // 结果码
  execCode: number // 执行代码
  txFinish: boolean // 交易是否完成
  txSuccess: boolean // 交易是否成功
  txErrorMsg: string // 交易错误信息
  depositTime?: string | Dayjs // 存证时间（业务时间）
  chainTime: string | Dayjs // 上链时间
  verifyTime: string | Dayjs // 验证时间
  metadata: string // 扩展元数据
}

// 蚂蚁链存证记录 API
export const RecordApi = {
  // 查询蚂蚁链存证记录分页
  getRecordPage: async (params: any) => {
    return await request.get({ url: `/deposit/record/page`, params })
  },

  // 查询蚂蚁链存证记录详情
  getRecord: async (id: number) => {
    return await request.get({ url: `/deposit/record/get?id=` + id })
  },

  // 新增蚂蚁链存证记录
  createRecord: async (data: Record) => {
    return await request.post({ url: `/deposit/record/create`, data })
  },

  // 修改蚂蚁链存证记录
  updateRecord: async (data: Record) => {
    return await request.put({ url: `/deposit/record/update`, data })
  },

  // 删除蚂蚁链存证记录
  deleteRecord: async (id: number) => {
    return await request.delete({ url: `/deposit/record/delete?id=` + id })
  },

  /** 批量删除蚂蚁链存证记录 */
  deleteRecordList: async (ids: number[]) => {
    return await request.delete({ url: `/deposit/record/delete-list?ids=${ids.join(',')}` })
  },

  // 导出蚂蚁链存证记录 Excel
  exportRecord: async (params) => {
    return await request.download({ url: `/deposit/record/export-excel`, params })
  },

  // 数据上链
  upperChain: async (id: number) => {
    return await request.post({ url: `/deposit/record/upper-chain?id=` + id })
  },

  // 查询上链交易信息
  queryTransaction: async (hash: string) => {
    return await request.post({ url: `/deposit/record/query-transaction?hash=` + hash })
  },

  // 查询上链信息
  queryChain: async (hash: string) => {
    return await request.post({ url: `/deposit/record/query-chain?hash=` + hash })
  },

  // 查询上链交易回执
  queryReceipt: async (hash: string) => {
    return await request.post({ url: `/deposit/record/query-receipt?hash=` + hash })
  }
}
