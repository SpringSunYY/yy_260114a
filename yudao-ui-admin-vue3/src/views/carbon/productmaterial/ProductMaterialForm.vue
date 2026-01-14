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
          <el-form-item label="企业ID" prop="enterpriseId">
            <el-input v-model="formData.enterpriseId" placeholder="请输入企业ID" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="产品ID" prop="productId">
            <el-input v-model="formData.productId" placeholder="请输入产品ID" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="物料ID" prop="materialId">
            <el-input v-model="formData.materialId" placeholder="请输入物料ID" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="物料类型" prop="materialType">
            <el-select
              v-model="formData.materialType"
              placeholder="请选择物料类型: RAW-原材料 AUX-辅料"
            >
              <el-option label="请选择字典生成" value="" />
              <el-radio
                v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_EQUIPMENT_STATUS)"
                :key="dict.value"
                :value="dict.value"
              >
                {{ dict.label }}
              </el-radio>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="单件产品物料用量" prop="materialUsage">
            <el-input v-model="formData.materialUsage" placeholder="请输入单件产品物料用量" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="废料率" prop="wasteRate">
            <el-input v-model="formData.wasteRate" placeholder="请输入废料率" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="是否主要物料" prop="isMainMaterial">
            <el-radio-group v-model="formData.isMainMaterial">
              <el-radio value="1">是</el-radio>
              <el-radio value="0">否</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="使用工序阶段" prop="processStage">
            <el-input v-model="formData.processStage" placeholder="请输入使用工序阶段" />
          </el-form-item>
        </el-col>
        <el-col :span="24">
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
import { ProductMaterialApi, ProductMaterial } from '@/api/carbon/productmaterial'

/** 产品-物料关联 表单 */
defineOptions({ name: 'ProductMaterialForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  id: undefined,
  enterpriseId: undefined,
  productId: undefined,
  materialId: undefined,
  materialType: undefined,
  materialUsage: undefined,
  wasteRate: undefined,
  isMainMaterial: undefined,
  processStage: undefined,
  remark: undefined
})
const formRules = reactive({
  enterpriseId: [{ required: true, message: '企业ID不能为空', trigger: 'blur' }],
  productId: [{ required: true, message: '产品ID不能为空', trigger: 'blur' }],
  materialId: [{ required: true, message: '物料ID不能为空', trigger: 'blur' }],
  materialType: [
    { required: true, message: '物料类型: RAW-原材料 AUX-辅料不能为空', trigger: 'change' }
  ],
  materialUsage: [{ required: true, message: '单件产品物料用量不能为空', trigger: 'blur' }]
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
      formData.value = await ProductMaterialApi.getProductMaterial(id)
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
    const data = formData.value as unknown as ProductMaterial
    if (formType.value === 'create') {
      await ProductMaterialApi.createProductMaterial(data)
      message.success(t('common.createSuccess'))
    } else {
      await ProductMaterialApi.updateProductMaterial(data)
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
    productId: undefined,
    materialId: undefined,
    materialType: undefined,
    materialUsage: undefined,
    wasteRate: undefined,
    isMainMaterial: undefined,
    processStage: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>
