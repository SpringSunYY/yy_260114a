<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="130px"
      v-loading="formLoading"
      width="980px"
    >
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="类型编码" prop="energyCode">
            <el-input v-model="formData.energyCode" placeholder="请输入类型编码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="类型名称" prop="energyName">
            <el-input v-model="formData.energyName" placeholder="请输入类型名称" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="计量单位" prop="energyUnit">
            <el-select
              v-model="formData.energyUnit"
              placeholder="请选择计量单位"
              filterable
              remote
              :remote-method="fetchUnits"
              :loading="unitLoading"
              @focus="onUnitFocus"
            >
              <el-option
                v-for="opt in unitsOptions"
                :key="opt.value"
                :label="opt.label"
                :value="opt.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="能源分类">
            <el-select v-model="formData.energyCategory" clearable class="!w-240px">
              <el-option
                v-for="dict in getStrDictOptions(DICT_TYPE.CARBON_ENERGY_CATEGORY)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="转为标准煤系数" prop="coefficient">
            <el-input v-model="formData.coefficient" placeholder="请输入转为标准煤系数" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="状态" prop="status">
            <el-select v-model="formData.status" placeholder="请选择状态">
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_WORKSHOP_STATUS)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <!-- <el-col :span="12">
          <el-form-item label="排序" prop="sort">
            <el-input v-model="formData.sort" placeholder="请输入排序" />
          </el-form-item>
        </el-col> -->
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
import { getStrDictOptions, DICT_TYPE, getIntDictOptions } from '@/utils/dict'
import { EnergyTypeApi, EnergyType } from '@/api/carbon/energytype'
import { MeasureUnitApi } from '@/api/carbon/measureunit'
import { debounce } from 'lodash-es'

/** 能源类型字典 表单 */
defineOptions({ name: 'EnergyTypeForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  id: undefined,
  energyCode: undefined,
  energyName: undefined,
  energyUnit: undefined,
  energyCategory: undefined,
  coefficient: undefined,
  status: 1,
  sort: undefined,
  remark: undefined
})
const formRules = reactive({
  energyCode: [{ required: true, message: '类型编码不能为空', trigger: 'blur' }],
  energyName: [{ required: true, message: '类型名称不能为空', trigger: 'blur' }],
  energyUnit: [{ required: true, message: '计量单位不能为空', trigger: 'change' }],
  coefficient: [{ required: true, message: '转为标准煤系数不能为空', trigger: 'blur' }],
  energyCategory: [{ required: true, message: '能源分类不能为空', trigger: 'change' }],
  status: [{ required: true, message: '状态不能为空', trigger: 'change' }]
})
const formRef = ref() // 表单 Ref

// 计量单位（远程查询）
const unitsOptions = ref<{ label: string; value: string }[]>([])
const unitLoading = ref(false)
const fetchUnits = debounce(async (query = '') => {
  unitLoading.value = true
  try {
    const params: any = { pageNo: 1, pageSize: 10 }
    if (query) params.measureName = query
    const res = await MeasureUnitApi.getMeasureUnitPage(params)
    unitsOptions.value = (res.list || []).map((m: any) => ({
      label: m.measureName,
      value: m.measureCode || m.measureName
    }))
  } finally {
    unitLoading.value = false
  }
}, 300)

const fetchUnitByCode = async (code: any) => {
  if (!code) return
  unitLoading.value = true
  try {
    const res = await MeasureUnitApi.getMeasureUnitPage({
      measureCode: code,
      pageNo: 1,
      pageSize: 1
    })
    if (res.list && res.list.length) {
      const m = res.list[0]
      const v = m.measureCode || m.measureName
      unitsOptions.value = [
        { label: m.measureName, value: v },
        ...unitsOptions.value.filter((o: any) => o.value !== v)
      ]
    }
  } finally {
    unitLoading.value = false
  }
}
const onUnitFocus = () => fetchUnits('')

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
      formData.value = await EnergyTypeApi.getEnergyType(id)
      // 确保编辑时能显示当前计量单位的 label
      await fetchUnitByCode((formData.value as any).energyUnit)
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
    const data = formData.value as unknown as EnergyType
    if (formType.value === 'create') {
      await EnergyTypeApi.createEnergyType(data)
      message.success(t('common.createSuccess'))
    } else {
      await EnergyTypeApi.updateEnergyType(data)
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
    energyCode: undefined,
    energyName: undefined,
    energyUnit: undefined,
    energyCategory: undefined,
    coefficient: undefined,
    status: 1,
    sort: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>
