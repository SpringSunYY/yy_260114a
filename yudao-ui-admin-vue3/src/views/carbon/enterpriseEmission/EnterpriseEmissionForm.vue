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
          <el-form-item label="企业编号" prop="enterpriseId">
            <el-input v-model="formData.enterpriseId" placeholder="请输入企业编号" />
          </el-form-item>
        </el-col> -->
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
        <!-- <el-col :span="12">
          <el-form-item label="总碳排放" prop="totalEmission">
            <el-input-number
               :precision="2" :controls="false"
              style="width: 100%"
              v-model="formData.totalEmission"
              placeholder="请输入总碳排放"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="能源碳排放" prop="energyEmission">
            <el-input-number
               :precision="2" :controls="false"
              style="width: 100%"
              v-model="formData.energyEmission"
              placeholder="请输入能源碳排放（吨CO2当量）"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="物料碳排放" prop="materialEmission">
            <el-input-number
               :precision="2" :controls="false"
              style="width: 100%"
              v-model="formData.materialEmission"
              placeholder="请输入物料碳排放（吨CO2当量）"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="原材料碳排放" prop="rawMaterialEmission">
            <el-input-number
               :precision="2" :controls="false"
              style="width: 100%"
              v-model="formData.rawMaterialEmission"
              placeholder="请输入原材料碳排放"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="辅料碳排放" prop="auxiliaryMaterialEmission">
            <el-input-number
               :precision="2" :controls="false"
              style="width: 100%"
              v-model="formData.auxiliaryMaterialEmission"
              placeholder="请输入辅料碳排放"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="过程碳排放" prop="processEmission">
            <el-input-number
               :precision="2" :controls="false"
              style="width: 100%"
              v-model="formData.processEmission"
              placeholder="请输入过程碳排放（吨CO2当量）"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="计算方法" prop="calculationMethod">
            <el-input v-model="formData.calculationMethod" placeholder="请输入计算方法" />
          </el-form-item>
        </el-col> -->
        <el-col :span="12">
          <el-form-item label="工业总产值" prop="totalOutputValue">
            <div class="flex items-center">
              <el-input-number
                v-model="formData.totalOutputValue"
                :controls="false"
                :min="0"
                :precision="2"
                placeholder="请输入工业总产值"
                class="!w-full"
              />
              <span class="ml-3">元</span>
            </div>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="工业增加值" prop="addedValue">
            <div class="flex items-center">
              <el-input-number
                v-model="formData.addedValue"
                :controls="false"
                :min="0"
                :precision="2"
                placeholder="请输入工业增加值"
                class="!w-full"
              />
              <span class="ml-1">元</span>
            </div>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="职工总数" prop="totalEmployees">
            <div class="flex items-center">
              <el-input-number
                v-model="formData.totalEmployees"
                :controls="false"
                :min="0"
                :precision="2"
                placeholder="请输入职工总数"
                class="!w-full"
              />
              <span class="ml-3">人</span>
            </div>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="建筑面积" prop="totalFloorArea">
            <div class="flex items-center">
              <el-input-number
                v-model="formData.totalFloorArea"
                :controls="false"
                :min="0"
                :precision="2"
                placeholder="请输入建筑面积"
                class="!w-full"
              />
              <span class="ml-3">m&sup2;</span>
            </div>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="配额分配量" prop="quotaAllocation">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.quotaAllocation"
              placeholder="请输入配额分配量"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="配额消耗量" prop="quotaConsumption">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.quotaConsumption"
              placeholder="请输入配额消耗量"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="配额结余" prop="quotaBalance">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.quotaBalance"
              placeholder="请输入配额结余"
            />
          </el-form-item>
        </el-col>
        <!-- <el-col :span="12">
          <el-form-item label="数据来源" prop="dataSource">
            <el-input v-model="formData.dataSource" placeholder="请输入数据来源" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="数据质量等级" prop="dataQuality">
            <el-select
              v-model="formData.dataQuality"
              placeholder="请选择数据质量等级: 1-高 2-中 3-低"
            >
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
        <el-col :span="12">
          <el-form-item label="存证记录ID" prop="depositRecordId">
            <el-input v-model="formData.depositRecordId" placeholder="请输入存证记录ID" />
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
          <el-form-item label="备注" prop="remark">
            <el-input type="textarea" v-model="formData.remark" placeholder="请输入备注" />
          </el-form-item>
        </el-col>
        <!-- <el-col :span="12">
          <el-form-item label="扩展数据" prop="extData">
            <el-input v-model="formData.extData" placeholder="请输入扩展数据" />
          </el-form-item>
        </el-col> -->
      </el-row>
    </el-form>
    <!-- 子表的表单 -->
    <el-tabs v-model="subTabsName">
      <el-tab-pane label="碳排明细" name="emissionDetail">
        <template #label>
          <Tooltip message="活动数据*排放因子=排放量" title="碳排明细" />
        </template>
        <EmissionDetailSourceForm
          ref="emissionDetailSourceFormRef"
          :source-id="formData.id"
          source-type="ENTERPRISE"
          :source-code="formData.enterpriseCode"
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
import { EnterpriseEmissionApi, EnterpriseEmission } from '@/api/carbon/enterpriseEmission'
import EmissionDetailSourceForm from '@/views/carbon/emissionDetail/components/EmissionDetailSourceForm.vue'

