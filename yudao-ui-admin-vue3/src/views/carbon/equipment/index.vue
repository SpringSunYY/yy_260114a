<template>
  <ContentWrap>
    <!-- 搜索工作栏 -->
    <el-form
      class="-mb-15px"
      :model="queryParams"
      ref="queryFormRef"
      :inline="true"
      label-width="80px"
    >
      <el-form-item label="设备编码" prop="equipmentCode">
        <el-input
          v-model="queryParams.equipmentCode"
          placeholder="请输入设备编码"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="设备名称" prop="equipmentName">
        <el-input
          v-model="queryParams.equipmentName"
          placeholder="请输入设备名称"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="设备类型" prop="equipmentType">
        <el-select
          v-model="queryParams.equipmentType"
          placeholder="请选择设备类型"
          clearable
          class="!w-240px"
        >
          <el-option
            v-for="dict in getIntDictOptions(DICT_TYPE.CRM_CUSTOMER_INDUSTRY)"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="企业名称" prop="enterpriseId">
        <el-input
          v-model="queryParams.enterpriseId"
          placeholder="请输入企业名称"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="所属车间" prop="workshopId">
        <el-input
          v-model="queryParams.workshopId"
          placeholder="请输入所属车间"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <!-- <el-form-item label="车间编码" prop="workshopCode">
        <el-input
          v-model="queryParams.workshopCode"
          placeholder="请输入车间编码"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item> -->
      <el-form-item label="关键设备" prop="isKeyEquipment">
        <el-select
          v-model="queryParams.isKeyEquipment"
          placeholder="请选择是否关键设备"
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

      <el-form-item label="设备规格" prop="specifications">
        <el-input
          v-model="queryParams.specifications"
          placeholder="请输入设备规格"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="生产厂家" prop="manufacturer">
        <el-input
          v-model="queryParams.manufacturer"
          placeholder="请输入生产厂家"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="设备型号" prop="model">
        <el-input
          v-model="queryParams.model"
          placeholder="请输入设备型号"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="额定功率（kW）" prop="power">
        <el-input
          v-model="queryParams.power"
          placeholder="请输入额定功率（kW）"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="安装日期" prop="installDate">
        <el-date-picker
          v-model="queryParams.installDate"
          value-format="YYYY-MM-DD HH:mm:ss"
          type="daterange"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-220px"
        />
      </el-form-item>
      <el-form-item label="投产日期" prop="commissionDate">
        <el-date-picker
          v-model="queryParams.commissionDate"
          value-format="YYYY-MM-DD HH:mm:ss"
          type="daterange"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-220px"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable class="!w-240px">
          <el-option
            v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_EQUIPMENT_STATUS)"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <!--
      <el-form-item label="年运行小时数（h）" prop="annualRunningHours">
        <el-input
          v-model="queryParams.annualRunningHours"
          placeholder="请输入年运行小时数（h）"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="碳排放因子（tCO₂e/kWh）" prop="carbonEmissionFactor">
        <el-input
          v-model="queryParams.carbonEmissionFactor"
          placeholder="请输入碳排放因子（tCO₂e/kWh）"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="数据来源" prop="dataSource">
        <el-input
          v-model="queryParams.dataSource"
          placeholder="请输入数据来源"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="上链哈希值" prop="blockHash">
        <el-input
          v-model="queryParams.blockHash"
          placeholder="请输入上链哈希值"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="上链状态：0-未上链 1-已上链 2-上链失败" prop="chainStatus">
        <el-select
          v-model="queryParams.chainStatus"
          placeholder="请选择上链状态：0-未上链 1-已上链 2-上链失败"
          clearable
          class="!w-240px"
        >
          <el-option label="请选择字典生成" value="" />
        </el-select>
      </el-form-item>
      <el-form-item label="链上交易ID" prop="chainTransactionId">
        <el-input
          v-model="queryParams.chainTransactionId"
          placeholder="请输入链上交易ID"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="上链时间" prop="chainTime">
        <el-date-picker
          v-model="queryParams.chainTime"
          value-format="YYYY-MM-DD HH:mm:ss"
          type="daterange"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-220px"
        />
      </el-form-item>
      -->
      <!-- <el-form-item label="创建时间" prop="createTime">
        <el-date-picker
          v-model="queryParams.createTime"
          value-format="YYYY-MM-DD HH:mm:ss"
          type="daterange"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-220px"
        />
      </el-form-item> -->
      <el-form-item>
        <el-button @click="handleQuery"><Icon icon="ep:search" class="mr-5px" /> 搜索</el-button>
        <el-button @click="resetQuery"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button>
        <el-button
          type="primary"
          plain
          @click="openForm('create')"
          v-hasPermi="['carbon:equipment:create']"
        >
          <Icon icon="ep:plus" class="mr-5px" /> 新增
        </el-button>
        <el-button
          type="success"
          plain
          @click="handleExport"
          :loading="exportLoading"
          v-hasPermi="['carbon:equipment:export']"
        >
          <Icon icon="ep:download" class="mr-5px" /> 导出
        </el-button>
        <el-button
          type="danger"
          plain
          :disabled="isEmpty(checkedIds)"
          @click="handleDeleteBatch"
          v-hasPermi="['carbon:equipment:delete']"
        >
          <Icon icon="ep:delete" class="mr-5px" /> 批量删除
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 列表 -->
  <ContentWrap>
    <el-table
      row-key="id"
      v-loading="loading"
      :data="list"
      :stripe="true"
      :show-overflow-tooltip="true"
      @selection-change="handleRowCheckboxChange"
    >
      <el-table-column type="selection" width="30" />
      <!-- <el-table-column label="主键ID" align="center" prop="id" />
      <el-table-column label="企业ID" align="center" prop="enterpriseId" />
      <el-table-column label="统一信用代码" align="center" prop="enterpriseCode" /> -->

      <el-table-column label="车间编码" align="center" prop="workshopCode" />
      <el-table-column label="设备名称" align="center" prop="equipmentName" />
      <el-table-column label="设备编码" align="center" prop="equipmentCode" />
      <el-table-column label="设备类型" align="center" prop="equipmentType" />
      <el-table-column label="是否关键设备" align="center" prop="isKeyEquipment" />
      <el-table-column label="所属车间ID" align="center" prop="workshopId" />
      <el-table-column label="设备规格" align="center" prop="specifications" />
      <el-table-column label="生产厂家" align="center" prop="manufacturer" />
      <el-table-column label="设备型号" align="center" prop="model" />
      <el-table-column label="额定功率（kW）" align="center" prop="power" />
      <el-table-column label="安装日期" align="center" prop="installDate" />
      <el-table-column label="投产日期" align="center" prop="commissionDate" />
      <!--
      <el-table-column label="年运行小时数（h）" align="center" prop="annualRunningHours" />
      <el-table-column label="碳排放因子（tCO₂e/kWh）" align="center" prop="carbonEmissionFactor" />
      <el-table-column label="数据来源" align="center" prop="dataSource" />
      <el-table-column label="上链哈希值" align="center" prop="blockHash" />
      <el-table-column label="上链状态：0-未上链 1-已上链 2-上链失败" align="center" prop="chainStatus" />
      <el-table-column label="链上交易ID" align="center" prop="chainTransactionId" />
      <el-table-column
        label="上链时间"
        align="center"
        prop="chainTime"
        :formatter="dateFormatter"
        width="180px"
      />
      -->
      <el-table-column label="状态" align="center" prop="status">
        <template #default="scope">
          <dict-tag :type="DICT_TYPE.CARBON_EQUIPMENT_STATUS" :value="scope.row.status" />
        </template>
      </el-table-column>
      <el-table-column
        label="创建时间"
        align="center"
        prop="createTime"
        :formatter="dateFormatter"
        width="180px"
      />
      <el-table-column label="操作" align="center" min-width="160px">
        <template #default="scope">
          <el-button
            link
            type="primary"
            @click="openForm('update', scope.row.id)"
            v-hasPermi="['carbon:equipment:update']"
          >
            编辑
          </el-button>
          <el-button link type="info" @click="openChainInfo(scope.row.id)">
            查看上链信息
          </el-button>
          <el-button
            link
            type="danger"
            @click="handleDelete(scope.row.id)"
            v-hasPermi="['carbon:equipment:delete']"
          >
            删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>
    <!-- 分页 -->
    <Pagination
      :total="total"
      v-model:page="queryParams.pageNo"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />
  </ContentWrap>

  <!-- 表单弹窗：添加/修改 -->
  <EquipmentForm ref="formRef" @success="getList" />

  <!-- 查看上链信息弹窗 -->
  <el-dialog title="查看上链信息" v-model="chainDialogVisible" width="520px" :close-on-click-modal="false">
    <el-form :model="chainData" label-width="120px" v-loading="chainLoading">
      <el-form-item label="上链哈希值">
        <el-input v-model="chainData.blockHash" disabled />
      </el-form-item>
      <el-form-item label="上链状态">
        <el-input :value="chainStatusText(chainData.chainStatus)" disabled />
      </el-form-item>
      <el-form-item label="链上交易ID">
        <el-input v-model="chainData.chainTransactionId" disabled />
      </el-form-item>
      <el-form-item label="上链时间">
        <el-input :value="chainData.chainTime ? dateFormatter(chainData.chainTime) : ''" disabled />
      </el-form-item>
      <el-form-item label="数据来源">
        <el-input v-model="chainData.dataSource" disabled />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="chainDialogVisible = false">取 消</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { isEmpty } from '@/utils/is'
