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
        <el-col :span="12">
          <el-form-item label="排放类型编码" prop="typeCode">
            <el-input v-model="formData.typeCode" placeholder="请输入排放类型编码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="排放类型名称" prop="typeName">
            <el-input v-model="formData.typeName" placeholder="请输入排放类型名称" />
          </el-form-item>
        </el-col>
        <!-- <el-col :span="12">
          <el-form-item label="父级类型编码" prop="parentCode">
            <el-input v-model="formData.parentCode" placeholder="请输入父级类型编码" />
          </el-form-item>
        </el-col> -->
        <el-col :span="12">
          <el-form-item label="适用层级" prop="levelType">
            <el-select v-model="formData.levelType" placeholder="请选择适用层级">
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_DATA_SCOPE)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="单位" prop="unit">
            <el-input v-model="formData.unit" placeholder="请输入单位" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="计算公式" prop="calculationFormula">
            <el-input v-model="formData.calculationFormula" placeholder="请输入计算公式" />
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="描述" prop="description">
            <el-input type="textarea" v-model="formData.description" placeholder="请输入描述" />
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
import { getIntDictOptions, DICT_TYPE } from '@/utils/dict'
import { EmissionTypeApi, EmissionType } from '@/api/carbon/emissionType'

/** 碳排放类型配置 表单 */
defineOptions({ name: 'EmissionTypeForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  id: undefined,
  typeCode: undefined,
  typeName: undefined,
  parentCode: undefined,
  levelType: undefined,
  unit: undefined,
  description: undefined,
  calculationFormula: undefined
})
const formRules = reactive({
  typeCode: [{ required: true, message: '排放类型编码不能为空', trigger: 'blur' }],
  typeName: [{ required: true, message: '排放类型名称不能为空', trigger: 'blur' }]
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
      formData.value = await EmissionTypeApi.getEmissionType(id)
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
    const data = formData.value as unknown as EmissionType
    if (formType.value === 'create') {
      await EmissionTypeApi.createEmissionType(data)
      message.success(t('common.createSuccess'))
    } else {
      await EmissionTypeApi.updateEmissionType(data)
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
    typeCode: undefined,
    typeName: undefined,
    parentCode: undefined,
    levelType: undefined,
    unit: undefined,
    description: undefined,
    calculationFormula: undefined
  }
  formRef.value?.resetFields()
}
</script>
