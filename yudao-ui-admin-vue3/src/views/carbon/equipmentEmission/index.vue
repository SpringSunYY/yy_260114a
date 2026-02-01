<template>
  <ContentWrap>
    <!-- 搜索工作栏 -->
    <el-form
      class="-mb-15px"
      :model="queryParams"
      ref="queryFormRef"
      :inline="true"
      label-width="68px"
    >
      <!-- <el-form-item label="企业名称" prop="enterpriseName">
        <el-input
          v-model="queryParams.enterpriseName"
          placeholder="请输入企业名称"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="车间编码" prop="workshopCode">
        <el-input
          v-model="queryParams.workshopCode"
          placeholder="请输入车间编码"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item> -->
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
        <el-input
          v-model="queryParams.equipmentType"
          placeholder="请输入设备类型"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="报告日期" prop="reportDate">
        <el-date-picker
          v-model="queryParams.reportDate"
          value-format="YYYY-MM-DD HH:mm:ss"
          type="daterange"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-220px"
        />
      </el-form-item>
      <!-- <el-form-item label="开始日期" prop="reportStartDate">
        <el-date-picker
          v-model="queryParams.reportStartDate"
          value-format="YYYY-MM-DD HH:mm:ss"
          type="daterange"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-220px"
        />
      </el-form-item>
      <el-form-item label="结束日期" prop="reportEndDate">
        <el-date-picker
          v-model="queryParams.reportEndDate"
          value-format="YYYY-MM-DD HH:mm:ss"
          type="daterange"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-220px"
        />
      </el-form-item>
      <el-form-item label="能耗单位" prop="energyUnit">
        <el-input
          v-model="queryParams.energyUnit"
          placeholder="请输入能耗单位"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="产出单位" prop="outputUnit">
        <el-input
          v-model="queryParams.outputUnit"
          placeholder="请输入产出单位"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="数据状态" prop="dataStatus">
        <el-select
          v-model="queryParams.dataStatus"
          placeholder="请选择数据状态"
          clearable
          class="!w-240px"
        >
          <el-option
            v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_DATA_STATUS)"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item> -->
      <el-form-item label="存证状态" prop="depositStatus">
        <el-select
          v-model="queryParams.depositStatus"
          placeholder="请选择存证状态"
          clearable
          class="!w-240px"
        >
          <el-option
            v-for="dict in getIntDictOptions(DICT_TYPE.CHAIN_DEPOSIT_STATUS)"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="创建者" prop="creator">
        <el-input
          v-model="queryParams.creator"
          placeholder="请输入创建者"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="创建时间" prop="createTime">
        <el-date-picker
          v-model="queryParams.createTime"
          value-format="YYYY-MM-DD HH:mm:ss"
          type="daterange"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-220px"
        />
      </el-form-item>
      <el-form-item>
        <el-button @click="handleQuery">
          <Icon icon="ep:search" class="mr-5px" />
          搜索
        </el-button>
        <el-button @click="resetQuery">
          <Icon icon="ep:refresh" class="mr-5px" />
          重置
        </el-button>
        <el-button
          type="primary"
          plain
          @click="openForm('create')"
          v-hasPermi="['carbon:equipment-emission:create']"
        >
          <Icon icon="ep:plus" class="mr-5px" />
          新增
        </el-button>
        <el-button
          type="success"
          plain
          @click="handleExport"
          :loading="exportLoading"
          v-hasPermi="['carbon:equipment-emission:export']"
        >
          <Icon icon="ep:download" class="mr-5px" />
          导出
        </el-button>
        <el-button
          type="danger"
          plain
          :disabled="isEmpty(checkedIds)"
          @click="handleDeleteBatch"
          v-hasPermi="['carbon:equipment-emission:delete']"
        >
          <Icon icon="ep:delete" class="mr-5px" />
          批量删除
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
      <el-table-column type="selection" width="35" />
      <!-- <el-table-column label="主键ID" align="center" prop="id" /> -->

      <!-- <el-table-column label="设备ID" align="center" prop="equipmentId" /> -->
      <el-table-column
        label="设备编码"
        align="center"
        prop="equipmentCode"
        fixed="left"
        width="120"
      />
      <el-table-column
        label="设备名称"
        align="center"
        prop="equipmentName"
        fixed="left"
        width="140"
      />
      <el-table-column
        label="设备类型"
        align="center"
        prop="equipmentType"
        fixed="left"
        width="160"
      />
      <el-table-column
        label="上报日期"
        align="center"
        prop="reportDate"
        :formatter="dateFormatter2"
        fixed="left"
        width="100"
      />
      <el-table-column label="报告日期" align="center" width="175">
        <template #default="{ row }">
          <div
            >{{ formatDate(row.reportStartDate, 'YYYY-MM-DD') }}&nbsp;~&nbsp;
            {{ formatDate(row.reportEndDate, 'YYYY-MM-DD') }}</div
          >
        </template>
      </el-table-column>
      <!--  <el-table-column label="企业ID" align="center" prop="enterpriseId" />
      <el-table-column label="企业统一社会信用代码" align="center" prop="enterpriseCode" /> -->
      <el-table-column label="企业名称" align="center" prop="enterpriseName" width="170" />
      <!-- <el-table-column label="车间ID" align="center" prop="workshopId" /> -->
      <el-table-column label="车间编码" align="center" prop="workshopCode" />
      <el-table-column label="额定功率" align="center" prop="ratedPower" />
      <el-table-column label="实际功率" align="center" prop="actualPower" />
      <el-table-column label="负载率" align="center" prop="loadRate" />
      <el-table-column label="运行温度" align="center" prop="operatingTemperature" />
      <el-table-column label="运行压力" align="center" prop="operatingPressure" />
      <el-table-column label="流量" align="center" prop="flowRate" />
      <el-table-column label="振动值" align="center" prop="vibration" />
      <el-table-column label="噪声值" align="center" prop="noiseLevel" />
      <el-table-column label="能耗总量" align="center" prop="energyConsumption" />
      <el-table-column label="能耗单位" align="center" prop="energyUnit" />
      <el-table-column label="尖峰时段能耗" align="center" prop="peakConsumption" />
      <el-table-column label="平时段能耗" align="center" prop="flatConsumption" />
      <el-table-column label="谷时段能耗" align="center" prop="valleyConsumption" />
      <el-table-column label="功率因数" align="center" prop="powerFactor" />
      <el-table-column label="产出数量" align="center" prop="outputQuantity" />
      <el-table-column label="产出单位" align="center" prop="outputUnit" />
      <el-table-column label="良品数量" align="center" prop="goodQuantity" />
      <el-table-column label="废品数量" align="center" prop="rejectQuantity" />
      <el-table-column label="生产效率" align="center" prop="productionRate" />
      <el-table-column label="单位产出能耗" align="center" prop="specificEnergyConsumption" />
      <el-table-column label="能效比" align="center" prop="energyEfficiency" />
      <el-table-column label="能源成本" align="center" prop="energyCost" />
      <el-table-column label="单位产出碳排放" align="center" prop="unitEmission" />
      <!-- <el-table-column label="数据来源" align="center" prop="dataSource" />
      <el-table-column label="数据状态" align="center" prop="dataStatus">
        <template #default="scope">
          <dict-tag :type="DICT_TYPE.CARBON_DATA_STATUS" :value="scope.row.dataStatus" />
        </template>
      </el-table-column> -->
      <!-- <el-table-column label="存证记录" align="center" prop="depositRecordId" /> -->
      <el-table-column label="存证状态" align="center" prop="depositStatus" width="85px">
        <template #default="scope">
          <dict-tag :type="DICT_TYPE.CHAIN_DEPOSIT_STATUS" :value="scope.row.depositStatus" />
        </template>
      </el-table-column>
      <!-- <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="扩展数据" align="center" prop="extData" /> -->
      <el-table-column label="创建者" align="center" prop="creator" />
      <el-table-column
        label="创建时间"
        align="center"
        prop="createTime"
        :formatter="dateFormatter"
        width="160px"
      />
      <el-table-column label="操作" align="center" min-width="160px" fixed="right">
        <template #default="scope">
          <el-button
            link
            type="primary"
            @click="openForm('update', scope.row.id)"
            v-hasPermi="['carbon:equipment-emission:update']"
          >
            编辑
          </el-button>
          <el-button
            link
            type="danger"
            @click="depositEquipmentEmission(scope.row.id)"
            :disabled="scope.row.depositStatus !== 0"
            v-hasPermi="['carbon:equipment-emission:query']"
          >
            存证
          </el-button>

          <el-button
            link
            type="danger"
            @click="handleDelete(scope.row.id)"
            v-hasPermi="['carbon:equipment-emission:delete']"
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
  <EquipmentEmissionForm ref="formRef" @success="getList" />
