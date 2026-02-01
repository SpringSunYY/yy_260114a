<template>
  <Dialog :title="dialogTitle" v-model="dialogVisible" :width="800">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="120px"
      v-loading="formLoading"
    >
      <el-row :gutter="20">
        <!-- <el-col :span="12">
          <el-form-item label="企业ID" prop="enterpriseId">
            <el-input v-model="formData.enterpriseId" placeholder="请输入企业ID" />
          </el-form-item>
        </el-col> -->

        <!-- <el-col :span="12">
          <el-form-item label="产品ID" prop="productId">
            <el-input v-model="formData.productId" placeholder="请输入产品ID" />
          </el-form-item>
        </el-col> -->
        <el-col :span="12">
          <el-form-item label="产品编码" prop="productCode">
            <el-input v-model="formData.productCode" placeholder="请输入产品编码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="产品名称" prop="productName">
            <el-input v-model="formData.productName" placeholder="请输入产品名称" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="产品规格" prop="productSpec">
            <el-input v-model="formData.productSpec" placeholder="请输入产品规格" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="产品型号" prop="productModel">
            <el-input v-model="formData.productModel" placeholder="请输入产品型号" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="产品类别" prop="productCategory">
            <el-input v-model="formData.productCategory" placeholder="请输入产品类别" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="社会信用代码" prop="enterpriseCode">
            <el-input v-model="formData.enterpriseCode" placeholder="请输入企业统一社会信用代码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="企业名称" prop="enterpriseName">
            <el-input v-model="formData.enterpriseName" placeholder="请输入企业名称" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="上报日期" prop="reportDate">
            <el-date-picker
              v-model="formData.reportDate"
              type="date"
              value-format="x"
              placeholder="选择报告日期"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="报告日期" prop="reportRange">
            <el-date-picker
              v-model="reportRange"
              type="daterange"
              value-format="x"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="生产批次" prop="productionBatch">
            <el-input v-model="formData.productionBatch" placeholder="请输入生产批次" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="生产日期" prop="productionDate">
            <el-date-picker
              v-model="formData.productionDate"
              type="date"
              value-format="x"
              placeholder="选择生产日期"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="原材料阶段排放" prop="rawMaterialEmission">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.rawMaterialEmission"
              placeholder="请输入原材料阶段排放"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="生产阶段排放" prop="productionEmission">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.productionEmission"
              placeholder="请输入生产阶段排放"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="运输阶段排放" prop="transportEmission">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.transportEmission"
              placeholder="请输入运输阶段排放"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="使用阶段排放" prop="usePhaseEmission">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.usePhaseEmission"
              placeholder="请输入使用阶段排放"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="废弃处置排放" prop="endOfLifeEmission">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.endOfLifeEmission"
              placeholder="请输入废弃处置排放"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="材料碳排放" prop="materialEmission">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.materialEmission"
              placeholder="请输入材料碳排放"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="能源碳排放" prop="energyEmission">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.energyEmission"
              placeholder="请输入能源碳排放"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="过程碳排放" prop="processEmission">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.processEmission"
              placeholder="请输入过程碳排放"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="运输碳排放" prop="transportationEmission">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.transportationEmission"
              placeholder="请输入运输碳排放"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="包装碳排放" prop="packagingEmission">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.packagingEmission"
              placeholder="请输入包装碳排放"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="废弃物处理排放" prop="wasteEmission">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.wasteEmission"
              placeholder="请输入废弃物处理排放"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="产品重量" prop="productWeight">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.productWeight"
              placeholder="请输入产品重量（kg）"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="重量单位" prop="weightUnit">
            <el-input v-model="formData.weightUnit" placeholder="请输入重量单位" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="产品体积" prop="productVolume">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.productVolume"
              placeholder="请输入产品体积（m³）"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="使用寿命" prop="serviceLife">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.serviceLife"
              placeholder="请输入使用寿命（年）"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="功能单位" prop="functionalUnit">
            <el-input v-model="formData.functionalUnit" placeholder="请输入功能单位" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="功能单位数量" prop="functionalQuantity">
            <el-input-number
              style="width: 100%"
              v-model="formData.functionalQuantity"
              placeholder="请输入功能单位数量"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="生产数量" prop="productionQuantity">
            <el-input-number
              style="width: 100%"
              v-model="formData.productionQuantity"
              placeholder="请输入生产数量"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="合格品数量" prop="qualifiedQuantity">
            <el-input-number
              style="width: 100%"
              v-model="formData.qualifiedQuantity"
              placeholder="请输入合格品数量"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="生产时长" prop="productionDuration">
            <el-input-number
              :precision="2"
              :controls="false"
              style="width: 100%"
              v-model="formData.productionDuration"
              placeholder="请输入生产时长（小时）"
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="生产车间" prop="productionWorkshop">
            <el-input v-model="formData.productionWorkshop" placeholder="请输入生产车间" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="生产线" prop="productionLine">
            <el-input v-model="formData.productionLine" placeholder="请输入生产线" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="计算方法" prop="calculationMethod">
            <el-input v-model="formData.calculationMethod" placeholder="请输入计算方法" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="计算标准" prop="calculationStandard">
            <el-input v-model="formData.calculationStandard" placeholder="请输入计算标准" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="数据取舍规则" prop="dataCutoff">
            <el-input v-model="formData.dataCutoff" placeholder="请输入数据取舍规则" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="分配方法" prop="allocationMethod">
            <el-input v-model="formData.allocationMethod" placeholder="请输入分配方法" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="系统边界描述" prop="systemBoundary">
            <el-input v-model="formData.systemBoundary" placeholder="请输入系统边界描述" />
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="备注" prop="remark">
            <el-input type="textarea" v-model="formData.remark" placeholder="请输入备注" />
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
    <!-- 子表的表单 -->
    <el-tabs v-model="subTabsName">
      <el-tab-pane label="碳排放明细" name="emissionDetail">
        <EmissionDetailSourceForm
          ref="emissionDetailSourceFormRef"
          :source-id="formData.id"
          source-type="PRODUCT"
          :source-code="formData.productCode"
        />
      </el-tab-pane>
    </el-tabs>
    <template #footer>
      <el-button @click="submitForm" type="primary" :disabled="formLoading">确 定</el-button>
      <el-button @click="dialogVisible = false">取 消</el-button>
    </template>
  </Dialog>
