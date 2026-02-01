<template>
  <ContentWrap>
    <!-- 搜索工作栏 -->
    <el-form
      class="-mb-15px"
      :model="queryParams"
      ref="queryFormRef"
      :inline="true"
      label-width="120px"
    >
      <!-- <el-form-item label="企业名称" prop="enterpriseName">
        <el-input
          v-model="queryParams.enterpriseName"
          placeholder="请输入企业名称"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item> -->
      <el-form-item label="产品编码" prop="productCode">
        <el-input
          v-model="queryParams.productCode"
          placeholder="请输入产品编码"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="产品名称" prop="productName">
        <el-input
          v-model="queryParams.productName"
          placeholder="请输入产品名称"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="产品型号" prop="productModel">
        <el-input
          v-model="queryParams.productModel"
          placeholder="请输入产品型号"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <!-- <el-form-item label="产品类别" prop="productCategory">
        <el-input
          v-model="queryParams.productCategory"
          placeholder="请输入产品类别"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item> -->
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

      <el-form-item label="生产批次" prop="productionBatch">
        <el-input
          v-model="queryParams.productionBatch"
          placeholder="请输入生产批次"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="生产日期" prop="productionDate">
        <el-date-picker
          v-model="queryParams.productionDate"
          value-format="YYYY-MM-DD HH:mm:ss"
          type="daterange"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-220px"
        />
      </el-form-item>
      <!-- <el-form-item label="重量单位" prop="weightUnit">
        <el-input
          v-model="queryParams.weightUnit"
          placeholder="请输入重量单位"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="功能单位" prop="functionalUnit">
        <el-input
          v-model="queryParams.functionalUnit"
          placeholder="请输入功能单位"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="生产车间" prop="productionWorkshop">
        <el-input
          v-model="queryParams.productionWorkshop"
          placeholder="请输入生产车间"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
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
          v-hasPermi="['carbon:product-emission:create']"
        >
          <Icon icon="ep:plus" class="mr-5px" />
          新增
        </el-button>
        <el-button
          type="success"
          plain
          @click="handleExport"
          :loading="exportLoading"
          v-hasPermi="['carbon:product-emission:export']"
        >
          <Icon icon="ep:download" class="mr-5px" />
          导出
        </el-button>
        <el-button
          type="danger"
          plain
          :disabled="isEmpty(checkedIds)"
          @click="handleDeleteBatch"
          v-hasPermi="['carbon:product-emission:delete']"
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
        label="产品编码"
        align="center"
        prop="productCode"
        fixed="left"
        width="120"
      />
      <el-table-column
        label="产品名称"
        align="center"
        prop="productName"
        fixed="left"
        width="130"
      />
      <el-table-column label="产品规格" align="center" prop="productSpec" width="130" />
      <el-table-column label="产品型号" align="center" prop="productModel" width="130" />
      <el-table-column label="产品类别" align="center" prop="productCategory" width="130" />
      <el-table-column
        label="报告日期"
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
      <!-- <el-table-column label="企业ID" align="center" prop="enterpriseId" />
      <el-table-column label="社会信用代码" align="center" prop="enterpriseCode" /> -->
      <el-table-column label="企业名称" align="center" prop="enterpriseName" width="170" />
      <!-- <el-table-column label="产品ID" align="center" prop="productId" /> -->
      <el-table-column label="生产批次" align="center" prop="productionBatch" />
      <el-table-column
        label="生产日期"
        align="center"
        prop="productionDate"
        :formatter="dateFormatter2"
        width="100"
      />
      <el-table-column label="原材料阶段排放" align="center" prop="rawMaterialEmission" />
      <el-table-column label="生产阶段排放" align="center" prop="productionEmission" />
      <el-table-column label="运输阶段排放" align="center" prop="transportEmission" />
      <el-table-column label="使用阶段排放" align="center" prop="usePhaseEmission" />
      <el-table-column label="废弃处置排放" align="center" prop="endOfLifeEmission" />
      <el-table-column label="材料碳排放" align="center" prop="materialEmission" />
      <el-table-column label="能源碳排放" align="center" prop="energyEmission" />
      <el-table-column label="过程碳排放" align="center" prop="processEmission" />
      <el-table-column label="运输碳排放" align="center" prop="transportationEmission" />
      <el-table-column label="包装碳排放" align="center" prop="packagingEmission" />
      <el-table-column label="废弃物处理排放" align="center" prop="wasteEmission" />
      <el-table-column label="产品重量" align="center" prop="productWeight" />
      <el-table-column label="重量单位" align="center" prop="weightUnit" />
      <el-table-column label="产品体积" align="center" prop="productVolume" />
      <el-table-column label="使用寿命" align="center" prop="serviceLife" />
      <el-table-column label="功能单位" align="center" prop="functionalUnit" />
      <el-table-column label="功能单位数量" align="center" prop="functionalQuantity" />
      <el-table-column label="生产数量" align="center" prop="productionQuantity" />
      <el-table-column label="合格品数量" align="center" prop="qualifiedQuantity" />
      <el-table-column label="生产时长" align="center" prop="productionDuration" />
      <el-table-column label="生产车间" align="center" prop="productionWorkshop" />
      <el-table-column label="生产线" align="center" prop="productionLine" />
      <el-table-column label="计算方法" align="center" prop="calculationMethod" />
      <el-table-column label="计算标准" align="center" prop="calculationStandard" />
      <el-table-column label="数据取舍规则" align="center" prop="dataCutoff" />
      <el-table-column label="分配方法" align="center" prop="allocationMethod" />
      <!-- <el-table-column label="系统边界描述" align="center" prop="systemBoundary" /> -->
      <el-table-column label="存证状态" align="center" prop="depositStatus" width="85px">
        <template #default="scope">
          <dict-tag :type="DICT_TYPE.CHAIN_DEPOSIT_STATUS" :value="scope.row.depositStatus" />
        </template>
      </el-table-column>
      <!-- <el-table-column label="备注" align="center" prop="remark" /> -->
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
            v-hasPermi="['carbon:product-emission:update']"
          >
            编辑
          </el-button>
          <el-button
            link
            type="danger"
            @click="depositProductEmission(scope.row.id)"
            :disabled="scope.row.depositStatus !== 0"
            v-hasPermi="['carbon:product-emission:query']"
          >
            存证
          </el-button>
          <el-button
            link
            type="danger"
            @click="handleDelete(scope.row.id)"
            v-hasPermi="['carbon:product-emission:delete']"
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
  <ProductEmissionForm ref="formRef" @success="getList" />
