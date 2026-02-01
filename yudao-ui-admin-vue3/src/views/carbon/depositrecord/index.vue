<template>
  <ContentWrap>
    <!-- 搜索工作栏 -->
    <el-form
      class="-mb-15px"
      :model="queryParams"
      ref="queryFormRef"
      :inline="true"
      label-width="85px"
    >
      <el-form-item label="订单编号" prop="orderId">
        <el-input
          v-model="queryParams.orderId"
          placeholder="请输入订单编号"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="业务类型" prop="bizType">
        <el-select
          v-model="queryParams.bizType"
          placeholder="请选择业务类型"
          clearable
          class="!w-240px"
        >
          <el-option
            v-for="dict in getStrDictOptions(DICT_TYPE.CARBON_DEPOSIT_BIZ_TYPE)"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <!-- <el-form-item label="业务编号" prop="bizId">
        <el-input
          v-model="queryParams.bizId"
          placeholder="请输入业务编号"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item> -->
      <el-form-item label="业务流水号" prop="bizNo">
        <el-input
          v-model="queryParams.bizNo"
          placeholder="请输入业务流水号"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="内容哈希值" prop="contentHash">
        <el-input
          v-model="queryParams.contentHash"
          placeholder="请输入内容哈希值"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>

      <!-- 
      <el-form-item label="交易哈希" prop="txHash">
        <el-input
          v-model="queryParams.txHash"
          placeholder="请输入交易哈希"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="链ID" prop="chainId">
        <el-input
          v-model="queryParams.chainId"
          placeholder="请输入链ID"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="账户名" prop="account">
        <el-input
          v-model="queryParams.account"
          placeholder="请输入账户名"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="KMS密钥ID" prop="kmsId">
        <el-input
          v-model="queryParams.kmsId"
          placeholder="请输入KMS密钥ID"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
       -->

      <el-form-item label="存证状态" prop="depositStatus">
        <el-select
          v-model="queryParams.depositStatus"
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
      </el-form-item>
      <!-- <el-form-item label="验证状态" prop="verifyStatus">
        <el-select
          v-model="queryParams.verifyStatus"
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
      </el-form-item>
      <el-form-item label="区块高度" prop="blockNumber">
        <el-input
          v-model="queryParams.blockNumber"
          placeholder="请输入区块高度"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="区块时间" prop="blockTime">
        <el-date-picker
          v-model="queryParams.blockTime"
          value-format="YYYY-MM-DD HH:mm:ss"
          type="daterange"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-220px"
        />
      </el-form-item> -->
      <!-- <el-form-item label="GAS消耗" prop="gasUsed">
        <el-input
          v-model="queryParams.gasUsed"
          placeholder="请输入GAS消耗"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="结果码" prop="resultCode">
        <el-input
          v-model="queryParams.resultCode"
          placeholder="请输入结果码"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="执行代码" prop="execCode">
        <el-input
          v-model="queryParams.execCode"
          placeholder="请输入执行代码"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item> -->
      <el-form-item label="交易完成" prop="txFinish">
        <el-select
          v-model="queryParams.txFinish"
          placeholder="请选择交易是否完成"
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
      </el-form-item>
      <el-form-item label="交易成功" prop="txSuccess">
        <el-select
          v-model="queryParams.txSuccess"
          placeholder="请选择交易是否成功"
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
      </el-form-item>
      <el-form-item label="存证时间" prop="depositTime">
        <el-date-picker
          v-model="queryParams.depositTime"
          value-format="YYYY-MM-DD HH:mm:ss"
          type="daterange"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-220px"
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
      <!-- <el-form-item label="验证时间" prop="verifyTime">
        <el-date-picker
          v-model="queryParams.verifyTime"
          value-format="YYYY-MM-DD HH:mm:ss"
          type="daterange"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-220px"
        />
      </el-form-item> -->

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
        <el-button @click="handleQuery"><Icon icon="ep:search" class="mr-5px" /> 搜索</el-button>
        <el-button @click="resetQuery"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button>
        <el-button
          type="primary"
          plain
          @click="openForm('create')"
          v-hasPermi="['deposit:record:create']"
        >
          <Icon icon="ep:plus" class="mr-5px" /> 新增
        </el-button>
        <el-button
          type="success"
          plain
          @click="handleExport"
          :loading="exportLoading"
          v-hasPermi="['deposit:record:export']"
        >
          <Icon icon="ep:download" class="mr-5px" /> 导出
        </el-button>
        <!-- <el-button
          type="danger"
          plain
          :disabled="isEmpty(checkedIds)"
          @click="handleDeleteBatch"
          v-hasPermi="['deposit:record:delete']"
        >
          <Icon icon="ep:delete" class="mr-5px" /> 批量删除
        </el-button> -->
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
    >
      <!--<el-table
      row-key="id"
      v-loading="loading"
      :data="list"
      :stripe="true"
      :show-overflow-tooltip="true"
      @selection-change="handleRowCheckboxChange"
    >
      <el-table-column type="selection" width="35" />-->
      <!-- <el-table-column label="主键ID" align="center" prop="id" /> -->
      <el-table-column label="订单编号" align="center" prop="orderId" width="160px" fixed="left" />

      <el-table-column label="业务类型" align="center" prop="bizType" width="110px" fixed="left">
        <template #default="scope">
          <dict-tag :type="DICT_TYPE.CARBON_DEPOSIT_BIZ_TYPE" :value="scope.row.bizType" />
        </template>
      </el-table-column>
      <!-- <el-table-column label="业务编号" align="center" prop="bizId" /> -->
      <el-table-column label="业务流水号" align="center" prop="bizNo" width="140px" fixed="left" />
      <el-table-column label="交易哈希" align="center" prop="txHash" width="140px">
        <template #default="scope">
          <el-tooltip v-if="scope.row.txHash" :content="scope.row.txHash" placement="top">
            <span>{{ formatMiddle(scope.row.txHash) }}</span>
          </el-tooltip>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <!-- <el-table-column label="链ID" align="center" prop="chainId" width="90px" />
      <el-table-column label="账户名" align="center" prop="account" width="140px" />
      <el-table-column label="KMS密钥ID" align="center" prop="kmsId" />
      <el-table-column label="原始存证内容" align="center" prop="depositContent" width="180px">
        <template #default="scope">
          {{ formatMiddle(scope.row.depositContent) }}
        </template>
      </el-table-column> -->
      <el-table-column label="内容哈希值" align="center" prop="contentHash" width="180px">
        <template #default="scope">
          <el-tooltip v-if="scope.row.contentHash" :content="scope.row.contentHash" placement="top">
            <span>{{ formatMiddle(scope.row.contentHash) }}</span>
          </el-tooltip>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <!-- <el-table-column label="文件存储路径/键（如OSS key）" align="center" prop="fileKey" />
      <el-table-column label="文件哈希值" align="center" prop="fileHash" width="180px">
        <template #default="scope">
          <el-tooltip v-if="scope.row.fileHash" :content="scope.row.fileHash" placement="top">
            <span>{{ formatMiddle(scope.row.fileHash) }}</span>
          </el-tooltip>
          <span v-else>-</span>
        </template>
      </el-table-column> -->
      <el-table-column label="存证状态" align="center" prop="depositStatus" width="95px">
        <template #default="scope">
          <dict-tag :type="DICT_TYPE.CHAIN_DEPOSIT_STATUS" :value="scope.row.depositStatus" />
        </template>
      </el-table-column>

      <el-table-column label="区块高度" align="center" prop="blockNumber" width="100px" />
      <el-table-column
        label="区块时间"
        align="center"
        prop="blockTime"
        :formatter="dateFormatter"
        width="180px"
      />
      <el-table-column label="GAS消耗" align="center" prop="gasUsed" />
      <el-table-column label="结果码" align="center" prop="resultCode" />
      <!-- <el-table-column label="执行代码" align="center" prop="execCode" /> -->

      <el-table-column label="交易完成" align="center" prop="txFinish">
        <template #default="scope">
          <dict-tag :type="DICT_TYPE.INFRA_BOOLEAN_STRING" :value="scope.row.txFinish" />
        </template>
      </el-table-column>
      <el-table-column label="交易成功" align="center" prop="txSuccess">
        <template #default="scope">
          <dict-tag :type="DICT_TYPE.INFRA_BOOLEAN_STRING" :value="scope.row.txSuccess" />
        </template>
      </el-table-column>
      <el-table-column label="交易结果" align="center" prop="txErrorMsg" width="180px">
        <template #default="scope">
          <el-tooltip v-if="scope.row.txErrorMsg" :content="scope.row.txErrorMsg" placement="top">
            <span>{{ formatMiddle(scope.row.txErrorMsg) }}</span>
          </el-tooltip>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column
        label="存证时间"
        align="center"
        prop="depositTime"
        :formatter="dateFormatter"
        width="180px"
      />
      <el-table-column
        label="上链时间"
        align="center"
        prop="chainTime"
        :formatter="dateFormatter"
        width="160px"
      />
      <!-- <el-table-column label="验证状态" align="center" prop="verifyStatus" width="95px">
        <template #default="scope">
          <dict-tag :type="DICT_TYPE.CHAIN_DEPOSIT_VERIFY_STATUS" :value="scope.row.verifyStatus" />
        </template>
      </el-table-column>
      <el-table-column
        label="验证时间"
        align="center"
        prop="verifyTime"
        :formatter="dateFormatter"
        width="160px"
      /> -->
      <!-- <el-table-column label="扩展元数据" align="center" prop="metadata" /> -->
      <el-table-column
        label="创建时间"
        align="center"
        prop="createTime"
        :formatter="dateFormatter"
        width="160px"
      />
      <el-table-column label="操作" align="center" min-width="240px" fixed="right">
        <template #default="scope">
          <el-button
            type="primary"
            link
            @click="openDetail(scope.row.id)"
            v-hasPermi="['deposit:record:query']"
          >
            详情
          </el-button>
          <!-- <el-button
            link
            type="primary"
            @click="openForm('update', scope.row.id)"
            v-hasPermi="['deposit:record:update']"
          >
            编辑
          </el-button> -->
          <el-button
            link
            type="danger"
            @click="upperChain(scope.row.id)"
            v-hasPermi="['deposit:record:query']"
            :disabled="scope.row.depositStatus != 0"
          >
            上链
          </el-button>
          <el-button
            link
            type="danger"
            @click="queryChain(scope.row.txHash)"
            v-hasPermi="['deposit:record:query']"
            :disabled="scope.row.depositStatus == 0"
          >
            交易结果
          </el-button>
          <!-- <el-button
            link
            type="danger"
            @click="queryReceipt(scope.row.txHash)"
            v-hasPermi="['deposit:record:query']"
            :disabled="scope.row.depositStatus == 0"
          >
            交易回执
          </el-button>
          
          <el-button
            link
            type="danger"
            @click="handleDelete(scope.row.id)"
            v-hasPermi="['deposit:record:delete']"
          >
            删除
          </el-button> -->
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
  <RecordForm ref="formRef" @success="getList" />
  <!-- 表单弹窗：预览 -->
  <RecordDetail ref="detailRef" @success="getList" />
