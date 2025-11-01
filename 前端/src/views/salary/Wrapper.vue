<template>
  <div>
    <el-card shadow="never">
      <template #header>
        <div style="display:flex;justify-content:space-between;align-items:center;">
          <el-space>
            <span>{{ headerTitle }}</span>
            <el-tooltip placement="top" :content="headerDesc">
              <el-icon><QuestionFilled /></el-icon>
            </el-tooltip>
          </el-space>
          <el-space>
            <el-button type="primary" v-permission="'salary:compute'" @click="openComputeDialog">计算薪资</el-button>
          </el-space>
        </div>
      </template>
      <router-view />
    </el-card>

    <el-dialog v-model="computeDialog" title="选择批次进行计算" width="520px">
      <el-form label-width="120px">
        <el-form-item label="所属批次">
          <el-select v-model="selectedBatchId" placeholder="请选择批次" style="width:100%" :loading="batchLoading">
            <el-option v-for="b in batchOptions" :key="b.id" :value="b.id" :label="b.period || String(b.id)" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-space>
          <el-button @click="computeDialog=false">取消</el-button>
          <el-button type="primary" :disabled="!selectedBatchId" :loading="calcLoading" @click="confirmCompute">开始计算</el-button>
        </el-space>
      </template>
    </el-dialog>
  </div>
  
</template>

<script setup lang="ts">
import { computed, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { QuestionFilled } from '@element-plus/icons-vue'
import { SalaryCalcBatchAPI, type SalaryCalcBatch } from '../../api/salary'

const route = useRoute()
const router = useRouter()

const headerTitle = computed(() => {
  const last = route.matched[route.matched.length - 1]
  return (last?.meta?.title as string) || '薪酬中心'
})

const headerDesc = computed(() => {
  const p = route.path
  if (p.startsWith('/salary/scheme')) return '配置薪酬方案，定义核算规则与周期。'
  if (p.startsWith('/salary/item')) return '维护薪酬项目，设置项类型与计算。'
  if (p.startsWith('/salary/group')) return '管理员工分组，用于批量核算与发薪。'
  if (p.startsWith('/salary/batch')) return '生成与维护发薪批次，控制发薪周期。'
  if (p.startsWith('/salary/result')) return '查看发薪结果，支持查询与导出。'
  return '薪酬中心：配置方案、项目、分组与发薪流程。'
})

// 头部“计算薪资”按钮：弹窗选择批次，一键计算并跳转查看
const computeDialog = ref(false)
const batchOptions = ref<SalaryCalcBatch[]>([])
const batchLoading = ref(false)
const selectedBatchId = ref<number | null>(null)
const calcLoading = ref(false)

const openComputeDialog = async () => {
  computeDialog.value = true
  batchLoading.value = true
  try {
    const resp = await SalaryCalcBatchAPI.search({}, 1, 100)
    batchOptions.value = (resp && Array.isArray(resp.records)) ? resp.records : []
    if (!batchOptions.value.length) {
      ElMessage.warning('暂无批次，请先前往“批次”页创建')
    }
  } catch (e) {
    ElMessage.error('加载批次列表失败')
  } finally {
    batchLoading.value = false
  }
}

const confirmCompute = async () => {
  if (!selectedBatchId.value) return
  calcLoading.value = true
  try {
    const ok = await SalaryCalcBatchAPI.calculate(selectedBatchId.value)
    if (ok) {
      ElMessage.success('批次计算完成')
      computeDialog.value = false
      router.push({ path: '/salary/result', query: { batchId: String(selectedBatchId.value) } })
    } else {
      ElMessage.error('批次计算失败')
    }
  } catch (e) {
    ElMessage.error('调用计算接口出错')
  } finally {
    calcLoading.value = false
  }
}
</script>

<style scoped>
</style>