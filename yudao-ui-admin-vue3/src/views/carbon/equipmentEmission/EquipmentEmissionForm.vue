<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible" :width="800">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="120px"
      v-loading="formLoading"
    >
      <el-row :gutter="20">
        <!-- <el-col :span="12">
          <el-form-item label="企业ID" prop="enterpriseId">
            <el-input v-model="formData.enterpriseId" placeholder="请输入企业ID" />
          </el-form-item>
        </el-col> -->

        <!-- <el-col :span="12">
          <el-form-item label="车间ID" prop="workshopId">
            <el-input v-model="formData.workshopId" placeholder="请输入车间ID" />
          </el-form-item>
        </el-col> -->
        <el-col :span="12">
          <el-form-item label="车间编码" prop="workshopCode">
            <el-input v-model="formData.workshopCode" placeholder="请输入车间编码" />
          </el-form-item>
        </el-col>
        <!-- <el-col :span="12">
          <el-form-item label="设备ID" prop="equipmentId">
            <el-input v-model="formData.equipmentId" placeholder="请输入设备ID" />
          </el-form-item>
        </el-col> -->
        <el-col :span="12">
          <el-form-item label="设备编码" prop="equipmentCode">
            <el-input v-model="formData.equipmentCode" placeholder="请输入设备编码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="设备名称" prop="equipmentName">
            <el-input v-model="formData.equipmentName" placeholder="请输入设备名称" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="设备类型" prop="equipmentType">
            <el-input v-model="formData.equipmentType" placeholder="请输入设备类型" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="企业名称" prop="enterpriseName">
            <el-input v-model="formData.enterpriseName" placeholder="请输入企业名称" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="社会信用代码" prop="enterpriseCode">
            <el-input v-model="formData.enterpriseCode" placeholder="请输入企业统一社会信用代码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="上报日期" prop="reportDate">
            <el-date-picker
              v-model="formData.reportDate"
              type="date"
              value-format="x"
              placeholder="选择上报日期"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="报告日期" prop="reportRange">
            <el-date-picker
              v-model="reportRange"
              type="daterange"
              value-format="x"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
            />
          </el-form-item>
        </el-col>
        <!-- <el-col :span="12">
          <el-form-item label="开始日期" prop="reportStartDate">
            <el-date-picker
              v-model="formData.reportStartDate"
              type="date"
              value-format="x"
              placeholder="选择开始日期"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="结束日期" prop="reportEndDate">
            <el-date-picker
              v-model="formData.reportEndDate"
              type="date"
              value-format="x"
              placeholder="选择结束日期"
            />
          </el-form-item>
        </el-col> -->
        <el-col :span="12">
          <el-form-item label="额定功率" prop="ratedPower">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.ratedPower"
              placeholder="请输入额定功率"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="实际功率" prop="actualPower">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.actualPower"
              placeholder="请输入实际功率"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="负载率" prop="loadRate">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.loadRate"
              placeholder="请输入负载率"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="运行温度" prop="operatingTemperature">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.operatingTemperature"
              placeholder="请输入运行温度"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="运行压力" prop="operatingPressure">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.operatingPressure"
              placeholder="请输入运行压力"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="流量" prop="flowRate">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.flowRate"
              placeholder="请输入流量"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="振动值" prop="vibration">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.vibration"
              placeholder="请输入振动值"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="噪声值" prop="noiseLevel">
            <el-input-number
              :precision="2"
              style="width: 100%"
              v-model="formData.noiseLevel"
              placeholder="请输入噪声值"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="能耗总量" prop="energyConsumption">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.energyConsumption"
              placeholder="请输入能耗总量"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="能耗单位" prop="energyUnit">
            <el-input v-model="formData.energyUnit" placeholder="请输入能耗单位" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="尖峰时段能耗" prop="peakConsumption">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.peakConsumption"
              placeholder="请输入尖峰时段能耗"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="平时段能耗" prop="flatConsumption">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.flatConsumption"
              placeholder="请输入平时段能耗"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="谷时段能耗" prop="valleyConsumption">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.valleyConsumption"
              placeholder="请输入谷时段能耗"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="功率因数" prop="powerFactor">
            <el-input-number
              :controls="false"
              :precision="2"
              style="width: 100%"
              v-model="formData.powerFactor"
              placeholder="请输入功率因数"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="产出数量" prop="outputQuantity">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.outputQuantity"
              placeholder="请输入产出数量"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="产出单位" prop="outputUnit">
            <el-input v-model="formData.outputUnit" placeholder="请输入产出单位" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="良品数量" prop="goodQuantity">
            <el-input-number
              style="width: 100%"
              v-model="formData.goodQuantity"
              placeholder="请输入良品数量"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="废品数量" prop="rejectQuantity">
            <el-input-number
              style="width: 100%"
              v-model="formData.rejectQuantity"
              placeholder="请输入废品数量"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="生产效率" prop="productionRate">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.productionRate"
              placeholder="请输入生产效率"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="单位产出能耗" prop="specificEnergyConsumption">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.specificEnergyConsumption"
              placeholder="请输入单位产出能耗"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="能效比" prop="energyEfficiency">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.energyEfficiency"
              placeholder="请输入能效比"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="能源成本" prop="energyCost">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.energyCost"
              placeholder="请输入能源成本"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="单位产出碳排放" prop="unitEmission">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.unitEmission"
              placeholder="请输入单位产出碳排放"
            />
          </el-form-item>
        </el-col>
        <!-- <el-col :span="12">
          <el-form-item label="数据来源" prop="dataSource">
            <el-input v-model="formData.dataSource" placeholder="请输入数据来源" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="数据状态" prop="dataStatus">
            <el-select v-model="formData.dataStatus" placeholder="请选择数据状态">
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_DATA_STATUS)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="存证记录" prop="depositRecordId">
            <el-input v-model="formData.depositRecordId" placeholder="请输入存证记录" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="存证状态" prop="depositStatus">
            <el-select v-model="formData.depositStatus" placeholder="请选择存证状态">
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.CHAIN_DEPOSIT_STATUS)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col> -->
        <el-col :span="24">
          <el-form-item label="扩展数据" prop="extData">
            <el-input type="textarea" v-model="formData.extData" placeholder="请输入扩展数据" />
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="备注" prop="remark">
            <el-input type="textarea" v-model="formData.remark" placeholder="请输入备注" />
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
    <!-- 子表的表单 -->
    <el-tabs v-model="subTabsName">
      <el-tab-pane label="碳排放明细" name="emissionDetail">
        <EmissionDetailSourceForm
          ref="emissionDetailSourceFormRef"
          :source-id="formData.id"
          source-type="EQUIPMENT"
          :source-code="formData.equipmentCode"
        />
      </el-tab-pane>
    </el-tabs>
    <template #footer>
      <el-button @click="submitForm" type="primary" :disabled="formLoading">确 定</el-button>
      <el-button @click="dialogVisible = false">取 消</el-button>
    </template>
  </Dialog>