</template>

<script setup lang="ts">
import { getIntDictOptions, DICT_TYPE } from '@/utils/dict'
import { isEmpty } from '@/utils/is'
import { dateFormatter, dateFormatter2, formatDate } from '@/utils/formatTime'
import download from '@/utils/download'
import { EquipmentEmissionApi, EquipmentEmission } from '@/api/carbon/equipmentEmission'
import EquipmentEmissionForm from './EquipmentEmissionForm.vue'

/** 设备碳排放数据 列表 */
defineOptions({ name: 'EquipmentEmission' })

const message = useMessage() // 消息弹窗
const { t } = useI18n() // 国际化

const loading = ref(true) // 列表的加载中
const list = ref<EquipmentEmission[]>([]) // 列表的数据
const total = ref(0) // 列表的总页数
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  enterpriseName: undefined,
  workshopCode: undefined,
  equipmentCode: undefined,
  equipmentName: undefined,
  equipmentType: undefined,
  reportDate: [],
  reportStartDate: [],
  reportEndDate: [],
  energyUnit: undefined,
  outputUnit: undefined,
  dataStatus: undefined,
  depositStatus: undefined,
  creator: undefined,
  createTime: []
})
const queryFormRef = ref() // 搜索的表单
const exportLoading = ref(false) // 导出的加载中

