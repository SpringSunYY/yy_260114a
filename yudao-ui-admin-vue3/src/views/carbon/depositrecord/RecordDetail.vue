<template>
  <Dialog v-model="dialogVisible" title="存证详情" width="800px">
    <el-descriptions
      direction="vertical"
      :column="4"
      :loading="detailLoading"
      label-class-name="desc-label"
      class="uniform-descriptions"
      :border="true"
    >
      <el-descriptions-item label="订单编号" :span="2">
        {{ detailData.orderId }}
      </el-descriptions-item>
      <el-descriptions-item label="业务类型">
        <dict-tag
          :type="DICT_TYPE.CARBON_DEPOSIT_BIZ_TYPE"
          :value="detailData.bizType"
          size="small"
        />
      </el-descriptions-item>
      <el-descriptions-item label="业务流水号">{{ detailData.bizNo }}</el-descriptions-item>
      <el-descriptions-item label="业务编号">{{ detailData.bizId }}</el-descriptions-item>

      <el-descriptions-item label="存证状态">
        <dict-tag
          :type="DICT_TYPE.CHAIN_DEPOSIT_STATUS"
          :value="detailData.depositStatus"
          size="small"
        />
      </el-descriptions-item>
      <el-descriptions-item label="存证时间">
        {{ formatDate(detailData.depositTime) }}
      </el-descriptions-item>
      <el-descriptions-item label="上链时间">
        <el-text v-if="detailData.chainTime">{{ formatDate(detailData.chainTime) }}</el-text>
        <el-text v-else>-</el-text>
      </el-descriptions-item>
      <el-descriptions-item label="区块高度">
        <el-text v-if="detailData.blockNumber">{{ detailData.blockNumber }}</el-text>
        <el-text v-else>-</el-text>
      </el-descriptions-item>
      <el-descriptions-item label="GAS消耗">
        <el-text v-if="detailData.gasUsed">{{ detailData.gasUsed }}</el-text>
        <el-text v-else>-</el-text></el-descriptions-item
      >
      <el-descriptions-item label="交易哈希" :span="2">
        <template v-if="detailData.txHash">
          {{ detailData.txHash }}
          <el-button type="text" size="small" @click="copyToClipboard(detailData.txHash)"
            >复制</el-button
          >
        </template>
        <span v-else>-</span>
      </el-descriptions-item>
    </el-descriptions>
    <!-- 分割线 -->
    <el-divider />

    <!-- 子表的表单 -->
    <el-tabs model-value="depositRecord">
      <el-tab-pane label="交易信息" name="depositRecord">
        <el-descriptions
          :column="2"
          label-class-name="desc-label"
          class="uniform-descriptions"
          direction="vertical"
          :border="true"
        >
          <el-descriptions-item label="内容哈希值" :span="2">
            <template v-if="detailData.contentHash">
              {{ detailData.contentHash }}
              <el-button type="text" size="small" @click="copyToClipboard(detailData.contentHash)"
                >复制</el-button
              >
            </template>
            <span v-else>—</span>
          </el-descriptions-item>
          <el-descriptions-item label="原始存证内容" :span="2">
            <div class="long-field">
              <template v-if="detailData.depositContent">
                <el-text v-if="!expanded.depositContent">{{
                  truncateMiddle(detailData.depositContent, 100, 100)
                }}</el-text>
                <el-text v-else>{{ detailData.depositContent }}</el-text>
                <el-button
                  type="text"
                  size="small"
                  @click="expanded.depositContent = !expanded.depositContent"
                  >{{ expanded.depositContent ? '收起' : '查看全部' }}</el-button
                >
                <el-button
                  type="text"
                  size="small"
                  @click="copyToClipboard(detailData.depositContent)"
                  >复制</el-button
                >
              </template>
              <el-text v-else>—</el-text>
            </div>
          </el-descriptions-item>

          <el-descriptions-item label="文件存储路径">
            <el-text v-if="detailData.fileKey">{{ detailData.fileKey }}</el-text>
            <el-text v-else>-</el-text>
          </el-descriptions-item>
          <el-descriptions-item label="文件哈希值">
            <el-text v-if="detailData.fileHash">{{ detailData.fileHash }}</el-text>
            <el-text v-else>-</el-text>
          </el-descriptions-item>

          <el-descriptions-item label="结果码">{{ detailData.resultCode }}</el-descriptions-item>
          <el-descriptions-item label="执行代码">{{ detailData.execCode }}</el-descriptions-item>

          <el-descriptions-item label="交易完成">
            <dict-tag
              :type="DICT_TYPE.INFRA_BOOLEAN_STRING"
              :value="detailData.txFinish"
              size="small"
            />
          </el-descriptions-item>
          <el-descriptions-item label="交易成功">
            <dict-tag
              :type="DICT_TYPE.INFRA_BOOLEAN_STRING"
              :value="detailData.txSuccess"
              size="small"
            />
          </el-descriptions-item>
          <!-- <el-descriptions-item label="验证时间">
            <el-text v-if="detailData.verifyTime">{{ formatDate(detailData.verifyTime) }}</el-text>
            <el-text v-else>-</el-text>
          </el-descriptions-item> -->
          <el-descriptions-item label="交易信息" :span="2">
            <el-text label="交易信息">
              {{ detailData.txErrorMsg }}
            </el-text>
          </el-descriptions-item>

          <el-descriptions-item label="扩展元数据" :span="2">
            <el-text v-if="detailData.extension">{{ detailData.extension }}</el-text>
            <el-text v-else>-</el-text>
          </el-descriptions-item>
        </el-descriptions>
      </el-tab-pane>
      <el-tab-pane label="存证账户" name="demo03Grade">
        <el-descriptions
          :column="2"
          label-class-name="desc-label"
          class="uniform-descriptions"
          direction="vertical"
          :border="true"
        >
          <el-descriptions-item label="链ID">{{ detailData.chainId }}</el-descriptions-item>
          <el-descriptions-item label="账户名">{{ detailData.account }}</el-descriptions-item>
          <el-descriptions-item label="KMS密钥编号">
            <el-text style="white-space: pre-wrap; word-break: break-word">
              {{ detailData.kmsId }}
            </el-text>
          </el-descriptions-item>
          <el-descriptions-item label="创建时间">
            {{ formatDate(detailData.createTime) }}
          </el-descriptions-item>
          <el-descriptions-item label="更新时间">
            <el-text v-if="detailData.updateTime">{{ formatDate(detailData.updateTime) }}</el-text>
            <el-text v-else>-</el-text>
          </el-descriptions-item>
        </el-descriptions>
      </el-tab-pane>
    </el-tabs>
  </Dialog>