</template>
<script setup lang="ts">
import { getIntDictOptions, DICT_TYPE } from '@/utils/dict'
import { EquipmentEmissionApi, EquipmentEmission } from '@/api/carbon/equipmentEmission'
import EmissionDetailSourceForm from '@/views/carbon/emissionDetail/components/EmissionDetailSourceForm.vue'

/** 设备碳排放数据 表单 */
defineOptions({ name: 'EquipmentEmissionForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  id: undefined,
  workshopCode: undefined,
  equipmentId: undefined,
  equipmentCode: undefined,
  equipmentName: undefined,
  equipmentType: undefined,
  enterpriseId: undefined,
  enterpriseCode: undefined,
  enterpriseName: undefined,
  workshopId: undefined,
  reportDate: undefined,
  reportRange: undefined,
  reportStartDate: undefined,
  reportEndDate: undefined,
  ratedPower: undefined,
  actualPower: undefined,
  loadRate: undefined,
  operatingTemperature: undefined,
  operatingPressure: undefined,
  flowRate: undefined,
  vibration: undefined,
  noiseLevel: undefined,
  energyConsumption: undefined,
  energyUnit: undefined,
  peakConsumption: undefined,
  flatConsumption: undefined,
  valleyConsumption: undefined,
  powerFactor: undefined,
  outputQuantity: undefined,
  outputUnit: undefined,
  goodQuantity: undefined,
  rejectQuantity: undefined,
  productionRate: undefined,
  specificEnergyConsumption: undefined,
  energyEfficiency: undefined,
  energyCost: undefined,
  unitEmission: undefined,
  dataSource: undefined,
  dataStatus: undefined,
  depositRecordId: undefined,
  depositStatus: undefined,
  remark: undefined,
  extData: undefined
})
const formRules = reactive({
  enterpriseCode: [{ required: true, message: '企业统一社会信用代码不能为空', trigger: 'blur' }],
  enterpriseName: [{ required: true, message: '企业名称不能为空', trigger: 'blur' }],
  workshopCode: [{ required: true, message: '车间编码不能为空', trigger: 'blur' }],
  equipmentCode: [{ required: true, message: '设备编码不能为空', trigger: 'blur' }],
  equipmentName: [{ required: true, message: '设备名称不能为空', trigger: 'blur' }],
  equipmentType: [{ required: true, message: '设备类型不能为空', trigger: 'blur' }],
  energyConsumption: [{ required: true, message: '能耗总量不能为空', trigger: 'blur' }],
  reportDate: [{ required: true, message: '上报日期不能为空', trigger: 'blur' }],
  reportRange: [
    {
      required: true,
      validator: (rule: any, value: any) => {
        if (!value || !Array.isArray(value) || value.length !== 2 || !value[0] || !value[1]) {
          return Promise.reject(new Error('报告日期不能为空'))
        }
        return Promise.resolve()
      },
      trigger: 'change'
    }
  ],
  energyUnit: [{ required: true, message: '能耗单位不能为空', trigger: 'blur' }]
})
const formRef = ref() // 表单 Ref
/** 子表的表单 */
const subTabsName = ref('emissionDetail')
const emissionDetailSourceFormRef = ref()