import { dateFormatter } from '@/utils/formatTime'
import download from '@/utils/download'
import { DICT_TYPE, getIntDictOptions, getBoolDictOptions } from '@/utils/dict'
import { EquipmentApi, Equipment } from '@/api/carbon/equipment'
import EquipmentForm from './EquipmentForm.vue'

/** 设备信息 列表 */
defineOptions({ name: 'CarbonEquipment' })

const message = useMessage() // 消息弹窗
const { t } = useI18n() // 国际化

const loading = ref(true) // 列表的加载中
const list = ref<Equipment[]>([]) // 列表的数据
const total = ref(0) // 列表的总页数
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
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
  installDate: [],
  commissionDate: [],
  annualRunningHours: undefined,
  carbonEmissionFactor: undefined,
  dataSource: undefined,
  blockHash: undefined,
  chainStatus: undefined,
  chainTransactionId: undefined,
  chainTime: [],
  createTime: []
})
const queryFormRef = ref() // 搜索的表单
const exportLoading = ref(false) // 导出的加载中

/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    const data = await EquipmentApi.getEquipmentPage(queryParams)
    list.value = data.list
    total.value = data.total
  } finally {
    loading.value = false
  }
}

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.pageNo = 1
  getList()
}

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value.resetFields()
  handleQuery()
}

