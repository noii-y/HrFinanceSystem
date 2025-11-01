<template>
  <div>
    <el-card>
      <template #header>
        <div style="display:flex; justify-content:space-between; align-items:center;">
          <el-space>
            <el-icon><Document /></el-icon>
            <span>记账凭证</span>
            <el-tooltip effect="dark" content="凭证用于记录一笔会计业务的完整信息，包含凭证编号、日期、期间与多条分录。凭证状态支持草稿/审核/过账/作废。" placement="top">
              <el-icon style="color:#909399"><QuestionFilled /></el-icon>
            </el-tooltip>
          </el-space>
        </div>
      </template>
      <div style="margin-bottom: 12px">
        <el-space wrap>
          <el-input v-model="filters.voucherNo" placeholder="凭证编号" clearable style="width: 160px" />
          <el-input v-model="filters.period" placeholder="期间 YYYY-MM" clearable style="width: 160px" />
          <el-select v-model.number="filters.status" placeholder="状态" clearable style="width: 140px">
            <el-option :value="0" label="草稿" />
            <el-option :value="1" label="审核" />
            <el-option :value="2" label="过账" />
            <el-option :value="3" label="作废" />
          </el-select>
          <el-button :loading="loading" @click="search">查询</el-button>
          <el-button @click="() => { resetFilters(); setPage(1); search() }">重置</el-button>
          <el-button type="primary" v-permission="'finance:voucher:create'" @click="openNew">新建</el-button>
        </el-space>
      </div>
      <el-table :data="list" v-loading="loading" style="width: 100%" :empty-text="'暂无数据'">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="voucherNo" label="凭证编号" width="160" />
        <el-table-column prop="voucherDate" label="凭证日期" width="140" />
        <el-table-column prop="period" label="会计期间" width="120" />
        <el-table-column prop="totalDebit" label="借方合计" width="140" />
        <el-table-column prop="totalCredit" label="贷方合计" width="140" />
        <el-table-column label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="voucherStatusType(row.status)">{{ voucherStatusText(row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="220">
          <template #default="{ row }">
            <el-space>
              <el-button size="small" v-permission="'finance:voucher:update'" @click="openEdit(row)">编辑</el-button>
              <el-button size="small" type="danger" v-permission="'finance:voucher:delete'" @click="remove(row)">删除</el-button>
              <el-button size="small" type="success" v-permission="'finance:voucher:post'" :disabled="row.status === 2" @click="post(row)">过账</el-button>
              <el-button size="small" type="warning" v-permission="'finance:voucher:unpost'" :disabled="row.status !== 2" @click="unpost(row)">反过账</el-button>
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

    <!-- 凭证表单 -->
    <el-dialog v-model="dialog" :title="(form as any).id ? '编辑凭证' : '新建凭证'">
      <el-form :model="form" label-width="100px">
        <el-form-item label="凭证编号"><el-input v-model="form.voucherNo" /></el-form-item>
        <el-form-item label="凭证日期"><el-date-picker v-model="form.voucherDate" type="date" value-format="YYYY-MM-DD" /></el-form-item>
        <el-form-item label="会计期间"><el-input v-model="form.period" placeholder="YYYY-MM" /></el-form-item>
        <el-form-item label="来源场景"><el-input v-model="form.sourceScene" /></el-form-item>
        <el-form-item label="借方合计"><el-input v-model="form.totalDebit" /></el-form-item>
        <el-form-item label="贷方合计"><el-input v-model="form.totalCredit" /></el-form-item>
        <el-form-item label="状态">
          <el-select v-model.number="form.status" style="width: 180px">
            <el-option v-for="opt in voucherStatusOptions" :key="opt.value" :value="opt.value" :label="opt.label" />
          </el-select>
        </el-form-item>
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
import { Document, QuestionFilled } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import { FinanceVoucher, FinanceVoucherAPI, FinanceVoucherQuery } from '../../api/finance'
import { useCrud } from '../../composables/useCrud'
import { useStaticOptions, voucherStatusOptions } from '../../composables/useOptions'

const { voucherStatusText, voucherStatusType } = useStaticOptions()

const { list, loading, dialog, form, filters, page, size, total, pageSizes, setPage, resetFilters, search, openNew, openEdit, save, remove } = useCrud<FinanceVoucher, FinanceVoucherQuery>(
  {
    search: (f, p, s) => FinanceVoucherAPI.search(f, p, s),
    create: (d) => FinanceVoucherAPI.create(d) as any,
    update: (id, d) => FinanceVoucherAPI.update(id, d) as any,
    remove: (id) => FinanceVoucherAPI.remove(id)
  },
  { entityName: '凭证' }
)

onMounted(async () => { await search() })

async function post(row: FinanceVoucher) {
  try {
    await FinanceVoucherAPI.post(Number(row.id))
    ElMessage.success('过账成功')
    await search()
  } catch (e) {
    ElMessage.error('过账失败')
  }
}

async function unpost(row: FinanceVoucher) {
  try {
    await FinanceVoucherAPI.unpost(Number(row.id))
    ElMessage.success('反过账成功')
    await search()
  } catch (e) {
    ElMessage.error('反过账失败')
  }
}
</script>

<style scoped>
</style>