<template>
  <div>
    <div style="margin-bottom: 12px; display:flex; justify-content: space-between;">
      <el-space>
        <el-input v-model="schemeFilters.keyword" placeholder="按编码/名称筛选" clearable style="width: 240px" />
        <el-button type="primary" v-permission="'salary:scheme:create'" @click="openSchemeNew">新建方案</el-button>
        <el-button :loading="schemeLoading" @click="loadSchemes">刷新</el-button>
      </el-space>
    </div>
    <el-table :data="filteredSchemes" v-loading="schemeLoading" style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="schemeCode" label="方案编码" width="140" />
      <el-table-column prop="name" label="方案名称" />
      <el-table-column prop="status" label="状态" width="100" />
      <el-table-column label="操作" width="220">
        <template #default="{ row }">
          <el-space>
            <el-button size="small" v-permission="'salary:scheme:update'" @click="openSchemeEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" v-permission="'salary:scheme:delete'" @click="removeScheme(row)">删除</el-button>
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
        @current-change="(p:number)=>{ setPage(p); loadSchemes() }"
        @size-change="(s:number)=>{ setPageSize(s); loadSchemes() }"
      />
    </div>

    <el-dialog v-model="schemeDialog" title="薪资方案" width="520px">
      <el-form :model="schemeForm" label-width="96px">
        <el-form-item label="方案编码">
          <el-input v-model="schemeForm.schemeCode" placeholder="请输入编码" />
        </el-form-item>
        <el-form-item label="方案名称">
          <el-input v-model="schemeForm.name" placeholder="请输入名称" />
        </el-form-item>
        <el-form-item label="生效日期">
          <el-date-picker v-model="schemeForm.effectiveDate" type="date" placeholder="选择日期" style="width:100%" />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="schemeForm.status" placeholder="请选择">
            <el-option :value="1" label="启用" />
            <el-option :value="0" label="停用" />
          </el-select>
        </el-form-item>
        <el-form-item label="说明">
          <el-input v-model="schemeForm.description" type="textarea" placeholder="方案说明" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-space>
          <el-button @click="schemeDialog=false">取消</el-button>
          <el-button type="primary" @click="saveScheme">保存</el-button>
        </el-space>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted } from 'vue'
import { useCrud } from '../../composables/useCrud'
import { SalarySchemeAPI, type SalaryScheme } from '../../api/salary'

// 适配器：list + 本地筛选 + 分页切片
const SchemeApiAdapter = {
  async search(filters: { keyword?: string }, page: number, size: number) {
    const all = await SalarySchemeAPI.list()
    const k = (filters.keyword || '').trim().toLowerCase()
    const filtered = k
      ? all.filter(s => (s.schemeCode || '').toLowerCase().includes(k) || (s.name || '').toLowerCase().includes(k))
      : all
    const total = filtered.length
    const start = (page - 1) * size
    const records = filtered.slice(start, start + size)
    return { records, total }
  },
  create: (data: SalaryScheme) => SalarySchemeAPI.create(data),
  update: (id: number, data: SalaryScheme) => SalarySchemeAPI.update(id, data),
  remove: (id: number) => SalarySchemeAPI.remove(id)
}

const {
  list: schemes,
  loading: schemeLoading,
  dialog: schemeDialog,
  form: schemeForm,
  filters: schemeFilters,
  page,
  size,
  total,
  pageSizes,
  setPage,
  setPageSize,
  search: loadSchemes,
  openNew: openSchemeNew,
  openEdit: openSchemeEdit,
  save: saveScheme,
  remove: removeScheme
} = useCrud<SalaryScheme, { keyword?: string }>(SchemeApiAdapter, {
  pageSize: 10,
  pageSizes: [10, 20, 50, 100],
  entityName: '方案',
  initialForm: { schemeCode: '', name: '', effectiveDate: '', status: 1, description: '' }
})

onMounted(async () => { await loadSchemes() })
</script>

<style scoped>
</style>