</template>

<script setup lang="ts">
import { dateFormatter } from '@/utils/formatTime'
import { DICT_TYPE, getStrDictOptions } from '@/utils/dict'
import download from '@/utils/download'
import { RecordApi, Record } from '@/api/carbon/depositrecord'
import RecordForm from './RecordForm.vue'
import RecordDetail from './RecordDetail.vue'

/** 存证记录 列表 */
defineOptions({ name: 'DepositRecord' })

const message = useMessage() // 消息弹窗
const { t } = useI18n() // 国际化

/** 显示前6位和后6位，中间省略 */
const formatMiddle = (val?: string | null) => {
  if (!val) return ''
  const s = String(val)
  if (s.length <= 12) return s
  return `${s.slice(0, 6)}...${s.slice(-6)}`
}

const loading = ref(true) // 列表的加载中
const list = ref<Record[]>([]) // 列表的数据
const total = ref(0) // 列表的总页数
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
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
  blockTime: [],
  gasUsed: undefined,
  resultCode: undefined,
  execCode: undefined,
  txFinish: undefined,
  txSuccess: undefined,
  txErrorMsg: undefined,
  depositTime: [],
  chainTime: [],
  verifyTime: [],
  metadata: undefined,
  createTime: []
})
const queryFormRef = ref() // 搜索的表单
const exportLoading = ref(false) // 导出的加载中

