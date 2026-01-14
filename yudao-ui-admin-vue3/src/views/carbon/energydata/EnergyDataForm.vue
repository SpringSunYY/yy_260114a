<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-row :gutter="20">
        <!-- <el-col :span="12">
          <el-form-item label="企业ID" prop="enterpriseId">
            <el-input v-model="formData.enterpriseId" placeholder="请输入企业ID" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="企业统一社会信用代码" prop="enterpriseCode">
            <el-input v-model="formData.enterpriseCode" placeholder="请输入企业统一社会信用代码" />
          </el-form-item>
        </el-col> -->
        <el-col :span="12">
          <el-form-item label="业务数据类型" prop="dataScope">
            <el-select v-model="formData.dataScope" placeholder="请选择业务数据类型">
              <el-option
                v-for="dict in getStrDictOptions(DICT_TYPE.CARBON_DATA_SCOPE)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="数据业务编号" prop="dataBusinessId">
            <el-input v-model="formData.dataBusinessId" placeholder="请输入数据业务ID" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="报告日期" prop="reportDate">
            <el-date-picker
              v-model="formData.reportDate"
              type="date"
              value-format="x"
              placeholder="选择报告日期"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="能源数据" prop="energyDataJson">
            <el-input v-model="formData.energyDataJson" placeholder="请输入能源数据" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="总能耗（标准煤，吨）" prop="totalEnergy">
            <el-input v-model="formData.totalEnergy" placeholder="请输入总能耗（标准煤，吨）" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="总能源成本（元）" prop="totalCost">
            <el-input v-model="formData.totalCost" placeholder="请输入总能源成本（元）" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="总用量（原始单位）" prop="totalUsage">
            <el-input v-model="formData.totalUsage" placeholder="请输入总用量（原始单位）" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="数据来源" prop="dataSource">
            <el-input v-model="formData.dataSource" placeholder="请输入数据来源" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="数据质量等级" prop="dataQuality">
            <el-select v-model="formData.dataQuality" placeholder="请选择数据质量等级">
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_DATA_QUALITY)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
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
        <!-- <el-col :span="12">
          <el-form-item label="存证记录ID" prop="depositRecordId">
            <el-input v-model="formData.depositRecordId" placeholder="请输入存证记录ID" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item
            label="存证状态: 0-未存证 1-存证中 2-存证成功 3-存证失败"
            prop="depositStatus"
          >
            <el-select
              v-model="formData.depositStatus"
              placeholder="请选择存证状态: 0-未存证 1-存证中 2-存证成功 3-存证失败"
            >
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_MATERIAL_TYPE)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col> -->
        <el-col :span="12">
          <el-form-item label="备注" prop="remark">
            <el-input v-model="formData.remark" placeholder="请输入备注" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="扩展数据" prop="extData">
            <el-input v-model="formData.extData" placeholder="请输入扩展数据" />
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
    <!-- 子表的表单 -->
    <el-tabs v-model="subTabsName">
      <el-tab-pane label="能源数据详情" name="energyDetail">
        <EnergyDetailForm ref="energyDetailFormRef" :energy-data-id="formData.id" />
      </el-tab-pane>
    </el-tabs>
    <template #footer>
      <el-button @click="submitForm" type="primary" :disabled="formLoading">确 定</el-button>
      <el-button @click="dialogVisible = false">取 消</el-button>
    </template>
  </Dialog>
</template>
<script setup lang="ts">
import { getIntDictOptions, getStrDictOptions, DICT_TYPE } from '@/utils/dict'
import { EnergyDataApi, EnergyData } from '@/api/carbon/energydata'
import EnergyDetailForm from './components/EnergyDetailForm.vue'

/** 能源数据 表单 */
defineOptions({ name: 'EnergyDataForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  id: undefined,
  enterpriseId: undefined,
  enterpriseCode: undefined,
  dataScope: undefined,
  dataBusinessId: undefined,
  reportDate: undefined,
  energyDataJson: undefined,
  totalEnergy: undefined,
  totalCost: undefined,
  totalUsage: undefined,
  dataSource: undefined,
  dataQuality: undefined,
  dataStatus: undefined,
  depositRecordId: undefined,
  depositStatus: undefined,
  remark: undefined,
  extData: undefined
})
const formRules = reactive({
  // enterpriseId: [{ required: true, message: '企业ID不能为空', trigger: 'blur' }],
  // enterpriseCode: [{ required: true, message: '统一社会信用代码不能为空', trigger: 'blur' }],
  dataScope: [
    {
      required: true,
      message: '数据类型不能为空',
      trigger: 'change'
    }
  ],
  reportDate: [{ required: true, message: '报告日期不能为空', trigger: 'blur' }],
  // energyDataJson: [
  //   {
  //     required: true,
  //     message: '能源数据JSON，格式：{"能源编码": {"usage": 用量, "cost": 成本}}不能为空',
  //     trigger: 'blur'
  //   }
  // ],
  totalEnergy: [{ required: true, message: '总能耗（标准煤，吨）不能为空', trigger: 'blur' }]
})
const formRef = ref() // 表单 Ref

/** 子表的表单 */
const subTabsName = ref('energyDetail')
const energyDetailFormRef = ref()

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
      formData.value = await EnergyDataApi.getEnergyData(id)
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
    await energyDetailFormRef.value.validate()
  } catch (e) {
    subTabsName.value = 'energyDetail'
    return
  }
  // 提交请求
  formLoading.value = true
  try {
    const data = formData.value as unknown as EnergyData
    // 拼接子表的数据
    data.energyDetails = energyDetailFormRef.value.getData()
    if (formType.value === 'create') {
      await EnergyDataApi.createEnergyData(data)
      message.success(t('common.createSuccess'))
    } else {
      await EnergyDataApi.updateEnergyData(data)
      message.success(t('common.updateSuccess'))
    }
    dialogVisible.value = false
    // 发送操作成功的事件
    emit('success')
  } finally {
    formLoading.value = false
  }
}

/** 重置表单 */
const resetForm = () => {
  formData.value = {
    id: undefined,
    enterpriseId: undefined,
    enterpriseCode: undefined,
    dataScope: undefined,
    dataBusinessId: undefined,
    reportDate: undefined,
    energyDataJson: undefined,
    totalEnergy: undefined,
    totalCost: undefined,
    totalUsage: undefined,
    dataSource: undefined,
    dataQuality: undefined,
    dataStatus: undefined,
    depositRecordId: undefined,
    depositStatus: undefined,
    remark: undefined,
    extData: undefined
  }
  formRef.value?.resetFields()
}
</script>
