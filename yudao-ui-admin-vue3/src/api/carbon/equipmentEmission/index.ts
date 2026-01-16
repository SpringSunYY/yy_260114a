import request from '@/config/axios'
import type { Dayjs } from 'dayjs';

/** 设备碳排放数据信息 */
export interface EquipmentEmission {
          id: number; // 主键ID
          enterpriseId: number; // 企业ID
          enterpriseCode?: string; // 企业统一社会信用代码
          enterpriseName?: string; // 企业名称
          workshopId: number; // 车间ID
          workshopCode?: string; // 车间编码
          equipmentId: number; // 设备ID
          equipmentCode?: string; // 设备编码
          equipmentName?: string; // 设备名称
          equipmentType?: string; // 设备类型
          reportDate: string | Dayjs; // 报告日期
          reportStartDate: string | Dayjs; // 报告开始日期
          reportEndDate: string | Dayjs; // 报告结束日期
          ratedPower: number; // 额定功率
          actualPower: number; // 实际功率
          loadRate: number; // 负载率
          operatingTemperature: number; // 运行温度
          operatingPressure: number; // 运行压力
          flowRate: number; // 流量
          vibration: number; // 振动值
          noiseLevel: number; // 噪声值
          energyConsumption?: number; // 能耗总量
          energyUnit?: string; // 能耗单位
          peakConsumption: number; // 尖峰时段能耗
          flatConsumption: number; // 平时段能耗
          valleyConsumption: number; // 谷时段能耗
          powerFactor: number; // 功率因数
          outputQuantity: number; // 产出数量
          outputUnit: string; // 产出单位
          goodQuantity: number; // 良品数量
          rejectQuantity: number; // 废品数量
          productionRate: number; // 生产效率
          specificEnergyConsumption: number; // 单位产出能耗
          energyEfficiency: number; // 能效比
          energyCost: number; // 能源成本
          unitEmission: number; // 单位产出碳排放
          dataSource: string; // 数据来源
          dataStatus: number; // 数据状态
          depositRecordId: number; // 存证记录
          depositStatus: number; // 存证状态
          remark: string; // 备注
          extData: string; // 扩展数据
  }

// 设备碳排放数据 API
export const EquipmentEmissionApi = {
  // 查询设备碳排放数据分页
  getEquipmentEmissionPage: async (params: any) => {
    return await request.get({ url: `/carbon/equipment-emission/page`, params })
  },

  // 查询设备碳排放数据详情
  getEquipmentEmission: async (id: number) => {
    return await request.get({ url: `/carbon/equipment-emission/get?id=` + id })
  },

  // 新增设备碳排放数据
  createEquipmentEmission: async (data: EquipmentEmission) => {
    return await request.post({ url: `/carbon/equipment-emission/create`, data })
  },

  // 修改设备碳排放数据
  updateEquipmentEmission: async (data: EquipmentEmission) => {
    return await request.put({ url: `/carbon/equipment-emission/update`, data })
  },

  // 删除设备碳排放数据
  deleteEquipmentEmission: async (id: number) => {
    return await request.delete({ url: `/carbon/equipment-emission/delete?id=` + id })
  },

  /** 批量删除设备碳排放数据 */
  deleteEquipmentEmissionList: async (ids: number[]) => {
    return await request.delete({ url: `/carbon/equipment-emission/delete-list?ids=${ids.join(',')}` })
  },

  // 导出设备碳排放数据 Excel
  exportEquipmentEmission: async (params) => {
    return await request.download({ url: `/carbon/equipment-emission/export-excel`, params })
  }
}