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
          <el-form-item label="统一信用代码" prop="enterpriseCode">
            <el-input v-model="formData.enterpriseCode" placeholder="请输入统一信用代码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="物料编码" prop="materialCode">
            <el-input v-model="formData.materialCode" placeholder="请输入物料编码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="物料名称" prop="materialName">
            <el-input v-model="formData.materialName" placeholder="请输入物料名称" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="物料类型\" prop="materialType">
            <el-select v-model="formData.materialType" placeholder="请选择物料类型\">
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_MATERIAL_TYPE)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="排放类型编码" prop="emissionTypeCode">
            <el-input v-model="formData.emissionTypeCode" placeholder="请输入排放类型编码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="物料规格" prop="specifications">
            <el-input v-model="formData.specifications" placeholder="请输入物料规格" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="计量单位" prop="unit">
            <el-input v-model="formData.unit" placeholder="请输入计量单位" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="默认排放因子" prop="defaultEmissionFactor">
            <el-input v-model="formData.defaultEmissionFactor" placeholder="请输入默认排放因子" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="供应商" prop="supplier">
            <el-input v-model="formData.supplier" placeholder="请输入供应商" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="采购价格（元/单位）" prop="purchasePrice">
            <el-input v-model="formData.purchasePrice" placeholder="请输入采购价格（元/单位）" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="存储位置" prop="storageLocation">
            <el-input v-model="formData.storageLocation" placeholder="请输入存储位置" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="安全库存" prop="safetyStock">
            <el-input v-model="formData.safetyStock" placeholder="请输入安全库存" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="状态" prop="status">
            <el-radio-group v-model="formData.status">
              <el-radio
                v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_COMMON_STATUS)"
                :key="dict.value"
                :value="dict.value"
              >
                {{ dict.label }}
              </el-radio>
            </el-radio-group>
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
import { MaterialApi, Material } from '@/api/carbon/material'
import { DICT_TYPE, getIntDictOptions } from '@/utils/dict'

/** 物料基础信息 表单 */
defineOptions({ name: 'MaterialForm' })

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
  materialCode: undefined,
  materialName: undefined,
  materialType: undefined,
  emissionTypeCode: undefined,
  specifications: undefined,
  unit: undefined,
  defaultEmissionFactor: undefined,
  supplier: undefined,
  purchasePrice: undefined,
  storageLocation: undefined,
  safetyStock: undefined,
  status: 1,
  remark: undefined
})
const formRules = reactive({
  enterpriseId: [{ required: true, message: '企业ID不能为空', trigger: 'blur' }],
  enterpriseCode: [{ required: true, message: '统一信用代码不能为空', trigger: 'blur' }],
  materialCode: [{ required: true, message: '物料编码不能为空', trigger: 'blur' }],
  materialName: [{ required: true, message: '物料名称不能为空', trigger: 'blur' }],
  materialType: [
    { required: true, message: '物料类型: RAW-原材料 AUX-辅料不能为空', trigger: 'change' }
  ],
  emissionTypeCode: [{ required: true, message: '排放类型编码不能为空', trigger: 'blur' }]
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
      formData.value = await MaterialApi.getMaterial(id)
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
    const data = formData.value as unknown as Material
    if (formType.value === 'create') {
      await MaterialApi.createMaterial(data)
      message.success(t('common.createSuccess'))
    } else {
      await MaterialApi.updateMaterial(data)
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
    materialCode: undefined,
    materialName: undefined,
    materialType: undefined,
    emissionTypeCode: undefined,
    specifications: undefined,
    unit: undefined,
    defaultEmissionFactor: undefined,
    supplier: undefined,
    purchasePrice: undefined,
    storageLocation: undefined,
    safetyStock: undefined,
    status: 1,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>
