<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible" width="50%">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="车间编码" prop="workshopCode">
            <el-input v-model="formData.workshopCode" placeholder="请输入车间编码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="车间名称" prop="workshopName">
            <el-input v-model="formData.workshopName" placeholder="请输入车间名称" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="车间类型" prop="workshopType">
            <el-select v-model="formData.workshopType" placeholder="请选择车间类型">
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_WORKSHOP_TYPE)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              >
                {{ dict.label }}
              </el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="企业" prop="enterpriseId">
            <el-select
              v-model="formData.enterpriseId"
              filterable
              remote
              :remote-method="searchEnterprise"
              placeholder="请输入企业名称"
              clearable
              :loading="enterpriseLoading"
              class="!w-full"
              @change="onEnterpriseChange"
            >
              <el-option
                v-for="opt in enterpriseOptions"
                :key="opt.id"
                :label="opt.name + (opt.code ? ' (' + opt.code + ')' : '')"
                :value="opt.id"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="车间面积" prop="area">
            <div class="flex items-center">
              <el-input-number
                v-model="formData.area"
                :controls="false"
                :min="0"
                :precision="2"
                placeholder="请输入车间面积"
                class="!w-full"
              />
              <span class="ml-3">m&sup2;</span>
            </div>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="负责人" prop="manager">
            <el-input v-model="formData.manager" placeholder="请输入负责人" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="联系电话" prop="phone">
            <el-input v-model="formData.phone" placeholder="请输入联系电话" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="车间位置" prop="location">
            <el-input v-model="formData.location" placeholder="请输入车间位置" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="生产线数量" prop="productionLineCount">
            <div class="flex items-center">
              <el-input-number
                v-model="formData.productionLineCount"
                :controls="false"
                :min="0"
                :step="1"
                :precision="0"
                placeholder="请输入生产线数量"
                class="!w-full"
              />
              <span class="ml-3">条</span>
            </div>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="员工数量" prop="employeeCount">
            <div class="flex items-center">
              <el-input-number
                v-model="formData.employeeCount"
                :controls="false"
                :min="0"
                :step="1"
                :precision="0"
                placeholder="请输入员工数量"
                class="!w-full"
              />
              <span class="ml-3">人</span>
            </div>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="投产日期" prop="commissionDate">
            <el-date-picker
              v-model="formData.commissionDate"
              type="date"
              value-format="x"
              placeholder="选择投产日期"
            />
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
        <el-col :span="24">
          <el-form-item label="车间描述" prop="description">
            <textarea
              v-model="formData.description"
              placeholder="请输入车间描述"
              class="!w-1/1"
              rows="4"
            ></textarea>
            <!--
            <Editor v-model="formData.description" height="150px" />
            -->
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
import { WorkshopApi, Workshop } from '@/api/carbon/workshop'
import { EnterpriseApi } from '@/api/carbon/enterprise'
import { DICT_TYPE, getIntDictOptions } from '@/utils/dict'

/** 车间信息 表单 */
defineOptions({ name: 'WorkshopForm' })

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
  workshopCode: undefined,
  workshopName: undefined,
  workshopType: undefined,
  area: undefined,
  manager: undefined,
  phone: undefined,
  location: undefined,
  productionLineCount: undefined,
  employeeCount: undefined,
  status: 1,
  commissionDate: undefined,
  description: undefined
})
const formRules = reactive({
  enterpriseId: [{ required: true, message: '企业ID不能为空', trigger: 'blur' }],
  enterpriseCode: [{ required: true, message: '统一信用代码不能为空', trigger: 'blur' }],
  workshopCode: [{ required: true, message: '车间编码不能为空', trigger: 'blur' }],
  workshopName: [{ required: true, message: '车间名称不能为空', trigger: 'blur' }],
  phone: [
    {
      pattern: /^1[3-9]\d{9}$/,
      message: '请输入正确的联系电话',
      trigger: ['blur', 'change']
    }
  ],
  productionLineCount: [
    {
      validator: (_rule: any, value: any, callback: any) => {
        if (value === undefined || value === null || value === '') return callback()
        const num = Number(value)
        if (!Number.isInteger(num) || num < 0) return callback(new Error('请输入非负整数'))
        callback()
      },
      trigger: ['change', 'blur']
    }
  ],
  employeeCount: [
    {
      validator: (_rule: any, value: any, callback: any) => {
        if (value === undefined || value === null || value === '') return callback()
        const num = Number(value)
        if (!Number.isInteger(num) || num < 0) return callback(new Error('请输入非负整数'))
        callback()
      },
      trigger: ['change', 'blur']
    }
  ]
})
const formRef = ref() // 表单 Ref

const enterpriseOptions = ref<any[]>([])
const enterpriseLoading = ref(false)

const searchEnterprise = async (query: string) => {
  enterpriseLoading.value = true
  try {
    const params = { name: query, pageNo: 1, pageSize: 20 }
    const data = await EnterpriseApi.getEnterprisePage(params)
    enterpriseOptions.value = data.list || []
  } finally {
    enterpriseLoading.value = false
  }
}

const onEnterpriseChange = async (val: number | null) => {
  if (!val) {
    formData.value.enterpriseId = undefined
    formData.value.enterpriseCode = undefined
    return
  }
  const sel = enterpriseOptions.value.find((e) => e.id === val)
  if (sel) {
    formData.value.enterpriseId = sel.id
    formData.value.enterpriseCode = sel.code
  } else {
    try {
      const ent = await EnterpriseApi.getEnterprise(val as number)
      if (ent) {
        formData.value.enterpriseId = ent.id
        formData.value.enterpriseCode = ent.code
        enterpriseOptions.value = [ent]
      }
    } catch {}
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
      formData.value = await WorkshopApi.getWorkshop(id)
      // 加载当前所属企业以便下拉框显示已选项
      if (formData.value.enterpriseId) {
        enterpriseLoading.value = true
        try {
          const ent = await EnterpriseApi.getEnterprise(formData.value.enterpriseId)
          enterpriseOptions.value = ent ? [ent] : []
        } finally {
          enterpriseLoading.value = false
        }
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
  // 提交请求
  formLoading.value = true
  try {
    const data = formData.value as unknown as Workshop
    if (formType.value === 'create') {
      await WorkshopApi.createWorkshop(data)
      message.success(t('common.createSuccess'))
    } else {
      await WorkshopApi.updateWorkshop(data)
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
    workshopCode: undefined,
    workshopName: undefined,
    workshopType: undefined,
    area: undefined,
    manager: undefined,
    phone: undefined,
    location: undefined,
    productionLineCount: undefined,
    employeeCount: undefined,
    status: 1,
    commissionDate: undefined,
    description: undefined
  }
  enterpriseOptions.value = []
  formRef.value?.resetFields()
}
</script>
