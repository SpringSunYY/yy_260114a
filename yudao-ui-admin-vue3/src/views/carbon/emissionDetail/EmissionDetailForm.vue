<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible" width="700">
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

        <el-col :span="12">
          <el-form-item label="数据类型" prop="sourceType">
            <el-select v-model="formData.sourceType" placeholder="请选择数据类型">
              <el-option
                v-for="dict in getStrDictOptions(DICT_TYPE.CARBON_EMISSION_SOURCE_TYPE)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <!-- <el-col :span="12">
          <el-form-item label="来源ID" prop="sourceId">
            <el-input v-model="formData.sourceId" placeholder="请输入来源ID" />
          </el-form-item>
        </el-col> -->
        <el-col :span="12">
          <el-form-item label="来源编码" prop="sourceCode">
            <el-input v-model="formData.sourceCode" placeholder="请输入来源编码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="社会信用代码" prop="enterpriseCode">
            <el-input v-model="formData.enterpriseCode" placeholder="请输入企业统一社会信用代码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="排放类型编码" prop="emissionType">
            <el-select
              v-model="formData.emissionType"
              filterable
              remote
              :remote-method="searchEmissionTypes"
              :loading="emissionTypeLoading"
              placeholder="请输入排放类型编码或名称"
              clearable
            >
              <el-option
                v-for="opt in emissionTypeOptions"
                :key="opt.value"
                :label="opt.label"
                :value="opt.value"
              />
            </el-select>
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
        </el-col>
        <el-col :span="12">
          <el-form-item label="活动数据" prop="activityData">
            <el-input-number
              :precision="2"
              style="width: 100%"
              v-model="formData.activityData"
              placeholder="请输入活动数据"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="活动数据单位" prop="activityUnit">
            <el-input v-model="formData.activityUnit" placeholder="请输入活动数据单位" />
          </el-form-item>
        </el-col>

        <el-col :span="12">
          <el-form-item label="排放量" prop="emissionAmount">
            <el-input-number
              :precision="2"
              style="width: 100%"
              v-model="formData.emissionAmount"
              placeholder="请输入排放量"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="计算方法" prop="calculationMethod">
            <el-input v-model="formData.calculationMethod" placeholder="请输入计算方法" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="排放因子" prop="emissionFactor">
            <el-input-number
              :precision="2"
              style="width: 100%"
              v-model="formData.emissionFactor"
              placeholder="请输入排放因子"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="数据来源" prop="dataSource">
            <el-input v-model="formData.dataSource" placeholder="请输入数据来源" />
          </el-form-item>
        </el-col>
        <!-- <el-col :span="12">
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
          <el-form-item label="核查状态" prop="verificationStatus">
            <el-select v-model="formData.verificationStatus" placeholder="请选择核查状态">
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_CARBON_ENTERPRISE)"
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
        </el-col> --><el-col :span="24">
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
    <template #footer>
      <el-button @click="submitForm" type="primary" :disabled="formLoading">确 定</el-button>
      <el-button @click="dialogVisible = false">取 消</el-button>
    </template>
  </Dialog>
</template>
<script setup lang="ts">
import { getStrDictOptions, DICT_TYPE } from '@/utils/dict'
import { EmissionDetailApi, EmissionDetail } from '@/api/carbon/emissionDetail'
import { EmissionTypeApi } from '@/api/carbon/emissionType'

/** 碳排放明细 表单 */
defineOptions({ name: 'EmissionDetailForm' })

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
  sourceType: undefined,
  sourceId: undefined,
  sourceCode: undefined,
  emissionType: undefined,
  reportDate: undefined,
  reportStartDate: undefined,
  reportEndDate: undefined,
  activityData: undefined,
  activityUnit: undefined,
  emissionFactor: undefined,
  emissionAmount: undefined,
  calculationMethod: undefined,
  dataSource: undefined,
  dataQuality: undefined,
  verificationStatus: undefined,
  dataStatus: undefined,
  depositRecordId: undefined,
  depositStatus: undefined,
  remark: undefined,
  extData: undefined
})
const formRules = reactive({
  enterpriseId: [{ required: true, message: '企业ID不能为空', trigger: 'blur' }],
  enterpriseCode: [{ required: true, message: '企业统一社会信用代码不能为空', trigger: 'blur' }],
  sourceType: [{ required: true, message: '来源类型不能为空', trigger: 'change' }],
  sourceId: [{ required: true, message: '来源ID不能为空', trigger: 'blur' }],
  sourceCode: [{ required: true, message: '来源编码不能为空', trigger: 'blur' }],
  emissionType: [{ required: true, message: '排放类型编码不能为空', trigger: 'change' }],
  emissionAmount: [{ required: true, message: '排放量不能为空', trigger: 'blur' }]
})
const formRef = ref() // 表单 Ref

// 实时检索 排放类型选项
const emissionTypeOptions = ref<{ label: string; value: string }[]>([])
const emissionTypeLoading = ref(false)
const searchEmissionTypes = async (query: string) => {
  emissionTypeLoading.value = true
  try {
    const params: any = { pageNo: 1, pageSize: 10 }
    if (query && query.trim() !== '') {
      // 支持按编码或名称搜索
      // params.typeCode = query
      params.typeName = query
    }
    const data = await EmissionTypeApi.getEmissionTypePage(params)
    emissionTypeOptions.value = (data.list || []).map((it: any) => ({
      label: `${it.typeName}(${it.typeCode})`,
      value: it.typeCode
    }))
  } finally {
    emissionTypeLoading.value = false
  }
}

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
      formData.value = await EmissionDetailApi.getEmissionDetail(id)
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
  // 提交请求
  formLoading.value = true
  try {
    const data = formData.value as unknown as EmissionDetail
    if (formType.value === 'create') {
      await EmissionDetailApi.createEmissionDetail(data)
      message.success(t('common.createSuccess'))
    } else {
      await EmissionDetailApi.updateEmissionDetail(data)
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
    sourceType: undefined,
    sourceId: undefined,
    sourceCode: undefined,
    emissionType: undefined,
    reportDate: undefined,
    reportStartDate: undefined,
    reportEndDate: undefined,
    activityData: undefined,
    activityUnit: undefined,
    emissionFactor: undefined,
    emissionAmount: undefined,
    calculationMethod: undefined,
    dataSource: undefined,
    dataQuality: undefined,
    verificationStatus: undefined,
    dataStatus: undefined,
    depositRecordId: undefined,
    depositStatus: undefined,
    remark: undefined,
    extData: undefined
  }
  formRef.value?.resetFields()
}

onMounted(() => {
  // 预加载少量选项，方便用户首次选择
  searchEmissionTypes('')
})
</script>
