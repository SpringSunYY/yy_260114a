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
       <el-table-column label="能源类型编码" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.energyTypeCode`" :rules="formRules.energyTypeCode" class="mb-0px!">
            <el-input v-model="row.energyTypeCode" placeholder="请输入能源类型编码" />
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column label="能源类型名称" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.energyTypeName`" :rules="formRules.energyTypeName" class="mb-0px!">
            <el-input v-model="row.energyTypeName" placeholder="请输入能源类型名称" />
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column label="计量单位" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.energyUnit`" :rules="formRules.energyUnit" class="mb-0px!">
            <el-input v-model="row.energyUnit" placeholder="请输入计量单位" />
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column label="用量" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.usageAmount`" :rules="formRules.usageAmount" class="mb-0px!">
            <el-input v-model="row.usageAmount" placeholder="请输入用量" />
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column label="能源成本（元）" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.energyCost`" :rules="formRules.energyCost" class="mb-0px!">
            <el-input v-model="row.energyCost" placeholder="请输入能源成本（元）" />
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column label="折标系数" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.standardCoefficient`" :rules="formRules.standardCoefficient" class="mb-0px!">
            <el-input v-model="row.standardCoefficient" placeholder="请输入折标系数" />
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column label="折标量（标准煤，吨）" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.standardAmount`" :rules="formRules.standardAmount" class="mb-0px!">
            <el-input v-model="row.standardAmount" placeholder="请输入折标量（标准煤，吨）" />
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
    <el-button @click="handleAdd" round>+ 添加能源数据详情</el-button>
  </el-row>
</template>
<script setup lang="ts">
import { EnergyDataApi } from '@/api/carbon/energydata'

const props = defineProps<{
  energyDataId: number // 能源数据主表ID（主表的关联字段）
}>()
const formLoading = ref(false) // 表单的加载中
const formData = ref<any[]>([])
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

/** 监听主表的关联字段的变化，加载对应的子表数据 */
watch(
  () => props.energyDataId,
  async (val) => {
    // 1. 重置表单
    formData.value = []
    // 2. val 非空，则加载数据
    if (!val) {
      return;
    }
    try {
      formLoading.value = true
      formData.value = await EnergyDataApi.getEnergyDetailListByEnergyDataId(val)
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
  row.energyDataId = props.energyDataId as any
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