/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    const data = await RecordApi.getRecordPage(queryParams)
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

const chainData = ref({} as any) // 详情数据

const upperChain = async (id: number) => {
  try {
    chainData.value = await RecordApi.upperChain(id)
    if (chainData.value.code == 0) {
      message.success(`上链成功，哈希：${chainData.value.txHash}`)
    } else {
      message.error('上链失败，暂无交易哈希')
    }
    await getList()
  } catch {}
}

const queryChain = async (txHash: string) => {
  try {
    await RecordApi.queryChain(txHash)
    message.success(`查询成功`)
    await getList()
  } catch {}
}
const queryTransaction = async (txHash: string) => {
  try {
    await RecordApi.queryTransaction(txHash)
    message.success(`查询成功`)
    await getList()
  } catch {}
}

const queryReceipt = async (txHash: string) => {
  try {
    await RecordApi.queryReceipt(txHash)
    message.success(`查询成功`)
    await getList()
  } catch {}
}

/** 删除按钮操作 */
const handleDelete = async (id: number) => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    // 发起删除
    await RecordApi.deleteRecord(id)
    message.success(t('common.delSuccess'))
    // 刷新列表
    await getList()
  } catch {}
}

/** 批量删除存证记录 */
const handleDeleteBatch = async () => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    await RecordApi.deleteRecordList(checkedIds.value)
    checkedIds.value = []
    message.success(t('common.delSuccess'))
    await getList()
  } catch {}
}

const checkedIds = ref<number[]>([])
const handleRowCheckboxChange = (records: Record[]) => {
  checkedIds.value = records.map((item) => item.id!)
}

/** 导出按钮操作 */
const handleExport = async () => {
  try {
    // 导出的二次确认
    await message.exportConfirm()
    // 发起导出
    exportLoading.value = true
    const data = await RecordApi.exportRecord(queryParams)
    download.excel(data, '存证记录.xls')
  } catch {
  } finally {
    exportLoading.value = false
  }
}

/** 预览详情 */
const detailRef = ref()
const openDetail = (id: number) => {
  detailRef.value.open(id)
}

/** 初始化 **/
onMounted(() => {
  getList()
})
</script>
