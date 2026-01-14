<template>
  <el-form
    ref="formRef"
    :model="formData"
    :rules="formRules"
    v-loading="formLoading"
    label-width="0px"
    :inline-message="true"
  >
    <el-table :data="formData" class="-mt-10px">
      <el-table-column label="序号" type="index" width="100" />
      <el-table-column label="企业ID" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.enterpriseId`" :rules="formRules.enterpriseId" class="mb-0px!">
            <el-input v-model="row.enterpriseId" placeholder="请输入企业ID" />
          </el-form-item>
        </template>
      </el-table-column>
       <el-table-column label="物料ID" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.materialId`" :rules="formRules.materialId" class="mb-0px!">
            <el-input v-model="row.materialId" placeholder="请输入物料ID" />
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column label="物料类型: RAW-原材料 AUX-辅料" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.materialType`" :rules="formRules.materialType" class="mb-0px!">
            <el-select v-model="row.materialType" placeholder="请选择物料类型: RAW-原材料 AUX-辅料">
                <el-option label="请选择字典生成" value="" />
            </el-select>
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column label="单件产品物料用量" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.materialUsage`" :rules="formRules.materialUsage" class="mb-0px!">
            <el-input v-model="row.materialUsage" placeholder="请输入单件产品物料用量" />
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column label="废料率" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.wasteRate`" :rules="formRules.wasteRate" class="mb-0px!">
            <el-input v-model="row.wasteRate" placeholder="请输入废料率" />
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column label="是否主要物料" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.isMainMaterial`" :rules="formRules.isMainMaterial" class="mb-0px!">
            <el-radio-group v-model="row.isMainMaterial">
                <el-radio value="1">请选择字典生成</el-radio>
            </el-radio-group>
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column label="使用工序阶段" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.processStage`" :rules="formRules.processStage" class="mb-0px!">
            <el-input v-model="row.processStage" placeholder="请输入使用工序阶段" />
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column label="备注" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.remark`" :rules="formRules.remark" class="mb-0px!">
            <el-input v-model="row.remark" placeholder="请输入备注" />
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column align="center" fixed="right" label="操作" width="60">
        <template #default="{ $index }">
          <el-button @click="handleDelete($index)" link>—</el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-form>
  <el-row justify="center" class="mt-3">
    <el-button @click="handleAdd" round>+ 添加产品-物料关联</el-button>
  </el-row>
</template>
<script setup lang="ts">
import { ProductApi } from '@/api/carbon/product'

const props = defineProps<{
  productId: number // 产品ID（主表的关联字段）
}>()
const formLoading = ref(false) // 表单的加载中
const formData = ref<any[]>([])
const formRules = reactive({
  enterpriseId: [{ required: true, message: '企业ID不能为空', trigger: 'blur' }],
  productId: [{ required: true, message: '产品ID不能为空', trigger: 'blur' }],
  materialId: [{ required: true, message: '物料ID不能为空', trigger: 'blur' }],
  materialType: [{ required: true, message: '物料类型: RAW-原材料 AUX-辅料不能为空', trigger: 'change' }],
  materialUsage: [{ required: true, message: '单件产品物料用量不能为空', trigger: 'blur' }],
})
const formRef = ref() // 表单 Ref

/** 监听主表的关联字段的变化，加载对应的子表数据 */
watch(
  () => props.productId,
  async (val) => {
    // 1. 重置表单
    formData.value = []
    // 2. val 非空，则加载数据
    if (!val) {
      return;
    }
    try {
      formLoading.value = true
      formData.value = await ProductApi.getProductMaterialListByProductId(val)
    } finally {
      formLoading.value = false
    }
  },
  { immediate: true }
)

/** 新增按钮操作 */
const handleAdd = () => {
  const row = {
    id: undefined,
    enterpriseId: undefined,
    productId: undefined,
    materialId: undefined,
    materialType: undefined,
    materialUsage: undefined,
    wasteRate: undefined,
    isMainMaterial: undefined,
    processStage: undefined,
    remark: undefined,
  }
  row.productId = props.productId as any
  formData.value.push(row)
}

/** 删除按钮操作 */
const handleDelete = (index) => {
  formData.value.splice(index, 1)
}

/** 表单校验 */
const validate = () => {
  return formRef.value.validate()
}

/** 表单值 */
const getData = () => {
  return formData.value
}

defineExpose({ validate, getData })
</script>