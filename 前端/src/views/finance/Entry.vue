<template>
  <div>
    <el-card>
      <template #header>
        <div style="display:flex; justify-content:space-between; align-items:center;">
          <el-space>
            <el-icon><List /></el-icon>
            <span>记账分录</span>
            <el-tooltip effect="dark" content="分录是凭证中的一条记录，包含科目、借方/贷方金额与摘要。多条分录共同组成一张凭证，且借贷必须平衡。" placement="top">
              <el-icon style="color:#909399"><QuestionFilled /></el-icon>
            </el-tooltip>
          </el-space>
        </div>
      </template>
      <div style="margin-bottom: 12px">
        <el-space wrap>
          <el-input v-model.number="filters.voucherId" placeholder="凭证ID" clearable style="width: 160px" />
          <el-input v-model.number="filters.accountId" placeholder="科目ID" clearable style="width: 160px" />
          <el-input v-model="filters.summary" placeholder="摘要包含" clearable style="width: 200px" />
          <el-button :loading="loading" @click="search">查询</el-button>
          <el-button @click="() => { resetFilters(); setPage(1); search() }">重置</el-button>
          <el-button type="primary" v-permission="'finance:voucher-entry:create'" @click="openNew">新建</el-button>
        </el-space>
      </div>
      <el-table :data="list" v-loading="loading" style="width: 100%" :empty-text="'暂无数据'">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="voucherId" label="凭证ID" width="120" />
        <el-table-column prop="entryNo" label="序号" width="90" />
        <el-table-column prop="accountId" label="科目ID" width="120" />
        <el-table-column prop="debitAmount" label="借方" width="140" />
        <el-table-column prop="creditAmount" label="贷方" width="140" />
        <el-table-column prop="summary" label="摘要" />
        <el-table-column label="操作" width="220">
          <template #default="{ row }">
            <el-space>
              <el-button size="small" v-permission="'finance:voucher-entry:update'" @click="openEdit(row)">编辑</el-button>
              <el-popconfirm title="确认删除该分录？" @confirm="remove(row)">
                <template #reference>
                  <el-button size="small" type="danger" v-permission="'finance:voucher-entry:delete'">删除</el-button>
                </template>
              </el-popconfirm>
            </el-space>
          </template>
        </el-table-column>
      </el-table>
      <div style="margin-top: 8px; text-align: right">
        <el-pagination
          v-model:current-page="page"
          v-model:page-size="size"
          layout="total, prev, pager, next, sizes"
          :page-sizes="pageSizes"
          :total="total"
          @current-change="search"
          @size-change="search"
        />
      </div>
    </el-card>

    <!-- 分录表单 -->
    <el-dialog v-model="dialog" :title="(form as any).id ? '编辑分录' : '新建分录'">
      <el-form :model="form" label-width="100px">
        <el-form-item label="凭证ID"><el-input v-model.number="form.voucherId" /></el-form-item>
        <el-form-item label="序号"><el-input v-model.number="form.entryNo" /></el-form-item>
        <el-form-item label="科目ID"><el-input v-model.number="form.accountId" /></el-form-item>
        <el-form-item label="借方"><el-input v-model="form.debitAmount" /></el-form-item>
        <el-form-item label="贷方"><el-input v-model="form.creditAmount" /></el-form-item>
        <el-form-item label="摘要"><el-input v-model="form.summary" /></el-form-item>
      </el-form>
      <template #footer>
        <el-space>
          <el-button @click="dialog = false">取消</el-button>
          <el-button type="primary" @click="save">保存</el-button>
        </el-space>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted } from 'vue'
import { List, QuestionFilled } from '@element-plus/icons-vue'
import { FinanceVoucherEntry, FinanceVoucherEntryAPI, FinanceVoucherEntryQuery } from '../../api/finance'
import { useCrud } from '../../composables/useCrud'

const { list, loading, dialog, form, filters, page, size, total, pageSizes, setPage, resetFilters, search, openNew, openEdit, save, remove } = useCrud<FinanceVoucherEntry, FinanceVoucherEntryQuery>(
  {
    search: (f, p, s) => FinanceVoucherEntryAPI.search(f, p, s),
    create: (d) => FinanceVoucherEntryAPI.create(d) as any,
    update: (id, d) => FinanceVoucherEntryAPI.update(id, d) as any,
    remove: (id) => FinanceVoucherEntryAPI.remove(id)
  },
  { entityName: '分录' }
)

onMounted(async () => { await search() })
</script>

<style scoped>
</style>