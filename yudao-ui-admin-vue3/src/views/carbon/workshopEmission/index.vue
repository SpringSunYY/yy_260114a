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
      <el-form-item label="企业名称" prop="enterpriseName">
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
      <el-form-item label="数据来源" prop="dataSource">
        <el-input
          v-model="queryParams.dataSource"
          placeholder="请输入数据来源"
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
      </el-form-item>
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
      </el-form-item> -->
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
          v-hasPermi="['carbon:workshop-emission:create']"
        >
          <Icon icon="ep:plus" class="mr-5px" />
          新增
        </el-button>
        <el-button
          type="success"
          plain
          @click="handleExport"
          :loading="exportLoading"
          v-hasPermi="['carbon:workshop-emission:export']"
        >
          <Icon icon="ep:download" class="mr-5px" />
          导出
        </el-button>
        <el-button
          type="danger"
          plain
          :disabled="isEmpty(checkedIds)"
          @click="handleDeleteBatch"
          v-hasPermi="['carbon:workshop-emission:delete']"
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

      <el-table-column
        label="车间编码"
        align="center"
        prop="workshopCode"
        fixed="left"
        width="150"
      />
      <el-table-column
        label="上报日期"
        align="center"
        prop="reportDate"
        :formatter="dateFormatter2"
        fixed="left"
        width="100"
      />
      <!-- <el-table-column label="企业ID" align="center" prop="enterpriseId" />
      <el-table-column label="企业统一社会信用代码" align="center" prop="enterpriseCode" /> -->
      <el-table-column label="企业名称" align="center" prop="enterpriseName" width="170" />
      <!-- <el-table-column label="车间ID" align="center" prop="workshopId" /> -->
      <el-table-column label="报告日期" align="center" width="175">
        <template #default="{ row }">
          <div
            >{{ formatDate(row.reportStartDate, 'YYYY-MM-DD') }}&nbsp;~&nbsp;
            {{ formatDate(row.reportEndDate, 'YYYY-MM-DD') }}</div
          >
        </template>
      </el-table-column>
      <el-table-column label="总碳排" align="center" prop="totalEmission" />
      <el-table-column label="能源碳排" align="center" prop="energyEmission" />
      <el-table-column label="物料碳排" align="center" prop="materialEmission" />
      <el-table-column label="原材料碳排" align="center" prop="rawMaterialEmission" />
      <el-table-column label="辅料碳排" align="center" prop="auxiliaryMaterialEmission" />
      <el-table-column label="过程碳排" align="center" prop="processEmission" />
      <el-table-column label="计划产量" align="center" prop="productionPlan" />
      <el-table-column label="实际产量" align="center" prop="actualOutput" />
      <el-table-column label="计划完成率" align="center" prop="completionRate" />
      <el-table-column label="合格品产量" align="center" prop="qualifiedOutput" />
      <el-table-column label="合格率" align="center" prop="qualifiedRate" />
      <el-table-column label="停产时间" align="center" prop="downtimeHours" />
      <el-table-column label="设备总数" align="center" prop="equipmentCount" />
      <el-table-column label="运行设备数" align="center" prop="runningEquipment" />
      <el-table-column label="设备利用率" align="center" prop="equipmentUtilization" />
      <el-table-column label="平均负载率" align="center" prop="avgLoadRate" />
      <!-- <el-table-column label="数据来源" align="center" prop="dataSource" />
      <el-table-column label="数据状态" align="center" prop="dataStatus">
        <template #default="scope">
          <dict-tag :type="DICT_TYPE.CARBON_DATA_STATUS" :value="scope.row.dataStatus" />
        </template>
      </el-table-column> -->
      <!-- <el-table-column label="存证记录ID" align="center" prop="depositRecordId" /> -->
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
            v-hasPermi="['carbon:workshop-emission:update']"
          >
            编辑
          </el-button>
          <el-button
            link
            type="danger"
            @click="depositWorkshopEmission(scope.row.id)"
            :disabled="scope.row.depositStatus !== 0"
            v-hasPermi="['carbon:workshop-emission:query']"
          >
            存证
          </el-button>

          <el-button
            link
            type="danger"
            @click="handleDelete(scope.row.id)"
            v-hasPermi="['carbon:workshop-emission:delete']"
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
  <WorkshopEmissionForm ref="formRef" @success="getList" />
</template>

<script setup lang="ts">
import { DICT_TYPE } from '@/utils/dict'
import { isEmpty } from '@/utils/is'
import { dateFormatter, dateFormatter2, formatDate } from '@/utils/formatTime'
import download from '@/utils/download'
import { WorkshopEmissionApi, WorkshopEmission } from '@/api/carbon/workshopEmission'
import WorkshopEmissionForm from './WorkshopEmissionForm.vue'

/** 车间碳排放汇总 列表 */
defineOptions({ name: 'WorkshopEmission' })

const message = useMessage() // 消息弹窗
const { t } = useI18n() // 国际化

const loading = ref(true) // 列表的加载中
const list = ref<WorkshopEmission[]>([]) // 列表的数据
const total = ref(0) // 列表的总页数
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  enterpriseName: undefined,
  workshopCode: undefined,
  reportDate: [],
  reportStartDate: [],
  reportEndDate: [],
  dataSource: undefined,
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
    const data = await WorkshopEmissionApi.getWorkshopEmissionPage(queryParams)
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
    await WorkshopEmissionApi.deleteWorkshopEmission(id)
    message.success(t('common.delSuccess'))
    // 刷新列表
    await getList()
  } catch {}
}

/** 批量删除车间碳排放汇总 */
const handleDeleteBatch = async () => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    await WorkshopEmissionApi.deleteWorkshopEmissionList(checkedIds.value)
    checkedIds.value = []
    message.success(t('common.delSuccess'))
    await getList()
  } catch {}
}

const checkedIds = ref<number[]>([])
const handleRowCheckboxChange = (records: WorkshopEmission[]) => {
  checkedIds.value = records.map((item) => item.id!)
}

/** 导出按钮操作 */
const handleExport = async () => {
  try {
    // 导出的二次确认
    await message.exportConfirm()
    // 发起导出
    exportLoading.value = true
    const data = await WorkshopEmissionApi.exportWorkshopEmission(queryParams)
    download.excel(data, '车间碳排放汇总.xls')
  } catch {
  } finally {
    exportLoading.value = false
  }
}

const depositWorkshopEmission = async (id: number) => {
  try {
    await WorkshopEmissionApi.depositWorkshopEmission(id)
    message.success(`存证提交成功`)
    await getList()
  } catch {}
}

/** 初始化 **/
onMounted(() => {
  getList()
})
</script>