/** 企业碳排放数据 表单 */
defineOptions({ name: 'EnterpriseEmissionForm' })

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
  enterpriseName: undefined,
  reportDate: undefined,
  reportRange: undefined,
  reportStartDate: undefined,
  reportEndDate: undefined,
  totalEmission: undefined,
  energyEmission: undefined,
  materialEmission: undefined,
  rawMaterialEmission: undefined,
  auxiliaryMaterialEmission: undefined,
  processEmission: undefined,
  calculationMethod: undefined,
  totalOutputValue: undefined,
  addedValue: undefined,
  totalEmployees: undefined,
  totalFloorArea: undefined,
  quotaAllocation: undefined,
  quotaConsumption: undefined,
  quotaBalance: undefined,
  dataSource: undefined,
  dataQuality: undefined,
  dataStatus: undefined,
  depositRecordId: undefined,
  depositStatus: undefined,
  remark: undefined,
  extData: undefined
})
const formRules = reactive({
  enterpriseCode: [{ required: true, message: '企业统一社会信用代码不能为空', trigger: 'blur' }],
  enterpriseName: [{ required: true, message: '企业名称不能为空', trigger: 'blur' }],
  reportDate: [{ required: true, message: '报告日期不能为空', trigger: 'blur' }],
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
  ]
})
const formRef = ref() // 表单 Ref
/** 开始-结束范围绑定 */
const reportRange = computed({
  get: () => [formData.value.reportStartDate, formData.value.reportEndDate],
  set: (v: any) => {
    formData.value.reportStartDate = v?.[0]
    formData.value.reportEndDate = v?.[1]
  }
})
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
      formData.value = await EnterpriseEmissionApi.getEnterpriseEmission(id)
      // ensure reportRange is populated for validation and the daterange picker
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
    const data = formData.value as unknown as EnterpriseEmission
    // 拼接子表的数据
    const emissionDetails = emissionDetailSourceFormRef.value.getData()
    emissionDetails.forEach((item) => {
      item.sourceType = 'ENTERPRISE'
      item.sourceCode = data.enterpriseCode
    })
    data.emissionDetails = emissionDetails
    if (formType.value === 'create') {
      await EnterpriseEmissionApi.createEnterpriseEmission(data)
      message.success(t('common.createSuccess'))
    } else {
      await EnterpriseEmissionApi.updateEnterpriseEmission(data)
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
    enterpriseName: undefined,
    reportDate: undefined,
    reportRange: undefined,
    reportStartDate: undefined,
    reportEndDate: undefined,
    totalEmission: undefined,
    energyEmission: undefined,
    materialEmission: undefined,
    rawMaterialEmission: undefined,
    auxiliaryMaterialEmission: undefined,
    processEmission: undefined,
    calculationMethod: undefined,
    totalOutputValue: undefined,
    addedValue: undefined,
    totalEmployees: undefined,
    totalFloorArea: undefined,
    quotaAllocation: undefined,
    quotaConsumption: undefined,
    quotaBalance: undefined,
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
