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
      <!-- <el-form-item label="企业ID" prop="enterpriseId">
        <el-input
          v-model="queryParams.enterpriseId"
          placeholder="请输入企业ID"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="统一信用代码" prop="enterpriseCode">
        <el-input
          v-model="queryParams.enterpriseCode"
          placeholder="请输入统一信用代码"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item> -->
      <el-form-item label="车间编码" prop="workshopCode">
        <el-input
          v-model="queryParams.workshopCode"
          placeholder="请输入车间编码"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="车间名称" prop="workshopName">
        <el-input
          v-model="queryParams.workshopName"
          placeholder="请输入车间名称"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="车间类型" prop="workshopType">
        <el-select
          v-model="queryParams.workshopType"
          placeholder="请选择车间类型"
          clearable
          class="!w-240px"
        >
          <el-option
            v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_WORKSHOP_TYPE)"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="企业名称" prop="enterpriseId">
        <el-select
          v-model="queryParams.enterpriseId"
          filterable
          remote
          :remote-method="searchEnterprise"
          placeholder="请输入企业名称"
          clearable
          :loading="enterpriseLoading"
          class="!w-full"
          @change="onEnterpriseChange"
        >
          <el-option
            v-for="opt in enterpriseOptions"
            :key="opt.id"
            :label="opt.name + (opt.code ? ' (' + opt.code + ')' : '')"
            :value="opt.id"
          />
        </el-select>
      </el-form-item>
      <!-- <el-form-item label="车间面积（平方米）" prop="area">
        <el-input
          v-model="queryParams.area"
          placeholder="请输入车间面积（平方米）"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item> -->
      <el-form-item label="负责人" prop="manager">
        <el-input
          v-model="queryParams.manager"
          placeholder="请输入负责人"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <!-- <el-form-item label="联系电话" prop="phone">
        <el-input
          v-model="queryParams.phone"
          placeholder="请输入联系电话"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="车间位置" prop="location">
        <el-input
          v-model="queryParams.location"
          placeholder="请输入车间位置"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="生产线数量" prop="productionLineCount">
        <el-input
          v-model="queryParams.productionLineCount"
          placeholder="请输入生产线数量"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="员工数量" prop="employeeCount">
        <el-input
          v-model="queryParams.employeeCount"
          placeholder="请输入员工数量"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item> -->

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
            v-for="dict in getIntDictOptions(DICT_TYPE.CARBON_WORKSHOP_STATUS)"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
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
          v-hasPermi="['carbon:workshop:create']"
        >
          <Icon icon="ep:plus" class="mr-5px" /> 新增
        </el-button>
        <el-button
          type="success"
          plain
          @click="handleExport"
          :loading="exportLoading"
          v-hasPermi="['carbon:workshop:export']"
        >
          <Icon icon="ep:download" class="mr-5px" /> 导出
        </el-button>
        <el-button
          type="danger"
          plain
          :disabled="isEmpty(checkedIds)"
          @click="handleDeleteBatch"
          v-hasPermi="['carbon:workshop:delete']"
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
      <el-table-column type="selection" width="55" />
      <!-- <el-table-column label="主键ID" align="center" prop="id" /> -->
      <el-table-column label="编码" align="center" prop="workshopCode" />
      <el-table-column label="名称" align="center" prop="workshopName" />
      <el-table-column label="企业名称" align="center" prop="enterpriseName" />
      <!-- <el-table-column label="统一信用代码" align="center" prop="enterpriseCode" /> -->
      <el-table-column label="车间类型" align="center" prop="workshopType">
        <template #default="scope">
          <dict-tag :type="DICT_TYPE.CARBON_WORKSHOP_TYPE" :value="scope.row.workshopType" />
        </template>
      </el-table-column>
      <el-table-column label="面积" align="center" prop="area">
        <template #default="scope">
          {{
            scope.row.area !== undefined && scope.row.area !== null && scope.row.area !== ''
              ? scope.row.area + ' m&sup2;'
              : '-'
          }}
        </template>
      </el-table-column>
      <el-table-column label="车间位置" align="center" prop="location" />
      <el-table-column label="生产线数量" align="center" prop="productionLineCount" />
      <el-table-column label="员工数量" align="center" prop="employeeCount" />
      <el-table-column
        label="投产日期"
        align="center"
        prop="commissionDate"
        :formatter="dateFormatter2"
        width="100px"
      />
      <el-table-column label="车间负责人" align="center" prop="manager" />
      <el-table-column label="联系电话" align="center" prop="phone" />
      <el-table-column label="状态" align="center" prop="status">
        <template #default="scope">
          <dict-tag :type="DICT_TYPE.CARBON_WORKSHOP_STATUS" :value="scope.row.status" />
        </template>
      </el-table-column>
      <!-- <el-table-column label="车间描述" align="center" prop="description" /> -->
      <el-table-column
        label="创建时间"
        align="center"
        prop="createTime"
        :formatter="dateFormatter"
        width="180px"
      />
      <el-table-column label="操作" align="center" min-width="120px" fixed="right">
        <template #default="scope">
          <el-button
            link
            type="primary"
            @click="openForm('update', scope.row.id)"
            v-hasPermi="['carbon:workshop:update']"
          >
            编辑
          </el-button>
          <el-button
            link
            type="danger"
            @click="handleDelete(scope.row.id)"
            v-hasPermi="['carbon:workshop:delete']"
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
  <WorkshopForm ref="formRef" @success="getList" />
