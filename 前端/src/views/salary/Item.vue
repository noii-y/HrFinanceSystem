<template>
  <div>
    <div style="margin-bottom: 12px; display:flex; justify-content: space-between;">
      <el-space>
        <el-select v-model="itemFilters.schemeId" placeholder="所属方案" clearable style="width: 180px">
          <el-option v-for="s in schemes" :key="s.id" :value="s.id" :label="s.name || s.schemeCode" />
        </el-select>
        <el-select v-model="itemFilters.itemType" placeholder="项类型" clearable style="width: 140px">
          <el-option :value="1" label="应发" />
          <el-option :value="2" label="扣减" />
          <el-option :value="3" label="税额" />
          <el-option :value="4" label="福利" />
        </el-select>
        <el-input v-model="itemFilters.itemCode" placeholder="编码包含" clearable style="width: 160px" />
        <el-input v-model="itemFilters.name" placeholder="名称包含" clearable style="width: 160px" />
        <el-button type="primary" v-permission="'salary:item:create'" @click="openItemNew">新建薪资项</el-button>
        <el-button :loading="itemLoading" @click="searchItems">查询</el-button>
        <!-- 导入/导出 -->
        <el-button type="warning" @click="importDialog=true">批量导入</el-button>
        <el-button type="info" @click="onExportItems">导出</el-button>
      </el-space>
    </div>
    <el-table :data="items" v-loading="itemLoading" style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="itemCode" label="项编码" width="140" />
      <el-table-column prop="name" label="项名称" />
      <el-table-column prop="itemType" label="类型" width="100" />
      <el-table-column prop="isVisible" label="员工可见" width="100" />
      <el-table-column prop="sortOrder" label="排序" width="100" />
      <el-table-column label="操作" width="220">
        <template #default="{ row }">
          <el-space>
            <el-button size="small" v-permission="'salary:item:update'" @click="openItemEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" v-permission="'salary:item:delete'" @click="removeItem(row)">删除</el-button>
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
        @current-change="(p:number)=>{ setPage(p); searchItems() }"
        @size-change="(s:number)=>{ setPageSize(s); searchItems() }"
      />
    </div>

    <el-dialog v-model="itemDialog" title="薪资项" width="640px">
      <el-form :model="itemForm" label-width="120px">
        <el-form-item label="所属方案">
          <el-select v-model="itemForm.schemeId" placeholder="请选择方案" style="width:100%">
            <el-option v-for="s in schemes" :key="s.id" :value="s.id" :label="s.name || s.schemeCode" />
          </el-select>
        </el-form-item>
        <el-form-item label="项编码">
          <el-input v-model="itemForm.itemCode" placeholder="请输入编码" />
        </el-form-item>
        <el-form-item label="项名称">
          <el-input v-model="itemForm.name" placeholder="请输入名称" />
        </el-form-item>
        <el-form-item label="项类型">
          <el-select v-model="itemForm.itemType" placeholder="请选择类型">
            <el-option :value="1" label="应发" />
            <el-option :value="2" label="扣减" />
            <el-option :value="3" label="税额" />
            <el-option :value="4" label="福利" />
          </el-select>
        </el-form-item>
        <el-form-item label="计算公式">
          <el-input v-model="itemForm.calcFormula" placeholder="可录入表达式占位" />
        </el-form-item>
        <el-form-item label="计入税前">
          <el-switch v-model="itemForm.isTaxable" :active-value="1" :inactive-value="0" />
        </el-form-item>
        <el-form-item label="计入社保基数">
          <el-switch v-model="itemForm.isSocialBase" :active-value="1" :inactive-value="0" />
        </el-form-item>
        <el-form-item label="员工可见">
          <el-switch v-model="itemForm.isVisible" :active-value="1" :inactive-value="0" />
        </el-form-item>
        <el-form-item label="保留小数位数">
          <el-input-number v-model="itemForm.precisionScale" :min="0" :max="6" />
        </el-form-item>
        <el-form-item label="排序序号">
          <el-input-number v-model="itemForm.sortOrder" :min="0" :max="9999" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-space>
          <el-button @click="itemDialog=false">取消</el-button>
          <el-button type="primary" @click="saveItem">保存</el-button>
        </el-space>
      </template>
    </el-dialog>
    <!-- 批量导入对话框 -->
    <el-dialog v-model="importDialog" title="批量导入薪资项" width="600px">
      <div>
        <p>请粘贴JSON数组，示例：</p>
        <pre style="background:#f5f7fa;padding:8px;border-radius:4px;white-space:pre-wrap;">[{"schemeId":1,"itemCode":"BASIC","name":"基本工资","itemType":1,"isVisible":1},{"schemeId":1,"itemCode":"DEDUCT","name":"扣减","itemType":2,"isVisible":1}]</pre>
        <el-input v-model="importText" type="textarea" :rows="8" placeholder="粘贴JSON数组" />
      </div>
      <template #footer>
        <el-space>
          <el-button @click="importDialog=false">取消</el-button>
          <el-button type="primary" @click="onConfirmImport">确认导入</el-button>
        </el-space>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { useCrud } from '../../composables/useCrud'
import { useOptions } from '../../composables/useOptions'
import { SalarySchemeAPI, type SalaryScheme, SalaryItemAPI, type SalaryItem } from '../../api/salary'

// 方案下拉使用缓存
const { options: schemes, refresh: refreshSchemes } = useOptions<SalaryScheme>(
  'salary-schemes',
  async () => await SalarySchemeAPI.list()
)

// 统一到 useCrud
const {
  list: items,
  loading: itemLoading,
  dialog: itemDialog,
  form: itemForm,
  filters: itemFilters,
  page,
  size,
  total,
  pageSizes,
  setPage,
  setPageSize,
  search: searchItems,
  openNew: openItemNew,
  openEdit: openItemEdit,
  save: saveItem,
  remove: removeItem
} = useCrud<SalaryItem, { schemeId?: number; itemType?: number; itemCode?: string; name?: string }>(
  SalaryItemAPI,
  {
    pageSize: 10,
    entityName: '薪资项',
    initialForm: { schemeId: undefined, itemCode: '', name: '', itemType: 1, calcFormula: '', isTaxable: 1, isSocialBase: 0, isVisible: 1, precisionScale: 2, sortOrder: 0 }
  }
)

onMounted(async () => { await refreshSchemes(); await searchItems() })

// 批量导入对话框
const importDialog = ref(false)
const importText = ref('')

async function onConfirmImport() {
  try {
    const arr = JSON.parse(importText.value || '[]')
    if (!Array.isArray(arr)) throw new Error('JSON需为数组')
    const ok = await SalaryItemAPI.import(arr)
    if (ok) {
      ElMessage.success('批量导入成功')
      importDialog.value = false
      importText.value = ''
      await searchItems()
    } else {
      ElMessage.error('批量导入失败')
    }
  } catch (e: any) {
    ElMessage.error(e?.message || '格式错误，需为JSON数组')
  }
}

async function onExportItems() {
  try {
    const data = await SalaryItemAPI.export(itemFilters)
    const blob = new Blob([JSON.stringify(data, null, 2)], { type: 'application/json' })
    const url = URL.createObjectURL(blob)
    const a = document.createElement('a')
    a.href = url
    a.download = `salary-items-${new Date().toISOString().slice(0,10)}.json`
    document.body.appendChild(a)
    a.click()
    document.body.removeChild(a)
    URL.revokeObjectURL(url)
    ElMessage.success('导出成功')
  } catch (e: any) {
    ElMessage.error(e?.message || '导出失败')
  }
}
</script>

<style scoped>
</style>