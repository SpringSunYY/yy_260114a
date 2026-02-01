<template>
  <ContentWrap>
    <!-- 搜索工作栏 -->
    <el-form
      class="-mb-15px"
      :model="queryParams"
      ref="queryFormRef"
      :inline="true"
      label-width="120"
    >
      <!-- <el-form-item label="企业ID" prop="enterpriseId">
        <el-input
          v-model="queryParams.enterpriseId"
          placeholder="请输入企业ID"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item> -->
      <el-form-item label="社会信用代码" prop="enterpriseCode">
        <el-input
          v-model="queryParams.enterpriseCode"
          placeholder="请输入企业统一社会信用代码"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="来源类型" prop="sourceType">
        <el-select
          v-model="queryParams.sourceType"
          placeholder="请选择来源类型"
          clearable
          class="!w-240px"
        >
          <el-option
            v-for="dict in getStrDictOptions(DICT_TYPE.CARBON_EMISSION_SOURCE_TYPE)"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <!-- <el-form-item label="来源编码" prop="sourceCode">
        <el-input
          v-model="queryParams.sourceCode"
          placeholder="请输入来源编码"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item> -->
      <el-form-item label="排放类型编码" prop="emissionType">
        <el-input
          v-model="queryParams.emissionType"
          placeholder="请输入排放类型编码"
          clearable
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
      <el-form-item label="活动数据单位" prop="activityUnit">
        <el-input
          v-model="queryParams.activityUnit"
          placeholder="请输入活动数据单位"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="数据质量等级" prop="dataQuality">
        <el-input
          v-model="queryParams.dataQuality"
          placeholder="请输入数据质量等级"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="核查状态" prop="verificationStatus">
        <el-select
          v-model="queryParams.verificationStatus"
          placeholder="请选择核查状态"
          clearable
          class="!w-240px"
        >
          <el-option
            v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_CARBON_ENTERPRISE)"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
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
          v-hasPermi="['carbon:emission-detail:create']"
        >
          <Icon icon="ep:plus" class="mr-5px" />
          新增
        </el-button>
        <el-button
          type="success"
          plain
          @click="handleExport"
          :loading="exportLoading"
          v-hasPermi="['carbon:emission-detail:export']"
        >
          <Icon icon="ep:download" class="mr-5px" />
          导出
        </el-button>
        <el-button
          type="danger"
          plain
          :disabled="isEmpty(checkedIds)"
          @click="handleDeleteBatch"
          v-hasPermi="['carbon:emission-detail:delete']"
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
      <!-- <el-table-column label="主键ID" align="center" prop="id" />
      <el-table-column label="企业ID" align="center" prop="enterpriseId" /> -->

      <el-table-column label="数据类型" align="center" prop="sourceType" width="75">
        <template #default="scope">
          <dict-tag :type="DICT_TYPE.CARBON_EMISSION_SOURCE_TYPE" :value="scope.row.sourceType" />
        </template>
      </el-table-column>
      <!-- <el-table-column label="来源ID" align="center" prop="sourceId" /> -->
      <el-table-column label="来源编码" align="center" prop="sourceCode" width="135" />
      <el-table-column label="社会信用代码" align="center" prop="enterpriseCode" width="135" />
      <el-table-column label="排放类型编码" align="center" prop="emissionType" width="135" />
      <el-table-column
        label="上报日期"
        align="center"
        prop="reportDate"
        :formatter="dateFormatter2"
        width="100px"
      />
      <el-table-column label="报告日期" align="center" width="175">
        <template #default="{ row }">
          <div
            >{{ formatDate(row.reportStartDate, 'YYYY-MM-DD') }}&nbsp;~&nbsp;
            {{ formatDate(row.reportEndDate, 'YYYY-MM-DD') }}</div
          >
        </template>
      </el-table-column>
      <el-table-column label="活动数据" align="center" prop="activityData" />
      <el-table-column label="活动数据单位" align="center" prop="activityUnit" />
      <el-table-column label="排放因子" align="center" prop="emissionFactor" />
      <el-table-column label="排放量" align="center" prop="emissionAmount" />
      <el-table-column label="计算方法" align="center" prop="calculationMethod" />
      <el-table-column label="数据来源" align="center" prop="dataSource" />
      <!-- <el-table-column label="数据质量等级" align="center" prop="dataQuality">
        <template #default="scope">
          <dict-tag :type="DICT_TYPE.CARBON_DATA_QUALITY" :value="scope.row.dataQuality" />
        </template>
      </el-table-column>
      <el-table-column label="核查状态" align="center" prop="verificationStatus">
        <template #default="scope">
          <dict-tag
            :type="DICT_TYPE.CARBON_CARBON_ENTERPRISE"
            :value="scope.row.verificationStatus"
          />
        </template>
      </el-table-column>
      <el-table-column label="数据状态" align="center" prop="dataStatus">
        <template #default="scope">
          <dict-tag :type="DICT_TYPE.CARBON_DATA_STATUS" :value="scope.row.dataStatus" />
        </template>
      </el-table-column>
      <el-table-column label="存证记录ID" align="center" prop="depositRecordId" />
       -->
      <!-- <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="扩展数据" align="center" prop="extData" /> -->
      <el-table-column label="存证状态" align="center" prop="depositStatus" width="85px">
        <template #default="scope">
          <dict-tag :type="DICT_TYPE.CHAIN_DEPOSIT_STATUS" :value="scope.row.depositStatus" />
        </template>
      </el-table-column>
      <el-table-column label="创建者" align="center" prop="creator" />
      <el-table-column
        label="创建时间"
        align="center"
        prop="createTime"
        :formatter="dateFormatter"
        width="160px"
      />
      <el-table-column label="操作" align="center" min-width="110px" fixed="right">
        <template #default="scope">
          <el-button
            link
            type="primary"
            @click="openForm('update', scope.row.id)"
            v-hasPermi="['carbon:emission-detail:update']"
          >
            编辑
          </el-button>
          <el-button
            link
            type="danger"
            @click="handleDelete(scope.row.id)"
            v-hasPermi="['carbon:emission-detail:delete']"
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
  <EmissionDetailForm ref="formRef" @success="getList" />
