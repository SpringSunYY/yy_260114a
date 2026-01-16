import request from '@/config/axios'

/** 碳排放类型配置信息 */
export interface EmissionType {
          id: number; // 主键ID
          typeCode?: string; // 排放类型编码
          typeName?: string; // 排放类型名称
          parentCode: string; // 父级类型编码
          levelType: number; // 适用层级
          unit: string; // 单位
          description: string; // 描述
          calculationFormula: string; // 计算公式
          isDeleted?: boolean; // 是否删除
  }

// 碳排放类型配置 API
export const EmissionTypeApi = {
  // 查询碳排放类型配置分页
  getEmissionTypePage: async (params: any) => {
    return await request.get({ url: `/carbon/emission-type/page`, params })
  },

  // 查询碳排放类型配置详情
  getEmissionType: async (id: number) => {
    return await request.get({ url: `/carbon/emission-type/get?id=` + id })
  },

  // 新增碳排放类型配置
  createEmissionType: async (data: EmissionType) => {
    return await request.post({ url: `/carbon/emission-type/create`, data })
  },

  // 修改碳排放类型配置
  updateEmissionType: async (data: EmissionType) => {
    return await request.put({ url: `/carbon/emission-type/update`, data })
  },

  // 删除碳排放类型配置
  deleteEmissionType: async (id: number) => {
    return await request.delete({ url: `/carbon/emission-type/delete?id=` + id })
  },

  /** 批量删除碳排放类型配置 */
  deleteEmissionTypeList: async (ids: number[]) => {
    return await request.delete({ url: `/carbon/emission-type/delete-list?ids=${ids.join(',')}` })
  },

  // 导出碳排放类型配置 Excel
  exportEmissionType: async (params) => {
    return await request.download({ url: `/carbon/emission-type/export-excel`, params })
  }
}
