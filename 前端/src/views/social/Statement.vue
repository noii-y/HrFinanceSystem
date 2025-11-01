<template>
  <div>
    <div style="margin-bottom: 12px;">
      <el-space wrap>
        <el-input v-model.number="stmtFilters.companyId" placeholder="公司ID" clearable style="width: 120px" />
        <el-input v-model="stmtFilters.period" placeholder="期间 YYYY-MM" clearable style="width: 140px" />
        <el-select v-model.number="stmtFilters.status" placeholder="状态" clearable style="width: 140px">
          <el-option :value="0" label="初始化" />
          <el-option :value="1" label="对账生成" />
          <el-option :value="2" label="已申报" />
          <el-option :value="3" label="已缴纳" />
          <el-option :value="4" label="失败" />
        </el-select>
        <el-button :loading="stmtLoading" @click="searchStmt">查询</el-button>
        <el-button v-permission="'social:statement:create'" @click="openStmtNew" type="primary">新增申报</el-button>
      </el-space>
    </div>
    <el-table :data="stmtList" v-loading="stmtLoading" style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="period" label="期间" width="120" />
      <el-table-column prop="totalEmpCount" label="参保人数" width="120" />
      <el-table-column prop="empContribAmount" label="个人合计" width="140" />
      <el-table-column prop="cmpContribAmount" label="公司合计" width="140" />
      <el-table-column prop="housingAmount" label="公积金" width="120" />
      <el-table-column prop="status" label="状态" width="100" />
      <el-table-column prop="fileRef" label="文件引用" />
      <el-table-column label="操作" width="220">
        <template #default="{ row }">
          <el-space>
            <el-button size="small" v-permission="'social:statement:update'" @click="openStmtEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" v-permission="'social:statement:delete'" @click="removeStmt(row)">删除</el-button>
          </el-space>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="stmtDialog" title="申报与对账" width="640px">
      <el-form :model="stmtForm" label-width="120px">
        <el-form-item label="公司ID">
          <el-input v-model.number="stmtForm.companyId" />
        </el-form-item>
        <el-form-item label="期间">
          <el-input v-model="stmtForm.period" placeholder="YYYY-MM" />
        </el-form-item>
        <el-form-item label="参保人数">
          <el-input v-model.number="stmtForm.totalEmpCount" />
        </el-form-item>
        <el-form-item label="个人合计">
          <el-input v-model="stmtForm.empContribAmount" />
        </el-form-item>
        <el-form-item label="公司合计">
          <el-input v-model="stmtForm.cmpContribAmount" />
        </el-form-item>
        <el-form-item label="公积金">
          <el-input v-model="stmtForm.housingAmount" />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="stmtForm.status" placeholder="选择状态">
            <el-option :value="0" label="初始化" />
            <el-option :value="1" label="对账生成" />
            <el-option :value="2" label="已申报" />
            <el-option :value="3" label="已缴纳" />
            <el-option :value="4" label="失败" />
          </el-select>
        </el-form-item>
        <el-form-item label="文件引用">
          <el-input v-model="stmtForm.fileRef" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-space>
          <el-button @click="stmtDialog=false">取消</el-button>
          <el-button type="primary" @click="saveStmt">保存</el-button>
        </el-space>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted } from 'vue'
import { SocialStatementAPI, type SocialStatement } from '../../api/social'
import { useCrud } from '../../composables/useCrud'

type StmtFilters = Partial<{ companyId: number; period: string; status: number }>
const { list, loading, dialog, form, filters, search, openNew, openEdit, save, remove } =
  useCrud<SocialStatement, StmtFilters>(SocialStatementAPI, { entityName: '申报记录', initialForm: {} })

const stmtList = list
const stmtLoading = loading
const stmtDialog = dialog
const stmtForm = form as SocialStatement
const stmtFilters = filters as StmtFilters

const searchStmt = () => search()
const openStmtNew = () => openNew()
const openStmtEdit = (row: SocialStatement) => openEdit(row)
const saveStmt = () => save()
const removeStmt = (row: SocialStatement) => remove(row)

onMounted(async () => { await searchStmt() })
</script>

<style scoped>
</style>