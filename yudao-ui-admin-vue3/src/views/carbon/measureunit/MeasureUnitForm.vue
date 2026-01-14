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
          <el-form-item label="单位编码" prop="measureCode">
            <el-input v-model="formData.measureCode" placeholder="请输入单位编码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="单位名称" prop="measureName">
            <el-input v-model="formData.measureName" placeholder="请输入单位名称" />
          </el-form-item>
        </el-col>
        <!-- <el-col :span="12">
          <el-form-item label="是否主单位" prop="primaryFlag">
            <el-radio-group v-model="formData.primaryFlag">
              <el-radio :value="1">是</el-radio>
              <el-radio :value="0">否</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col :span="12" v-if="formData.primaryFlag == 0">
          <el-form-item label="主单位" prop="primaryId">
            <el-select v-model="formData.primaryId" placeholder="请选择主单位">
              <el-option label="请选择字典生成" value="1" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12" v-if="formData.primaryFlag == 0">
          <el-form-item label="与主单位换算比例" prop="changeRate">
            <el-input v-model="formData.changeRate" placeholder="请输入与主单位换算比例" />
          </el-form-item>
        </el-col> -->
        <el-col :span="12">
          <el-form-item label="状态" prop="enableFlag">
            <el-select v-model="formData.enableFlag" placeholder="请选择状态">
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.COMMON_STATUS)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="备注" prop="remark">
            <el-input
              type="textarea"
              :rows="3"
              v-model="formData.remark"
              placeholder="请输入备注"
            />
          </el-form-item>
        </el-col>

        <!-- <el-col :span="12">
          <el-form-item label="预留字段1" prop="attr1">
            <el-input v-model="formData.attr1" placeholder="请输入预留字段1" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="预留字段2" prop="attr2">
            <el-input v-model="formData.attr2" placeholder="请输入预留字段2" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="预留字段3" prop="attr3">
            <el-input v-model="formData.attr3" placeholder="请输入预留字段3" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="预留字段4" prop="attr4">
            <el-input v-model="formData.attr4" placeholder="请输入预留字段4" />
          </el-form-item>
        </el-col> -->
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
import { MeasureUnitApi, MeasureUnit } from '@/api/carbon/measureunit'
import { CommonStatusEnum } from '@/utils/constants'

/** 计量单位 表单 */
defineOptions({ name: 'MeasureUnitForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  id: undefined,
  measureCode: undefined,
  measureName: undefined,
  primaryFlag: 1,
  primaryId: undefined,
  changeRate: undefined,
  enableFlag: CommonStatusEnum.ENABLE,
  remark: undefined
  // attr1: undefined,
  // attr2: undefined,
  // attr3: undefined,
  // attr4: undefined
})
const formRules = reactive({
  measureCode: [{ required: true, message: '单位编码不能为空', trigger: 'blur' }],
  measureName: [{ required: true, message: '单位名称不能为空', trigger: 'blur' }],
  // primaryFlag: [{ required: true, message: '是否是主单位不能为空', trigger: 'change' }],
  enableFlag: [{ required: true, message: '状态不能为空', trigger: 'change' }]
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
      formData.value = await MeasureUnitApi.getMeasureUnit(id)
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
    const data = formData.value as unknown as MeasureUnit
    if (formType.value === 'create') {
      await MeasureUnitApi.createMeasureUnit(data)
      message.success(t('common.createSuccess'))
    } else {
      await MeasureUnitApi.updateMeasureUnit(data)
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
    measureCode: undefined,
    measureName: undefined,
    primaryFlag: 1,
    primaryId: undefined,
    changeRate: undefined,
    enableFlag: CommonStatusEnum.ENABLE,
    remark: undefined
    // attr1: undefined,
    // attr2: undefined,
    // attr3: undefined,
    // attr4: undefined
  }
  formRef.value?.resetFields()
}
</script>
