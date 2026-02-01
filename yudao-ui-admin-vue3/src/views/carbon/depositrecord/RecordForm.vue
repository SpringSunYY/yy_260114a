<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible" width="800px">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="业务类型" prop="bizType">
            <el-select v-model="formData.bizType" placeholder="请选择业务类型">
              <el-option
                v-for="dict in getStrDictOptions(DICT_TYPE.CARBON_DEPOSIT_BIZ_TYPE)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="业务编号" prop="bizId">
            <el-input v-model="formData.bizId" placeholder="请输入业务编号" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="业务流水号" prop="bizNo">
            <el-input v-model="formData.bizNo" placeholder="请输入业务流水号" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="订单ID" prop="orderId">
            <el-input v-model="formData.orderId" placeholder="请输入订单ID，唯一索引" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="交易哈希" prop="txHash">
            <el-input v-model="formData.txHash" placeholder="请输入交易哈希" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="链ID" prop="chainId">
            <el-input v-model="formData.chainId" placeholder="请输入链ID" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="账户名" prop="account">
            <el-input v-model="formData.account" placeholder="请输入账户名" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="KMS密钥ID" prop="kmsId">
            <el-input v-model="formData.kmsId" placeholder="请输入KMS密钥ID" />
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="原始存证内容（加密存储）" prop="depositContent">
            <Editor v-model="formData.depositContent" height="150px" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="内容哈希值，用于校验" prop="contentHash">
            <el-input v-model="formData.contentHash" placeholder="请输入内容哈希值，用于校验" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="文件存储路径/键（如OSS key）" prop="fileKey">
            <el-input v-model="formData.fileKey" placeholder="请输入文件存储路径/键（如OSS key）" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="文件哈希值" prop="fileHash">
            <el-input v-model="formData.fileHash" placeholder="请输入文件哈希值" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-select
            v-model="formData.depositStatus"
            placeholder="请选择存证状态"
            clearable
            class="!w-240px"
          >
            <el-option
              v-for="dict in getStrDictOptions(DICT_TYPE.CHAIN_DEPOSIT_STATUS)"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-col>
        <el-col :span="12">
          <el-select
            v-model="formData.verifyStatus"
            placeholder="请选择验证状态"
            clearable
            class="!w-240px"
          >
            <el-option
              v-for="dict in getStrDictOptions(DICT_TYPE.CHAIN_DEPOSIT_VERIFY_STATUS)"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-col>
        <el-col :span="12">
          <el-form-item label="区块高度" prop="blockNumber">
            <el-input v-model="formData.blockNumber" placeholder="请输入区块高度" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="区块时间" prop="blockTime">
            <el-date-picker
              v-model="formData.blockTime"
              type="date"
              value-format="x"
              placeholder="选择区块时间"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="gas消耗" prop="gasUsed">
            <el-input v-model="formData.gasUsed" placeholder="请输入gas消耗" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="结果码" prop="resultCode">
            <el-input v-model="formData.resultCode" placeholder="请输入结果码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="执行代码" prop="execCode">
            <el-input v-model="formData.execCode" placeholder="请输入执行代码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="交易完成" prop="txFinish">
            <el-select
              v-model="formData.txFinish"
              placeholder="请选择交易是否完成"
              clearable
              class="!w-240px"
            >
              <el-option
                v-for="dict in getBoolDictOptions(DICT_TYPE.INFRA_BOOLEAN_STRING)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="交易成功" prop="txSuccess">
            <el-select
              v-model="formData.txSuccess"
              placeholder="请选择交易是否成功"
              clearable
              class="!w-240px"
            >
              <el-option
                v-for="dict in getBoolDictOptions(DICT_TYPE.INFRA_BOOLEAN_STRING)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="交易错误信息" prop="txErrorMsg">
            <el-input v-model="formData.txErrorMsg" placeholder="请输入交易错误信息" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="存证时间（业务时间）" prop="depositTime">
            <el-date-picker
              v-model="formData.depositTime"
              type="date"
              value-format="x"
              placeholder="选择存证时间（业务时间）"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="上链时间" prop="chainTime">
            <el-date-picker
              v-model="formData.chainTime"
              type="date"
              value-format="x"
              placeholder="选择上链时间"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="验证时间" prop="verifyTime">
            <el-date-picker
              v-model="formData.verifyTime"
              type="date"
              value-format="x"
              placeholder="选择验证时间"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="扩展元数据" prop="metadata">
            <el-input v-model="formData.metadata" placeholder="请输入扩展元数据" />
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
import { DICT_TYPE, getBoolDictOptions, getStrDictOptions } from '@/utils/dict'
import { RecordApi, Record } from '@/api/carbon/depositrecord'

