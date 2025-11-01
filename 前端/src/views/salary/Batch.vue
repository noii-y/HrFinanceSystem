<template>
  <div>
    <div style="margin-bottom: 12px; display:flex; justify-content: space-between;">
      <el-space>
        <el-select v-model="batchFilters.groupId" placeholder="所属薪资组" clearable style="width: 180px">
          <el-option v-for="g in groups" :key="g.id" :value="g.id" :label="g.name || g.groupCode" />
        </el-select>
        <el-input v-model="batchFilters.period" placeholder="期间（YYYY-MM）" clearable style="width: 160px" />
        <el-select v-model="batchFilters.status" placeholder="状态" clearable style="width: 140px">
          <el-option :value="0" label="初始化" />
          <el-option :value="1" label="计算中" />
          <el-option :value="2" label="已完成" />
          <el-option :value="3" label="失败" />
          <el-option :value="4" label="已发放" />
        </el-select>
        <el-select v-model="batchFilters.triggerType" placeholder="触发类型" clearable style="width: 140px">
          <el-option :value="1" label="人工" />
          <el-option :value="2" label="定时" />
        </el-select>
        <el-button type="primary" v-permission="'salary:batch:create'" @click="openBatchNew">新建批次</el-button>
        <el-button :loading="batchLoading" @click="searchBatches">查询</el-button>
      </el-space>
    </div>
    <el-table :data="batches" v-loading="batchLoading" style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="groupId" label="薪资组ID" width="120" />
      <el-table-column prop="period" label="期间" />
      <el-table-column prop="status" label="状态" width="120" />
      <el-table-column prop="triggerType" label="触发类型" width="120" />
      <el-table-column prop="totalEmployees" label="员工数" width="100" />
      <el-table-column label="操作" width="260">
        <template #default="{ row }">
          <el-space>
            <el-button size="small" v-permission="'salary:batch:update'" @click="openBatchEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" v-permission="'salary:batch:delete'" @click="removeBatch(row)">删除</el-button>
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
        @current-change="(p:number)=>{ setPage(p); searchBatches() }"
        @size-change="(s:number)=>{ setPageSize(s); searchBatches() }"
      />
    </div>

    <el-dialog v-model="batchDialog" title="核算批次" width="640px">
      <el-form :model="batchForm" label-width="120px">
        <el-form-item label="所属薪资组">
          <el-select v-model="batchForm.groupId" placeholder="请选择组" style="width:100%">
            <el-option v-for="g in groups" :key="g.id" :value="g.id" :label="g.name || g.groupCode" />
          </el-select>
        </el-form-item>
        <el-form-item label="期间（YYYY-MM）">
          <el-input v-model="batchForm.period" placeholder="例如：2025-01" />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="batchForm.status" placeholder="请选择">
            <el-option :value="0" label="初始化" />
            <el-option :value="1" label="计算中" />
            <el-option :value="2" label="已完成" />
            <el-option :value="3" label="失败" />
            <el-option :value="4" label="已发放" />
          </el-select>
        </el-form-item>
        <el-form-item label="触发类型">
          <el-select v-model="batchForm.triggerType" placeholder="请选择">
            <el-option :value="1" label="人工" />
            <el-option :value="2" label="定时" />
          </el-select>
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="batchForm.remark" placeholder="备注/失败原因" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-space>
          <el-button @click="batchDialog=false">取消</el-button>
          <el-button type="primary" @click="saveBatch">保存</el-button>
        </el-space>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted } from 'vue'
import { useCrud } from '../../composables/useCrud'
import { useOptions } from '../../composables/useOptions'
import { SalaryGroupAPI, type SalaryGroup, SalaryCalcBatchAPI, type SalaryCalcBatch } from '../../api/salary'

// 下拉选项使用缓存
const { options: groups, refresh: refreshGroups } = useOptions<SalaryGroup>(
  'salary-groups',
  async () => {
    const resp = await SalaryGroupAPI.search({}, 1, 100)
    return (resp && Array.isArray(resp.records)) ? resp.records : []
  }
)

// 统一到 useCrud，接入分页与内置消息
const {
  list: batches,
  loading: batchLoading,
  dialog: batchDialog,
  form: batchForm,
  filters: batchFilters,
  page,
  size,
  total,
  pageSizes,
  setPage,
  setPageSize,
  search: searchBatches,
  openNew: openBatchNew,
  openEdit: openBatchEdit,
  save: saveBatch,
  remove: removeBatch
} = useCrud<SalaryCalcBatch, { groupId?: number; period?: string; status?: number; triggerType?: number }>(
  SalaryCalcBatchAPI,
  {
    pageSize: 10,
    entityName: '批次',
    initialForm: { status: 0, triggerType: 1, totalEmployees: 0, remark: '' }
  }
)

onMounted(async () => { await refreshGroups(); await searchBatches() })
</script>

<style scoped>
</style>