/** 添加/修改操作 */
const formRef = ref()
const openForm = (type: string, id?: number) => {
  formRef.value.open(type, id)
}

/** 删除按钮操作 */
const handleDelete = async (id: number) => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    // 发起删除
    await EquipmentApi.deleteEquipment(id)
    message.success(t('common.delSuccess'))
    // currentRow.value = {}
    // 刷新列表
    await getList()
  } catch {}
}

/** 批量删除设备信息 */
const handleDeleteBatch = async () => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    await EquipmentApi.deleteEquipmentList(checkedIds.value)
    checkedIds.value = []
    message.success(t('common.delSuccess'))
    await getList()
  } catch {}
}

const checkedIds = ref<number[]>([])
const handleRowCheckboxChange = (records: Equipment[]) => {
  checkedIds.value = records.map((item) => item.id!)
}

/** 导出按钮操作 */
const handleExport = async () => {
  try {
    // 导出的二次确认
    await message.exportConfirm()
    // 发起导出
    exportLoading.value = true
    const data = await EquipmentApi.exportEquipment(queryParams)
    download.excel(data, '设备信息.xls')
  } catch {
  } finally {
    exportLoading.value = false
  }
}

// 查看上链信息弹窗
const chainDialogVisible = ref(false)
const chainLoading = ref(false)
const chainData = reactive({
  blockHash: undefined,
  chainStatus: undefined,
  chainTransactionId: undefined,
  chainTime: undefined,
  dataSource: undefined
})

const chainStatusText = (status: number | undefined) => {
  if (status === 0) return '未上链'
  if (status === 1) return '已上链'
  if (status === 2) return '上链失败'
  return ''
}

const openChainInfo = async (id: number) => {
  chainDialogVisible.value = true
  chainLoading.value = true
  try {
    const data = await EquipmentApi.getEquipment(id)
    chainData.blockHash = data.blockHash
    chainData.chainStatus = data.chainStatus
    chainData.chainTransactionId = data.chainTransactionId
    chainData.chainTime = data.chainTime
    chainData.dataSource = data.dataSource
  } finally {
    chainLoading.value = false
  }
}

/** 初始化 **/
onMounted(() => {
  getList()
})
</script>
