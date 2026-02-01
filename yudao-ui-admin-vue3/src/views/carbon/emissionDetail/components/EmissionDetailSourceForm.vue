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
      <el-table-column label="序号" type="index" width="55" />
      <el-table-column label="排放类型" min-width="160">
        <template #default="{ row, $index }">
          <el-form-item
            :prop="`${$index}.emissionType`"
            :rules="formRules.emissionType"
            class="mb-0px!"
          >
            <el-select
              v-model="row.emissionType"
              filterable
              remote
              :remote-method="searchEmissionTypes"
              :loading="emissionTypeLoading"
              placeholder="请输入排放类型"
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
        </template>
      </el-table-column>
      <el-table-column label="活动数据（单位）" min-width="200">
        <template #default="{ row, $index }">
          <el-form-item
            :prop="`${$index}.activityData`"
            :rules="formRules.activityData"
            class="mb-0px!"
          >
            <div style="display: flex; gap: 8px; align-items: center">
              <el-input-number
                :precision="2"
                :min="0"
                :controls="false"
                v-model="row.activityData"
                placeholder="请输入活动数据"
                style="flex: 0 0 70%"
              />
              <el-input v-model="row.activityUnit" placeholder="单位" style="flex: 0 0 30%" />
            </div>
          </el-form-item>
        </template>
      </el-table-column>
      <!-- <el-table-column label="活动数据单位" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.activityUnit`" class="mb-0px!">
            <el-input-number
              :precision="2"
              :min="0"
              :controls="false"
              v-model="row.activityUnit"
              placeholder="请输入活动数据单位"
            />
          </el-form-item>
        </template>
      </el-table-column> -->
      <el-table-column label="排放因子" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item
            :prop="`${$index}.emissionFactor`"
            :rules="formRules.emissionFactor"
            class="mb-0px!"
          >
            <el-input-number
              :precision="2"
              :min="0"
              :controls="false"
              v-model="row.emissionFactor"
              placeholder="请输入排放因子"
            />
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column label="排放量" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item
            :prop="`${$index}.emissionAmount`"
            :rules="formRules.emissionAmount"
            class="mb-0px!"
          >
            <el-input-number
              :precision="2"
              :min="0"
              :controls="false"
              v-model="row.emissionAmount"
              placeholder="请输入排放量"
              :disabled="true"
            />
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column label="计算方法" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.calculationMethod`" class="mb-0px!">
            <el-input v-model="row.calculationMethod" placeholder="请输入计算方法" />
          </el-form-item>
        </template>
      </el-table-column>
      <!-- <el-table-column label="数据来源" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.dataSource`" class="mb-0px!">
            <el-input v-model="row.dataSource" placeholder="请输入数据来源" />
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column label="数据质量等级" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.dataQuality`" class="mb-0px!">
            <el-select v-model="row.dataQuality" placeholder="请选择数据质量等级: 1-高 2-中 3-低">
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_DATA_QUALITY)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column label="核查状态" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.verificationStatus`" class="mb-0px!">
            <el-select v-model="row.verificationStatus" placeholder="请选择核查状态">
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_CARBON_ENTERPRISE)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column label="数据状态" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.dataStatus`" class="mb-0px!">
            <el-select v-model="row.dataStatus" placeholder="请选择数据状态">
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_DATA_STATUS)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column label="存证记录ID" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.depositRecordId`" class="mb-0px!">
            <el-input v-model="row.depositRecordId" placeholder="请输入存证记录ID" />
          </el-form-item>
        </template>
      </el-table-column>
      <el-table-column label="存证状态" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.depositStatus`" class="mb-0px!">
            <el-select v-model="row.depositStatus" placeholder="请选择存证状态">
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.CHAIN_DEPOSIT_STATUS)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </template>
      </el-table-column> -->

      <el-table-column label="备注" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.remark`" class="mb-0px!">
            <el-input v-model="row.remark" placeholder="请输入备注" />
          </el-form-item>
        </template>
      </el-table-column>
      <!-- <el-table-column label="扩展数据" min-width="150">
        <template #default="{ row, $index }">
          <el-form-item :prop="`${$index}.extData`" class="mb-0px!">
            <el-input v-model="row.extData" placeholder="请输入扩展数据" />
          </el-form-item>
        </template>
      </el-table-column> -->
      <el-table-column align="center" fixed="right" label="操作" width="60">
        <template #default="{ $index }">
          <el-button @click="handleDelete($index)" link>—</el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-form>
  <el-row justify="center" class="mt-3">
    <el-button @click="handleAdd" round>+ 添加碳排明细</el-button>
  </el-row>
</template>
<script setup lang="ts">
import { EmissionDetailApi } from '@/api/carbon/emissionDetail'
import { EmissionTypeApi } from '@/api/carbon/emissionType'

const props = defineProps<{
  sourceId?: number // 主键ID（主表的关联字段）
  sourceType?: string
  sourceCode?: string
}>()
const formLoading = ref(false) // 表单的加载中
const formData = ref<any[]>([])
const formRules = reactive({
  enterpriseId: [{ required: true, message: '企业ID不能为空', trigger: 'blur' }],
  enterpriseCode: [{ required: true, message: '企业统一社会信用代码不能为空', trigger: 'blur' }],
  sourceType: [{ required: true, message: '来源类型不能为空', trigger: 'change' }],
  sourceId: [{ required: true, message: '来源ID不能为空', trigger: 'blur' }],
  sourceCode: [{ required: true, message: '来源编码不能为空', trigger: 'blur' }],
  emissionType: [{ required: true, message: '排放类型编码不能为空', trigger: 'change' }],
  activityData: [{ required: true, message: '活动数据不能为空', trigger: 'change' }],
  emissionFactor: [{ required: true, message: '排放因子不能为空', trigger: 'change' }],
  emissionAmount: [{ required: true, message: '排放量不能为空', trigger: 'blur' }]
})
const formRef = ref() // 表单 Ref
const formQuery = ref({
  pageNo: 1,
  pageSize: 100,
  sourceId: undefined as number | undefined,
  sourceType: undefined as string | undefined,
  sourceCode: undefined as string | undefined
})
/** 监听主表的关联字段的变化，加载对应的子表数据 */
watch(
  () => props.sourceId,
  async (val) => {
    // 1. 重置表单
    formData.value = []
    // 2. val 非空，则加载数据
    if (!val) {
      return
    }
    formQuery.value.sourceId = props.sourceId
    formQuery.value.sourceType = props.sourceType
    formQuery.value.sourceCode = props.sourceCode
    try {
      formLoading.value = true
      const res = await EmissionDetailApi.getEmissionDetailPage(formQuery.value)
      if (res?.list) {
        formData.value = res.list
      }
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
  row.sourceId = props.sourceId as any
  row.sourceType = props.sourceType as any
  row.sourceCode = props.sourceCode as any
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

onMounted(() => {
  // 预加载少量选项，方便用户首次选择
  searchEmissionTypes('')
})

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
defineExpose({ validate, getData })

// 监听活动数据或排放因子变化，自动计算排放量：emissionAmount = activityData * emissionFactor
watch(
  formData,
  (newVal) => {
    if (!Array.isArray(newVal)) return
    newVal.forEach((row) => {
      const a = Number(row.activityData)
      const f = Number(row.emissionFactor)
      if (
        !isNaN(a) &&
        !isNaN(f) &&
        a !== undefined &&
        f !== undefined &&
        a !== null &&
        f !== null
      ) {
        // 保留两位小数
        row.emissionAmount = Math.round(a * f * 100) / 100
      } else {
        row.emissionAmount = undefined
      }
    })
  },
  { deep: true }
)
</script>
