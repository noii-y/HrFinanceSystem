<template>
  <div>
    <el-card>
      <template #header>
        <div style="display:flex; justify-content:space-between; align-items:center;">
          <el-space>
            <el-icon><Collection /></el-icon>
            <span>会计科目</span>
            <el-tooltip effect="dark" content="会计科目用于规范分类各类经济业务，形成科目体系。支持多级科目、余额方向、币种等属性，业务凭证分录都指向具体科目。" placement="top">
              <el-icon style="color:#909399"><QuestionFilled /></el-icon>
            </el-tooltip>
          </el-space>
        </div>
      </template>
      <div style="margin-bottom: 12px">
        <el-space wrap>
          <el-input v-model="filters.accountCode" placeholder="科目编码" clearable style="width: 160px" />
          <el-input v-model="filters.name" placeholder="科目名称" clearable style="width: 160px" />
          <el-select v-model.number="filters.status" placeholder="状态" clearable style="width: 140px">
            <el-option v-for="opt in binaryStatusOptions" :key="opt.value" :value="opt.value" :label="opt.label" />
          </el-select>
          <el-button :loading="loading" @click="search">查询</el-button>
          <el-button @click="() => { resetFilters(); setPage(1); search() }">重置</el-button>
          <el-button type="primary" v-permission="'finance:account:create'" @click="openNew">新建</el-button>
        </el-space>
      </div>
      <el-table :data="list" v-loading="loading" style="width: 100%" :empty-text="'暂无数据'">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="accountCode" label="科目编码" width="160" />
        <el-table-column prop="name" label="名称" width="160" />
        <el-table-column prop="parentId" label="上级科目ID" width="140" />
        <el-table-column prop="levelNo" label="级次" width="100" />
        <el-table-column prop="balanceDirection" label="方向" width="100" />
        <el-table-column prop="currencyCode" label="币种" width="120" />
        <el-table-column label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="binaryStatusType(row.status)">{{ binaryStatusText(row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="220">
          <template #default="{ row }">
            <el-space>
              <el-button size="small" v-permission="'finance:account:update'" @click="openEdit(row)">编辑</el-button>
              <el-button size="small" type="danger" v-permission="'finance:account:delete'" @click="remove(row)">删除</el-button>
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

    <!-- 科目表单 -->
    <el-dialog v-model="dialog" :title="(form as any).id ? '编辑科目' : '新建科目'">
      <el-form :model="form" label-width="100px">
        <el-form-item label="科目编码"><el-input v-model="form.accountCode" /></el-form-item>
        <el-form-item label="名称"><el-input v-model="form.name" /></el-form-item>
        <el-form-item label="上级科目ID"><el-input v-model.number="form.parentId" /></el-form-item>
        <el-form-item label="级次"><el-input v-model.number="form.levelNo" /></el-form-item>
        <el-form-item label="方向">
          <el-select v-model.number="form.balanceDirection" style="width: 180px">
            <el-option v-for="opt in balanceDirectionOptions" :key="opt.value" :value="opt.value" :label="opt.label" />
          </el-select>
        </el-form-item>
        <el-form-item label="币种"><el-input v-model="form.currencyCode" /></el-form-item>
        <el-form-item label="状态">
          <el-select v-model.number="form.status" style="width: 180px">
            <el-option v-for="opt in binaryStatusOptions" :key="opt.value" :value="opt.value" :label="opt.label" />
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
import { Collection, QuestionFilled } from '@element-plus/icons-vue'
// 介绍信息已合并到表头，移除 ModuleIntro
import { FinanceAccount, FinanceAccountAPI, FinanceAccountQuery } from '../../api/finance'
import { useCrud } from '../../composables/useCrud'
import { useStaticOptions, binaryStatusOptions, balanceDirectionOptions } from '../../composables/useOptions'

const { binaryStatusText, binaryStatusType } = useStaticOptions()

const { list, loading, dialog, form, filters, page, size, total, pageSizes, setPage, resetFilters, search, openNew, openEdit, save, remove } = useCrud<FinanceAccount, FinanceAccountQuery>(
  {
    search: (f, p, s) => FinanceAccountAPI.search(f, p, s),
    create: (d) => FinanceAccountAPI.create(d) as any,
    update: (id, d) => FinanceAccountAPI.update(id, d) as any,
    remove: (id) => FinanceAccountAPI.remove(id)
  },
  { entityName: '科目' }
)

onMounted(async () => { await search() })
</script>

<style scoped>
</style>