</template>
<script lang="ts" setup>
import { DICT_TYPE } from '@/utils/dict'
import { RecordApi } from '@/api/carbon/depositrecord'
import { formatDate } from '@/utils/formatTime'

defineOptions({ name: 'RecordDetail' })

const dialogVisible = ref(false) // 弹窗的是否展示
const detailLoading = ref(false) // 表单的加载中
const detailData = ref({} as any) // 详情数据
const message = useMessage()

// 控制长文本的展开/收起
const expanded = reactive({
  txHash: false,
  contentHash: false,
  depositContent: false,
  extension: false,
  txErrorMsg: false
})

const copyToClipboard = async (text?: string | null) => {
  if (!text) return
  try {
    await navigator.clipboard.writeText(String(text))
    message.success('已复制')
  } catch (e) {
    message.error('复制失败')
  }
}

/** 显示前20位和后20位，中间省略 */
const truncateMiddle = (val?: string | null, head = 20, tail = 20) => {
  if (!val) return ''
  const s = String(val)
  if (s.length <= head + tail) return s
  return `${s.slice(0, head)}...${s.slice(-tail)}`
}

/** 打开弹窗 */
const open = async (id: number) => {
  dialogVisible.value = true
  // 设置数据
  detailLoading.value = true
  try {
    detailData.value = await RecordApi.getRecord(id)
  } finally {
    detailLoading.value = false
  }
}
defineExpose({ open }) // 提供 open 方法，用于打开弹窗
</script>

<style scoped>
.uniform-descriptions {
  width: 100%;
}

/* 关键样式设置 */
.uniform-descriptions :deep(.el-descriptions__table) {
  table-layout: fixed; /* 固定表格布局，使各列宽度均匀 */
  width: 100%;
}

.uniform-descriptions :deep(.el-descriptions__header) {
  width: 150px; /* 设置标签列固定宽度 */
  text-align: right;
  background-color: #f5f7fa;
  padding: 12px 10px;
}

.uniform-descriptions :deep(.el-descriptions__cell) {
  padding: 5px 10px;
  word-wrap: break-word; /* 允许长单词换行 */
  word-break: break-all; /* 强制换行 */
  white-space: normal !important; /* 覆盖默认的 nowrap */
}

.uniform-descriptions :deep(.el-descriptions__content) {
  white-space: normal; /* 允许内容换行 */
  word-break: break-word; /* 更优雅的换行方式 */
}

.long-field {
  display: flex;
  align-items: center;
  gap: 8px;
}
.long-field .el-button {
  padding: 0 6px;
}
</style>
