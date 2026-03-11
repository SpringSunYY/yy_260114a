<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible" width="800px">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="130px"
      v-loading="formLoading"
    >
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="账户名称" prop="accountName">
            <el-input v-model="formData.accountName" placeholder="请输入账户名称" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="账户地址" prop="tenantId">
            <el-input v-model="formData.account" placeholder="请输入账户地址" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="密钥托管" prop="configType">
            <el-select v-model="formData.configType" placeholder="请选择是否密钥托管">
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_ACCOUNT_CONFIG_TYPE)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12" v-if="formData.configType === 1">
          <el-form-item label="KMSID" prop="kmsId">
            <template #label>
              <Tooltip message="托管账户对应的kmsId，非托管账户可不填" title="KMSID" />
            </template>

            <el-input v-model="formData.kmsId" placeholder="请输入KMSID" />
          </el-form-item>
        </el-col>

        <el-col :span="12">
          <el-form-item label="链编号" prop="chainId">
            <el-input v-model="formData.chainId" placeholder="请输入链编号" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="access-id" prop="accessId">
            <el-input v-model="formData.accessId" placeholder="请输入访问编号" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="访问密钥路径" prop="accessKeyPath">
            <el-input v-model="formData.accessKeyPath" placeholder="请输入访问密钥路径" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="REST接口地址" prop="restUrl">
            <el-input v-model="formData.restUrl" placeholder="请输入REST接口地址" />
          </el-form-item>
        </el-col>

        <el-col :span="12">
          <el-form-item label="默认gas值" prop="defaultGas">
            <el-input-number
              :min="0"
              :controls="false"
              style="width: 100%"
              v-model="formData.defaultGas"
              placeholder="请输入默认gas值"
            />
          </el-form-item>
        </el-col>

        <!-- <el-col :span="12">
          <el-form-item label="扩展配置" prop="metadata">
            <el-input v-model="formData.metadata" placeholder="请输入扩展配置" />
          </el-form-item>
        </el-col> -->
        <el-col :span="12">
          <el-form-item label="状态" prop="status">
            <el-select v-model="formData.status" placeholder="请选择状态">
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_COMMON_STATUS)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <!-- <el-col :span="12">
          <el-form-item label="最后使用时间" prop="lastUseTime">
            <el-date-picker
              v-model="formData.lastUseTime"
              type="date"
              value-format="x"
              placeholder="选择最后使用时间"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="总存证次数" prop="totalDepositCount">
            <el-input v-model="formData.totalDepositCount" placeholder="请输入总存证次数" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="成功存证次数" prop="successDepositCount">
            <el-input v-model="formData.successDepositCount" placeholder="请输入成功存证次数" />
          </el-form-item>
        </el-col> -->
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
import { AccountApi, Account } from '@/api/carbon/account'

/** 碳排账户配置 表单 */
defineOptions({ name: 'AccountForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  id: undefined,
  accountName: undefined,
  account: undefined,
  chainId: 'a00e36c5',
  kmsId: undefined,
  accessId: '3EyNwA16VARXUADD',
  accessKeyPath: 'https://rest.baas.alipay.com',
  restUrl: 'rest/access.key',
  status: 1,
  defaultGas: undefined,
  configType: undefined,
  description: undefined,
  metadata: undefined,
  lastUseTime: undefined,
  totalDepositCount: undefined,
  successDepositCount: undefined
})
const formRules = reactive({
  accountName: [{ required: true, message: '账户名称不能为空', trigger: 'blur' }],
  account: [{ required: true, message: '账户地址不能为空', trigger: 'blur' }],
  chainId: [{ required: true, message: '链编号不能为空', trigger: 'blur' }],
  kmsId: [{ required: true, message: 'KMS密钥不能为空', trigger: 'blur' }],
  accessId: [{ required: true, message: '访问编号不能为空', trigger: 'blur' }],
  accessKeyPath: [{ required: true, message: '访问密钥路径不能为空', trigger: 'blur' }],
  restUrl: [{ required: true, message: 'REST接口地址不能为空', trigger: 'blur' }],
  status: [{ required: true, message: '状态：0-禁用，1-启用不能为空', trigger: 'change' }],
  configType: [
    { required: true, message: '配置类型：KMS密钥托管、SELF非托管不能为空', trigger: 'change' }
  ]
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
      formData.value = await AccountApi.getAccount(id)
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
    const data = formData.value as unknown as Account
    if (formType.value === 'create') {
      await AccountApi.createAccount(data)
      message.success(t('common.createSuccess'))
    } else {
      await AccountApi.updateAccount(data)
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
    accountName: undefined,
    account: undefined,
    chainId: 'a00e36c5',
    kmsId: undefined,
    accessId: '3EyNwA16VARXUADD',
    accessKeyPath: 'https://rest.baas.alipay.com',
    restUrl: 'rest/access.key',
    status: 1,
    defaultGas: undefined,
    configType: undefined,
    description: undefined,
    metadata: undefined,
    lastUseTime: undefined,
    totalDepositCount: undefined,
    successDepositCount: undefined
  }
  formRef.value?.resetFields()
}
</script>
