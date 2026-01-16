import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 车间碳排放汇总信息 */
export interface WorkshopEmission {
          id: number; // 主键ID
          enterpriseId: number; // 企业ID
          enterpriseCode?: string; // 企业统一社会信用代码
          enterpriseName?: string; // 企业名称
          workshopId: number; // 车间ID
          workshopCode?: string; // 车间编码
          reportDate: string | Dayjs; // 报告日期
          reportStartDate: string | Dayjs; // 报告开始日期
          reportEndDate: string | Dayjs; // 报告结束日期
          totalEmission?: number; // 总碳排放
          energyEmission: number; // 能源碳排放（吨CO2当量）
          materialEmission: number; // 物料碳排放（吨CO2当量）
          rawMaterialEmission: number; // 原材料碳排放（吨CO2当量）
          auxiliaryMaterialEmission: number; // 辅料碳排放（吨CO2当量）
          processEmission: number; // 过程碳排放（吨CO2当量）
          productionPlan: number; // 计划产量
          actualOutput: number; // 实际产量
          completionRate: number; // 计划完成率（%）
          qualifiedOutput: number; // 合格品产量
          qualifiedRate: number; // 合格率
          downtimeHours: number; // 停产时间
          equipmentCount: number; // 设备总数
          runningEquipment: number; // 运行设备数
          equipmentUtilization: number; // 设备利用率（%）
          avgLoadRate: number; // 平均负载率（%）
          dataSource: string; // 数据来源
          dataStatus: number; // 数据状态
          depositRecordId: number; // 存证记录ID
          depositStatus: number; // 存证状态
          remark: string; // 备注
          extData: string; // 扩展数据
  }

// 车间碳排放汇总 API
export const WorkshopEmissionApi = {
  // 查询车间碳排放汇总分页
  getWorkshopEmissionPage: async (params: any) => {
    return await request.get({ url: `/carbon/workshop-emission/page`, params })
  },

  // 查询车间碳排放汇总详情
  getWorkshopEmission: async (id: number) => {
    return await request.get({ url: `/carbon/workshop-emission/get?id=` + id })
  },

  // 新增车间碳排放汇总
  createWorkshopEmission: async (data: WorkshopEmission) => {
    return await request.post({ url: `/carbon/workshop-emission/create`, data })
  },

  // 修改车间碳排放汇总
  updateWorkshopEmission: async (data: WorkshopEmission) => {
    return await request.put({ url: `/carbon/workshop-emission/update`, data })
  },

  // 删除车间碳排放汇总
  deleteWorkshopEmission: async (id: number) => {
    return await request.delete({ url: `/carbon/workshop-emission/delete?id=` + id })
  },

  /** 批量删除车间碳排放汇总 */
  deleteWorkshopEmissionList: async (ids: number[]) => {
    return await request.delete({ url: `/carbon/workshop-emission/delete-list?ids=${ids.join(',')}` })
  },

  // 导出车间碳排放汇总 Excel
  exportWorkshopEmission: async (params) => {
    return await request.download({ url: `/carbon/workshop-emission/export-excel`, params })
  }
}