</template>

<script setup lang="ts">
import { getIntDictOptions, getStrDictOptions, DICT_TYPE } from '@/utils/dict'
import { isEmpty } from '@/utils/is'
import { dateFormatter, dateFormatter2, formatDate } from '@/utils/formatTime'
import download from '@/utils/download'
import { EmissionDetailApi, EmissionDetail } from '@/api/carbon/emissionDetail'
import EmissionDetailForm from './EmissionDetailForm.vue'

/** 碳排放明细 列表 */
defineOptions({ name: 'EmissionDetail' })

const message = useMessage() // 消息弹窗
const { t } = useI18n() // 国际化

const loading = ref(true) // 列表的加载中
const list = ref<EmissionDetail[]>([]) // 列表的数据
const total = ref(0) // 列表的总页数
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  enterpriseId: undefined,
  enterpriseCode: undefined,
  sourceType: undefined,
  sourceCode: undefined,
  emissionType: undefined,
  reportDate: [],
  reportStartDate: [],
  reportEndDate: [],
  activityUnit: undefined,
  dataQuality: undefined,
  verificationStatus: undefined,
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
    const data = await EmissionDetailApi.getEmissionDetailPage(queryParams)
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
    await EmissionDetailApi.deleteEmissionDetail(id)
    message.success(t('common.delSuccess'))
    // 刷新列表
    await getList()
  } catch {}
}

/** 批量删除碳排放明细 */
const handleDeleteBatch = async () => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    await EmissionDetailApi.deleteEmissionDetailList(checkedIds.value)
    checkedIds.value = []
    message.success(t('common.delSuccess'))
    await getList()
  } catch {}
}

const checkedIds = ref<number[]>([])
const handleRowCheckboxChange = (records: EmissionDetail[]) => {
  checkedIds.value = records.map((item) => item.id!)
}

/** 导出按钮操作 */
const handleExport = async () => {
  try {
    // 导出的二次确认
    await message.exportConfirm()
    // 发起导出
    exportLoading.value = true
    const data = await EmissionDetailApi.exportEmissionDetail(queryParams)
    download.excel(data, '碳排放明细.xls')
  } catch {
  } finally {
    exportLoading.value = false
  }
}

/** 初始化 **/
onMounted(() => {
  getList()
})
</script>