</template>
<script setup lang="ts">
import { ProductEmission, ProductEmissionApi } from '@/api/carbon/productEmission'
import EmissionDetailSourceForm from '@/views/carbon/emissionDetail/components/EmissionDetailSourceForm.vue'

/** 产品碳排放数据 表单 */
defineOptions({ name: 'ProductEmissionForm' })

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
  enterpriseName: undefined,
  productId: undefined,
  productCode: undefined,
  productName: undefined,
  productSpec: undefined,
  productModel: undefined,
  productCategory: undefined,
  reportDate: undefined,
  reportRange: undefined,
  reportStartDate: undefined,
  reportEndDate: undefined,
  productionBatch: undefined,
  productionDate: undefined,
  rawMaterialEmission: undefined,
  productionEmission: undefined,
  transportEmission: undefined,
  usePhaseEmission: undefined,
  endOfLifeEmission: undefined,
  materialEmission: undefined,
  energyEmission: undefined,
  processEmission: undefined,
  transportationEmission: undefined,
  packagingEmission: undefined,
  wasteEmission: undefined,
  productWeight: undefined,
  weightUnit: undefined,
  productVolume: undefined,
  serviceLife: undefined,
  functionalUnit: undefined,
  functionalQuantity: undefined,
  productionQuantity: undefined,
  qualifiedQuantity: undefined,
  productionDuration: undefined,
  productionWorkshop: undefined,
  productionLine: undefined,
  calculationMethod: undefined,
  calculationStandard: undefined,
  dataCutoff: undefined,
  allocationMethod: undefined,
  systemBoundary: undefined,
  remark: undefined
})
const formRules = reactive({
  enterpriseCode: [{ required: true, message: '企业统一社会信用代码不能为空', trigger: 'blur' }],
  enterpriseName: [{ required: true, message: '企业名称不能为空', trigger: 'blur' }],
  reportDate: [{ required: true, message: '上报日期不能为空', trigger: 'blur' }],
  productCode: [{ required: true, message: '产品编码不能为空', trigger: 'blur' }],
  reportRange: [
    {
      required: true,
      validator: (rule: any, value: any) => {
        if (!value || !Array.isArray(value) || value.length !== 2 || !value[0] || !value[1]) {
          return Promise.reject(new Error('报告日期不能为空'))
        }
        return Promise.resolve()
      },
      trigger: 'change'
    }
  ],
  productName: [{ required: true, message: '产品名称不能为空', trigger: 'blur' }]
})
const formRef = ref() // 表单 Ref

