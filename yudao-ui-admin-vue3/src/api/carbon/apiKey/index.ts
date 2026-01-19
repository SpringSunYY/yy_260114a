import request from '@/config/axios'

/** APIKEY信息信息 */
export interface ApiKey {
  id: number; // 编号
  name?: string; // 名称
  apiKey?: string; // APIKEY
  status?: string; // 状态
  remark: string; // 备注
}

export interface ApiKeyResetSecretAccessKey {
  id: number // 编号
  name?: string;
  secretAccessKey?: string // sk
}

// APIKEY信息 API
export const ApiKeyApi = {
  // 查询APIKEY信息分页
  getApiKeyPage: async (params: any) => {
    return await request.get({ url: `/carbon/api-key/page`, params })
  },

  // 查询APIKEY信息详情
  getApiKey: async (id: number) => {
    return await request.get({ url: `/carbon/api-key/get?id=` + id })
  },

  // 新增APIKEY信息
  createApiKey: async (data: ApiKey) => {
    return await request.post({ url: `/carbon/api-key/create`, data })
  },

  // 修改APIKEY信息
  updateApiKey: async (data: ApiKey) => {
    return await request.put({ url: `/carbon/api-key/update`, data })
  },

  //重置sk
  resetSecretAccessKey: async (data: ApiKeyResetSecretAccessKey) => {
    return await request.put({ url: `/carbon/api-key/reset`, data })
  },

  // 删除APIKEY信息
  deleteApiKey: async (id: number) => {
    return await request.delete({ url: `/carbon/api-key/delete?id=` + id })
  },

  /** 批量删除APIKEY信息 */
  deleteApiKeyList: async (ids: number[]) => {
    return await request.delete({ url: `/carbon/api-key/delete-list?ids=${ids.join(',')}` })
  },

  // 导出APIKEY信息 Excel
  exportApiKey: async (params) => {
    return await request.download({ url: `/carbon/api-key/export-excel`, params })
  }
}
