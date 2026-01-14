<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      v-loading="formLoading"
    >
      <el-row>
        <el-col :span="12">
          <el-form-item label="设备编码" prop="equipmentCode">
            <el-input v-model="formData.equipmentCode" placeholder="请输入设备编码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="设备名称" prop="equipmentName">
            <el-input v-model="formData.equipmentName" placeholder="请输入设备名称" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="设备类型" prop="equipmentType">
            <el-select v-model="formData.equipmentType" placeholder="请选择设备类型">
              <el-option
                v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_EQUIPMENT_TYPE)"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="企业名称" prop="enterpriseId">
            <el-input v-model="formData.enterpriseId" placeholder="请输入企业名称" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="统一信用代码" prop="enterpriseCode">
            <el-input v-model="formData.enterpriseCode" placeholder="请输入统一信用代码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="车间编码" prop="workshopCode">
            <el-input v-model="formData.workshopCode" placeholder="请输入车间编码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="关键设备" prop="isKeyEquipment">
            <el-radio-group v-model="formData.isKeyEquipment">
              <el-radio
                v-for="dict in getBoolDictOptions(DICT_TYPE.INFRA_BOOLEAN_STRING)"
                :key="dict.value"
                :value="dict.value"
              >
                {{ dict.label }}
              </el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="状态" prop="status">
            <el-radio-group v-model="formData.status">
              <el-radio
                v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_EQUIPMENT_STATUS)"
                :key="dict.value"
                :value="dict.value"
              >
                {{ dict.label }}
              </el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="设备规格" prop="specifications">
            <el-input v-model="formData.specifications" placeholder="请输入设备规格" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="生产厂家" prop="manufacturer">
            <el-input v-model="formData.manufacturer" placeholder="请输入生产厂家" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="设备型号" prop="model">
            <el-input v-model="formData.model" placeholder="请输入设备型号" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="额定功率（kW）" prop="power">
            <el-input v-model="formData.power" placeholder="请输入额定功率（kW）" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="安装日期" prop="installDate">
            <el-date-picker
              v-model="formData.installDate"
              type="date"
              value-format="x"
              placeholder="选择安装日期"
            />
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

        <!--
        <el-col :span="12">
      <el-form-item label="年运行小时数（h）" prop="annualRunningHours">
        <el-input v-model="formData.annualRunningHours" placeholder="请输入年运行小时数（h）" />
      </el-form-item>
          </el-col>
          <el-col :span="12">
      <el-form-item label="碳排放因子（tCO₂e/kWh）" prop="carbonEmissionFactor">
        <el-input v-model="formData.carbonEmissionFactor" placeholder="请输入碳排放因子（tCO₂e/kWh）" />
      </el-form-item>
          </el-col>
          <el-col :span="12">
      <el-form-item label="数据来源" prop="dataSource">
        <el-input v-model="formData.dataSource" placeholder="请输入数据来源" />
      </el-form-item>
          </el-col>
          <el-col :span="12">
      <el-form-item label="上链哈希值" prop="blockHash">
        <el-input v-model="formData.blockHash" placeholder="请输入上链哈希值" />
      </el-form-item>
          </el-col>
          <el-col :span="12">
      <el-form-item label="上链状态：0-未上链 1-已上链 2-上链失败" prop="chainStatus">
        <el-select v-model="formData.chainStatus" placeholder="请选择上链状态：0-未上链 1-已上链 2-上链失败">
          <el-option label="请选择字典生成" value="" />
        </el-select>
      </el-form-item>
          </el-col>
          <el-col :span="12">
      <el-form-item label="链上交易ID" prop="chainTransactionId">
        <el-input v-model="formData.chainTransactionId" placeholder="请输入链上交易ID" />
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
        -->
      </el-row>
    </el-form>
    <template #footer>
      <el-button @click="submitForm" type="primary" :disabled="formLoading">确 定</el-button>
      <el-button @click="dialogVisible = false">取 消</el-button>
    </template>
  </Dialog>
</template>
<script setup lang="ts">
import { EquipmentApi, Equipment } from '@/api/carbon/equipment'
import { DICT_TYPE, getIntDictOptions, getBoolDictOptions } from '@/utils/dict'

/** 设备信息 表单 */
defineOptions({ name: 'EquipmentForm' })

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
  workshopId: undefined,
  workshopCode: undefined,
  equipmentCode: undefined,
  equipmentName: undefined,
  equipmentType: undefined,
  isKeyEquipment: undefined,
  status: undefined,
  specifications: undefined,
  manufacturer: undefined,
  model: undefined,
  power: undefined,
  installDate: undefined,
  commissionDate: undefined
  //   annualRunningHours: undefined,
  // carbonEmissionFactor: undefined,
  // dataSource: undefined,
  // blockHash: undefined,
  // chainStatus: undefined,
  // chainTransactionId: undefined,
  // chainTime: undefined
})
const formRules = reactive({
  enterpriseId: [{ required: true, message: '企业ID不能为空', trigger: 'blur' }],
  enterpriseCode: [{ required: true, message: '统一信用代码不能为空', trigger: 'blur' }],
  equipmentCode: [{ required: true, message: '设备编码不能为空', trigger: 'blur' }],
  equipmentName: [{ required: true, message: '设备名称不能为空', trigger: 'blur' }]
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
      formData.value = await EquipmentApi.getEquipment(id)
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
    const data = formData.value as unknown as Equipment
    if (formType.value === 'create') {
      await EquipmentApi.createEquipment(data)
      message.success(t('common.createSuccess'))
    } else {
      await EquipmentApi.updateEquipment(data)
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
    workshopId: undefined,
    workshopCode: undefined,
    equipmentCode: undefined,
    equipmentName: undefined,
    equipmentType: undefined,
    isKeyEquipment: undefined,
    status: undefined,
    specifications: undefined,
    manufacturer: undefined,
    model: undefined,
    power: undefined,
    installDate: undefined,
    commissionDate: undefined
    //   annualRunningHours: undefined,
    // carbonEmissionFactor: undefined,
    // dataSource: undefined,
    // blockHash: undefined,
    // chainStatus: undefined,
    // chainTransactionId: undefined,
    // chainTime: undefined
  }
  formRef.value?.resetFields()
}
</script>