/** 子表的表单 */
const subTabsName = ref('emissionDetail')
const emissionDetailSourceFormRef = ref()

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
      formData.value = await ProductEmissionApi.getProductEmission(id)
      const s = (formData.value as any).reportStartDate
      const e = (formData.value as any).reportEndDate
      if (s || e) {
        ;(formData.value as any).reportRange = [s, e]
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
  // 校验子表单
  try {
    await emissionDetailSourceFormRef.value.validate()
  } catch (e) {
    subTabsName.value = 'emissionDetail'
    return
  }
  // 提交请求
  formLoading.value = true
  try {
    const data = formData.value as unknown as ProductEmission
    // 拼接子表的数据
    const emissionDetails = emissionDetailSourceFormRef.value.getData()
    emissionDetails.forEach((item) => {
      item.sourceType = 'PRODUCT'
      item.sourceCode = data.productCode
    })
    data.emissionDetails = emissionDetails
    if (formType.value === 'create') {
      await ProductEmissionApi.createProductEmission(data)
      message.success(t('common.createSuccess'))
    } else {
      await ProductEmissionApi.updateProductEmission(data)
      message.success(t('common.updateSuccess'))
    }
    dialogVisible.value = false
    // 发送操作成功的事件
    emit('success')
  } finally {
    formLoading.value = false
  }
}

/** 开始-结束范围绑定 */
const reportRange = computed({
  get: () => [formData.value.reportStartDate, formData.value.reportEndDate],
  set: (v: any) => {
    formData.value.reportStartDate = v?.[0]
    formData.value.reportEndDate = v?.[1]
  }
})

/** 重置表单 */
const resetForm = () => {
  formData.value = {
    id: undefined,
    enterpriseId: undefined,
    enterpriseCode: undefined,
    enterpriseName: undefined,
    productId: undefined,
    productCode: undefined,
    productName: undefined,
    productSpec: undefined,
    productModel: undefined,
    productCategory: undefined,
    reportDate: undefined,
    reportRange: undefined,
    reportStartDate: undefined,
    reportEndDate: undefined,
    productionBatch: undefined,
    productionDate: undefined,
    rawMaterialEmission: undefined,
    productionEmission: undefined,
    transportEmission: undefined,
    usePhaseEmission: undefined,
    endOfLifeEmission: undefined,
    materialEmission: undefined,
    energyEmission: undefined,
    processEmission: undefined,
    transportationEmission: undefined,
    packagingEmission: undefined,
    wasteEmission: undefined,
    productWeight: undefined,
    weightUnit: undefined,
    productVolume: undefined,
    serviceLife: undefined,
    functionalUnit: undefined,
    functionalQuantity: undefined,
    productionQuantity: undefined,
    qualifiedQuantity: undefined,
    productionDuration: undefined,
    productionWorkshop: undefined,
    productionLine: undefined,
    calculationMethod: undefined,
    calculationStandard: undefined,
    dataCutoff: undefined,
    allocationMethod: undefined,
    systemBoundary: undefined,
    remark: undefined
  }
  formRef.value?.resetFields()
}
</script>