/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    const data = await EquipmentEmissionApi.getEquipmentEmissionPage(queryParams)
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
    await EquipmentEmissionApi.deleteEquipmentEmission(id)
    message.success(t('common.delSuccess'))
    // 刷新列表
    await getList()
  } catch {}
}

/** 批量删除设备碳排放数据 */
const handleDeleteBatch = async () => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    await EquipmentEmissionApi.deleteEquipmentEmissionList(checkedIds.value)
    checkedIds.value = []
    message.success(t('common.delSuccess'))
    await getList()
  } catch {}
}

const checkedIds = ref<number[]>([])
const handleRowCheckboxChange = (records: EquipmentEmission[]) => {
  checkedIds.value = records.map((item) => item.id!)
}

/** 导出按钮操作 */
const handleExport = async () => {
  try {
    // 导出的二次确认
    await message.exportConfirm()
    // 发起导出
    exportLoading.value = true
    const data = await EquipmentEmissionApi.exportEquipmentEmission(queryParams)
    download.excel(data, '设备碳排放数据.xls')
  } catch {
  } finally {
    exportLoading.value = false
  }
}

const depositEquipmentEmission = async (id: number) => {
  try {
    await EquipmentEmissionApi.depositEquipmentEmission(id)
    message.success(`存证提交成功`)
    await getList()
  } catch {}
}

/** 初始化 **/
onMounted(() => {
  getList()
})
</script>