</template>

<script setup lang="ts">
import { DICT_TYPE } from '@/utils/dict'
import { isEmpty } from '@/utils/is'
import { dateFormatter, dateFormatter2, formatDate } from '@/utils/formatTime'
import download from '@/utils/download'
import { ProductEmissionApi, ProductEmission } from '@/api/carbon/productEmission'
import ProductEmissionForm from './ProductEmissionForm.vue'

/** 产品碳排放数据 列表 */
defineOptions({ name: 'ProductEmission' })

const message = useMessage() // 消息弹窗
const { t } = useI18n() // 国际化

const loading = ref(true) // 列表的加载中
const list = ref<ProductEmission[]>([]) // 列表的数据
const total = ref(0) // 列表的总页数
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  enterpriseName: undefined,
  productCode: undefined,
  productName: undefined,
  productModel: undefined,
  productCategory: undefined,
  reportDate: [],
  reportStartDate: [],
  reportEndDate: [],
  productionBatch: undefined,
  productionDate: [],
  weightUnit: undefined,
  functionalUnit: undefined,
  productionWorkshop: undefined,
  creator: undefined,
  createTime: []
})
const queryFormRef = ref() // 搜索的表单
const exportLoading = ref(false) // 导出的加载中

/** 查询列表 */
const getList = async () => {
  loading.value = true
  try {
    const data = await ProductEmissionApi.getProductEmissionPage(queryParams)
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
    await ProductEmissionApi.deleteProductEmission(id)
    message.success(t('common.delSuccess'))
    // 刷新列表
    await getList()
  } catch {}
}

/** 批量删除产品碳排放数据 */
const handleDeleteBatch = async () => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    await ProductEmissionApi.deleteProductEmissionList(checkedIds.value)
    checkedIds.value = []
    message.success(t('common.delSuccess'))
    await getList()
  } catch {}
}

const checkedIds = ref<number[]>([])
const handleRowCheckboxChange = (records: ProductEmission[]) => {
  checkedIds.value = records.map((item) => item.id!)
}

/** 导出按钮操作 */
const handleExport = async () => {
  try {
    // 导出的二次确认
    await message.exportConfirm()
    // 发起导出
    exportLoading.value = true
    const data = await ProductEmissionApi.exportProductEmission(queryParams)
    download.excel(data, '产品碳排放数据.xls')
  } catch {
  } finally {
    exportLoading.value = false
  }
}

const depositProductEmission = async (id: number) => {
  try {
    await ProductEmissionApi.depositProductEmission(id)
    message.success(`存证提交成功`)
    await getList()
  } catch {}
}

/** 初始化 **/
onMounted(() => {
  getList()
})
</script>