/** 打开弹窗 */
const open = async (type: string, id?: number) => {
  dialogVisible.value = true
  dialogTitle.value = t('action.' + type)
  formType.value = type
  resetForm()
  // 修改时，设置数据
  if (id) {
    formLoading.value = true
    try {
      formData.value = await EquipmentEmissionApi.getEquipmentEmission(id)
      const s = (formData.value as any).reportStartDate
      const e = (formData.value as any).reportEndDate
      if (s || e) {
        ;(formData.value as any).reportRange = [s, e]
      }
    } finally {
      formLoading.value = false
    }
  }
}
defineExpose({ open }) // 提供 open 方法，用于打开弹窗

/** 提交表单 */
const emit = defineEmits(['success']) // 定义 success 事件，用于操作成功后的回调
const submitForm = async () => {
  // 校验表单
  await formRef.value.validate()
  // 校验子表单
  try {
    await emissionDetailSourceFormRef.value.validate()
  } catch (e) {
    subTabsName.value = 'emissionDetail'
    return
  }
  // 提交请求
  formLoading.value = true
  try {
    const data = formData.value as unknown as EquipmentEmission
    // 拼接子表的数据
    const emissionDetails = emissionDetailSourceFormRef.value.getData()
    emissionDetails.forEach((item) => {
      item.sourceType = 'EQUIPMENT'
      item.sourceCode = data.equipmentCode
    })
    data.emissionDetails = emissionDetails
    if (formType.value === 'create') {
      await EquipmentEmissionApi.createEquipmentEmission(data)
      message.success(t('common.createSuccess'))
    } else {
      await EquipmentEmissionApi.updateEquipmentEmission(data)
      message.success(t('common.updateSuccess'))
    }
    dialogVisible.value = false
    // 发送操作成功的事件
    emit('success')
  } finally {
    formLoading.value = false
  }
}

/** 开始-结束范围绑定 */
const reportRange = computed({
  get: () => [formData.value.reportStartDate, formData.value.reportEndDate],
  set: (v: any) => {
    formData.value.reportStartDate = v?.[0]
    formData.value.reportEndDate = v?.[1]
  }
})

/** 重置表单 */
const resetForm = () => {
  formData.value = {
    id: undefined,
    equipmentId: undefined,
    equipmentCode: undefined,
    equipmentName: undefined,
    equipmentType: undefined,
    enterpriseId: undefined,
    enterpriseCode: undefined,
    enterpriseName: undefined,
    workshopId: undefined,
    workshopCode: undefined,
    reportDate: undefined,
    reportRange: undefined,
    reportStartDate: undefined,
    reportEndDate: undefined,
    ratedPower: undefined,
    actualPower: undefined,
    loadRate: undefined,
    operatingTemperature: undefined,
    operatingPressure: undefined,
    flowRate: undefined,
    vibration: undefined,
    noiseLevel: undefined,
    energyConsumption: undefined,
    energyUnit: undefined,
    peakConsumption: undefined,
    flatConsumption: undefined,
    valleyConsumption: undefined,
    powerFactor: undefined,
    outputQuantity: undefined,
    outputUnit: undefined,
    goodQuantity: undefined,
    rejectQuantity: undefined,
    productionRate: undefined,
    specificEnergyConsumption: undefined,
    energyEfficiency: undefined,
    energyCost: undefined,
    unitEmission: undefined,
    dataSource: undefined,
    dataStatus: undefined,
    depositRecordId: undefined,
    depositStatus: undefined,
    remark: undefined,
    extData: undefined
  }
  formRef.value?.resetFields()
}
</script>