/** 存证记录 表单 */
defineOptions({ name: 'RecordForm' })

const { t } = useI18n() // 国际化
const message = useMessage() // 消息弹窗

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中：1）修改时的数据加载；2）提交的按钮禁用
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref({
  id: undefined,
  bizType: undefined,
  bizId: undefined,
  bizNo: undefined,
  orderId: undefined,
  txHash: undefined,
  chainId: undefined,
  account: undefined,
  kmsId: undefined,
  depositContent: undefined,
  contentHash: undefined,
  fileKey: undefined,
  fileHash: undefined,
  depositStatus: undefined,
  verifyStatus: undefined,
  blockNumber: undefined,
  blockTime: undefined,
  gasUsed: undefined,
  resultCode: undefined,
  execCode: undefined,
  txFinish: undefined,
  txSuccess: undefined,
  txErrorMsg: undefined,
  depositTime: undefined,
  chainTime: undefined,
  verifyTime: undefined,
  metadata: undefined
})
const formRules = reactive({
  bizType: [
    {
      required: true,
      message: '业务类型：CONTRACT合同、INVOICE发票、CERTIFICATE证书等不能为空',
      trigger: 'change'
    }
  ],
  bizId: [{ required: true, message: '业务编号不能为空', trigger: 'blur' }],
  orderId: [{ required: true, message: '订单ID，唯一索引不能为空', trigger: 'blur' }],
  chainId: [{ required: true, message: '链ID不能为空', trigger: 'blur' }],
  account: [{ required: true, message: '账户名不能为空', trigger: 'blur' }],
  kmsId: [{ required: true, message: 'KMS密钥ID不能为空', trigger: 'blur' }],
  contentHash: [{ required: true, message: '内容哈希值，用于校验不能为空', trigger: 'blur' }],
  depositStatus: [
    {
      required: true,
      message: '存证状态：0-待存证，1-存证中，2-存证成功，3-存证失败不能为空',
      trigger: 'blur'
    }
  ],
  verifyStatus: [
    {
      required: true,
      message: '验证状态：0-未验证，1-验证通过，2-验证失败不能为空',
      trigger: 'blur'
    }
  ],
  depositTime: [{ required: true, message: '存证时间（业务时间）不能为空', trigger: 'blur' }]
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
      formData.value = await RecordApi.getRecord(id)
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
    const data = formData.value as unknown as Record
    if (formType.value === 'create') {
      await RecordApi.createRecord(data)
      message.success(t('common.createSuccess'))
    } else {
      await RecordApi.updateRecord(data)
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
    bizType: undefined,
    bizId: undefined,
    bizNo: undefined,
    orderId: undefined,
    txHash: undefined,
    chainId: undefined,
    account: undefined,
    kmsId: undefined,
    depositContent: undefined,
    contentHash: undefined,
    fileKey: undefined,
    fileHash: undefined,
    depositStatus: undefined,
    verifyStatus: undefined,
    blockNumber: undefined,
    blockTime: undefined,
    gasUsed: undefined,
    resultCode: undefined,
    execCode: undefined,
    txFinish: undefined,
    txSuccess: undefined,
    txErrorMsg: undefined,
    depositTime: undefined,
    chainTime: undefined,
    verifyTime: undefined,
    metadata: undefined
  }
  formRef.value?.resetFields()
}
</script>
