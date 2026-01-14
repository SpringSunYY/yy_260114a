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
          <el-col :span="12">
      <el-form-item label="能源数据主表ID" prop="energyDataId">
        <el-input v-model="formData.energyDataId" placeholder="请输入能源数据主表ID" />
      </el-form-item>
          </el-col>
          <el-col :span="12">
      <el-form-item label="能源类型编码" prop="energyTypeCode">
        <el-input v-model="formData.energyTypeCode" placeholder="请输入能源类型编码" />
      </el-form-item>
          </el-col>
          <el-col :span="12">
      <el-form-item label="能源类型名称" prop="energyTypeName">
        <el-input v-model="formData.energyTypeName" placeholder="请输入能源类型名称" />
      </el-form-item>
          </el-col>
          <el-col :span="12">
      <el-form-item label="计量单位" prop="energyUnit">
        <el-input v-model="formData.energyUnit" placeholder="请输入计量单位" />
      </el-form-item>
          </el-col>
          <el-col :span="12">
      <el-form-item label="用量" prop="usageAmount">
        <el-input v-model="formData.usageAmount" placeholder="请输入用量" />
      </el-form-item>
          </el-col>
          <el-col :span="12">
      <el-form-item label="能源成本（元）" prop="energyCost">
        <el-input v-model="formData.energyCost" placeholder="请输入能源成本（元）" />
      </el-form-item>
          </el-col>
          <el-col :span="12">
      <el-form-item label="折标系数" prop="standardCoefficient">
        <el-input v-model="formData.standardCoefficient" placeholder="请输入折标系数" />
      </el-form-item>
          </el-col>
          <el-col :span="12">
      <el-form-item label="折标量（标准煤，吨）" prop="standardAmount">
        <el-input v-model="formData.standardAmount" placeholder="请输入折标量（标准煤，吨）" />
      </el-form-item>
          </el-col>
          <el-col :span="12">
      <el-form-item label="备注" prop="remark">
        <el-input v-model="formData.remark" placeholder="请输入备注" />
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
import { EnergyDetailApi, EnergyDetail } from '@/api/carbon/energydetail'

/** 能源数据详情 表单 */
defineOptions({ name: 'EnergyDetailForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  id: undefined,
  energyDataId: undefined,
  energyTypeCode: undefined,
  energyTypeName: undefined,
  energyUnit: undefined,
  usageAmount: undefined,
  energyCost: undefined,
  standardCoefficient: undefined,
  standardAmount: undefined,
  remark: undefined,
})
const formRules = reactive({
  energyDataId: [{ required: true, message: '能源数据主表ID不能为空', trigger: 'blur' }],
  energyTypeCode: [{ required: true, message: '能源类型编码不能为空', trigger: 'blur' }],
  energyTypeName: [{ required: true, message: '能源类型名称不能为空', trigger: 'blur' }],
  energyUnit: [{ required: true, message: '计量单位不能为空', trigger: 'blur' }],
  usageAmount: [{ required: true, message: '用量不能为空', trigger: 'blur' }],
  standardCoefficient: [{ required: true, message: '折标系数不能为空', trigger: 'blur' }],
  standardAmount: [{ required: true, message: '折标量（标准煤，吨）不能为空', trigger: 'blur' }],
})
const formRef = ref() // 表单 Ref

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
      formData.value = await EnergyDetailApi.getEnergyDetail(id)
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
    const data = formData.value as unknown as EnergyDetail
    if (formType.value === 'create') {
      await EnergyDetailApi.createEnergyDetail(data)
      message.success(t('common.createSuccess'))
    } else {
      await EnergyDetailApi.updateEnergyDetail(data)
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
    energyDataId: undefined,
    energyTypeCode: undefined,
    energyTypeName: undefined,
    energyUnit: undefined,
    usageAmount: undefined,
    energyCost: undefined,
    standardCoefficient: undefined,
    standardAmount: undefined,
    remark: undefined,
  }
  formRef.value?.resetFields()
}
</script>