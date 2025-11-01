<template>
  <div>
    <div style="margin-bottom: 12px; display:flex; justify-content: space-between;">
      <el-space>
        <el-select v-model="resultFilters.batchId" placeholder="所属批次" clearable style="width: 180px">
          <el-option v-for="b in batches" :key="b.id" :value="b.id" :label="b.period || String(b.id)" />
        </el-select>
        <el-input v-model.number="resultFilters.employeeId" placeholder="员工ID" clearable style="width: 140px" />
        <el-select v-model="resultFilters.issued" placeholder="发放状态" clearable style="width: 140px">
          <el-option :value="1" label="已发放" />
          <el-option :value="0" label="未发放" />
        </el-select>
        <el-button :loading="resultLoading" @click="searchResults">查询</el-button>
        <el-button type="primary" v-permission="'salary:compute'" :loading="calcLoading" @click="onCalculate">计算当前批次</el-button>
      </el-space>
    </div>
    <el-table :data="results" v-loading="resultLoading" style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="batchId" label="批次ID" width="100" />
      <el-table-column prop="employeeId" label="员工ID" width="100" />
      <el-table-column prop="grossAmount" label="应发" width="120" />
      <el-table-column prop="taxAmount" label="个税" width="120" />
      <el-table-column prop="socialAmount" label="社保" width="120" />
      <el-table-column prop="netAmount" label="实发" width="120" />
      <el-table-column prop="issued" label="发放" width="100" />
      <el-table-column label="操作" width="220">
        <template #default="{ row }">
          <el-space>
            <el-button size="small" v-permission="'salary:result:update'" @click="openResultEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" v-permission="'salary:result:delete'" @click="removeResult(row)">删除</el-button>
          </el-space>
        </template>
      </el-table-column>
    </el-table>
    <div style="margin-top:12px; display:flex; justify-content:flex-end;">
      <el-pagination
        v-model:current-page="page"
        v-model:page-size="size"
        :page-sizes="pageSizes"
        layout="total, sizes, prev, pager, next, jumper"
        :total="total"
        @current-change="(p:number)=>{ setPage(p); searchResults() }"
        @size-change="(s:number)=>{ setPageSize(s); searchResults() }"
      />
    </div>

    <el-dialog v-model="resultDialog" title="核算结果" width="640px">
      <el-form :model="resultForm" label-width="120px">
        <el-form-item label="批次ID">
          <el-select v-model="resultForm.batchId" placeholder="请选择批次" style="width:100%">
            <el-option v-for="b in batches" :key="b.id" :value="b.id" :label="b.period || String(b.id)" />
          </el-select>
        </el-form-item>
        <el-form-item label="员工ID">
          <el-input v-model="resultForm.employeeId" placeholder="请输入员工ID" />
        </el-form-item>
        <el-form-item label="应发金额">
          <el-input v-model="resultForm.grossAmount" placeholder="数字" />
        </el-form-item>
        <el-form-item label="个税金额">
          <el-input v-model="resultForm.taxAmount" placeholder="数字" />
        </el-form-item>
        <el-form-item label="社保合计">
          <el-input v-model="resultForm.socialAmount" placeholder="数字" />
        </el-form-item>
        <el-form-item label="实发金额">
          <el-input v-model="resultForm.netAmount" placeholder="数字" />
        </el-form-item>
        <el-form-item label="发放状态">
          <el-select v-model="resultForm.issued" placeholder="请选择">
            <el-option :value="1" label="已发放" />
            <el-option :value="0" label="未发放" />
          </el-select>
        </el-form-item>
        <el-form-item label="明细JSON">
          <el-input v-model="resultForm.detailsJson" type="textarea" placeholder="各薪资项结果JSON" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-space>
          <el-button @click="resultDialog=false">取消</el-button>
          <el-button type="primary" @click="saveResult">保存</el-button>
        </el-space>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRoute } from 'vue-router'
import { useCrud } from '../../composables/useCrud'
import { useOptions } from '../../composables/useOptions'
import { SalaryCalcBatchAPI, type SalaryCalcBatch, SalaryResultAPI, type SalaryResult } from '../../api/salary'
import { ElMessage } from 'element-plus'

// 下拉选项使用缓存（批次）
const { options: batches, refresh: refreshBatches } = useOptions<SalaryCalcBatch>(
  'salary-batches',
  async () => {
    const resp = await SalaryCalcBatchAPI.search({}, 1, 100)
    return (resp && Array.isArray(resp.records)) ? resp.records : []
  }
)

// 统一到 useCrud，接入分页与内置消息
const {
  list: results,
  loading: resultLoading,
  dialog: resultDialog,
  form: resultForm,
  filters: resultFilters,
  page,
  size,
  total,
  pageSizes,
  setPage,
  setPageSize,
  search: searchResults,
  openEdit: openResultEdit,
  save: saveResult,
  remove: removeResult
} = useCrud<SalaryResult, { batchId?: number; employeeId?: number; issued?: number }>(
  SalaryResultAPI,
  {
    pageSize: 10,
    entityName: '结果'
  }
)

const route = useRoute()
onMounted(async () => {
  await refreshBatches()
  const qBid = route.query.batchId
  if (qBid) {
    const parsed = Array.isArray(qBid) ? qBid[0] : qBid
    const num = Number(parsed)
    if (!Number.isNaN(num)) resultFilters.batchId = num
  }
  await searchResults()
})

// 计算当前选择的批次
const calcLoading = ref(false)
const onCalculate = async () => {
  const bid = resultFilters.batchId
  if (!bid) {
    ElMessage.warning('请先在筛选中选择批次')
    return
  }
  calcLoading.value = true
  try {
    const ok = await SalaryCalcBatchAPI.calculate(bid)
    if (ok) {
      ElMessage.success('批次计算完成')
      await refreshBatches()
      await searchResults()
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