</template>

<script setup lang="ts">
import { isEmpty } from '@/utils/is'
import { dateFormatter, dateFormatter2 } from '@/utils/formatTime'
import download from '@/utils/download'
import { DICT_TYPE, getIntDictOptions } from '@/utils/dict'
import { EnterpriseApi } from '@/api/carbon/enterprise'
import { WorkshopApi, Workshop } from '@/api/carbon/workshop'
import WorkshopForm from './WorkshopForm.vue'

/** 车间信息 列表 */
defineOptions({ name: 'CarbonWorkshop' })

const message = useMessage() // 消息弹窗
const { t } = useI18n() // 国际化

const loading = ref(true) // 列表的加载中
const list = ref<Workshop[]>([]) // 列表的数据
const total = ref(0) // 列表的总页数
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  enterpriseId: undefined,
  enterpriseName: undefined,
  enterpriseCode: undefined,
  workshopCode: undefined,
  workshopName: undefined,
  workshopType: undefined,
  area: undefined,
  manager: undefined,
  phone: undefined,
  location: undefined,
  productionLineCount: undefined,
  employeeCount: undefined,
  status: undefined,
  commissionDate: [],
  description: undefined,
  createTime: []
})
const queryFormRef = ref() // 搜索的表单
const exportLoading = ref(false) // 导出的加载中

/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    const data = await WorkshopApi.getWorkshopPage(queryParams)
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
    await WorkshopApi.deleteWorkshop(id)
    message.success(t('common.delSuccess'))
    // 刷新列表
    await getList()
  } catch {}
}

/** 批量删除车间信息 */
const handleDeleteBatch = async () => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    await WorkshopApi.deleteWorkshopList(checkedIds.value)
    checkedIds.value = []
    message.success(t('common.delSuccess'))
    await getList()
  } catch {}
}

const checkedIds = ref<number[]>([])
const handleRowCheckboxChange = (records: Workshop[]) => {
  checkedIds.value = records.map((item) => item.id!)
}

/** 导出按钮操作 */
const handleExport = async () => {
  try {
    // 导出的二次确认
    await message.exportConfirm()
    // 发起导出
    exportLoading.value = true
    const data = await WorkshopApi.exportWorkshop(queryParams)
    download.excel(data, '车间信息.xls')
  } catch {
  } finally {
    exportLoading.value = false
  }
}

const enterpriseOptions = ref<any[]>([])
const enterpriseLoading = ref(false)

const searchEnterprise = async (query: string) => {
  enterpriseLoading.value = true
  try {
    const params = { name: query, pageNo: 1, pageSize: 20 }
    const data = await EnterpriseApi.getEnterprisePage(params)
    enterpriseOptions.value = data.list || []
  } finally {
    enterpriseLoading.value = false
  }
}

const onEnterpriseChange = async (val: number | null) => {
  if (!val) {
    formData.value.enterpriseId = undefined
    formData.value.enterpriseCode = undefined
    return
  }
  const sel = enterpriseOptions.value.find((e) => e.id === val)
  if (sel) {
    formData.value.enterpriseId = sel.id
    formData.value.enterpriseCode = sel.code
  } else {
    try {
      const ent = await EnterpriseApi.getEnterprise(val as number)
      if (ent) {
        formData.value.enterpriseId = ent.id
        formData.value.enterpriseCode = ent.code
        enterpriseOptions.value = [ent]
      }
    } catch {}
  }
}

/** 初始化 **/
onMounted(() => {
  getList()
})
</script>
