<template>
  <div>
    <div style="margin-bottom: 12px;">
      <el-space wrap>
        <el-input v-model.number="insFilters.employeeId" placeholder="员工ID" clearable style="width: 120px" />
        <el-input v-model.number="insFilters.companyId" placeholder="公司ID" clearable style="width: 120px" />
        <el-select v-model.number="insFilters.schemeId" placeholder="方案" clearable style="width: 180px">
          <el-option v-for="s in schemes" :key="s.id" :value="s.id" :label="`${s.schemeCode} - ${s.name}`" />
        </el-select>
        <el-select v-model.number="insFilters.status" placeholder="参保状态" clearable style="width: 140px">
          <el-option :value="1" label="在保" />
          <el-option :value="0" label="停保" />
          <el-option :value="2" label="暂停" />
        </el-select>
        <el-input v-model="insFilters.startMonth" placeholder="开始月 YYYY-MM" clearable style="width: 160px" />
        <el-input v-model="insFilters.endMonth" placeholder="结束月 YYYY-MM" clearable style="width: 160px" />
        <el-button :loading="insLoading" @click="searchIns">查询</el-button>
        <el-button v-permission="'social:employee:create'" type="primary" @click="openInsNew">新增参保</el-button>
        <el-button v-permission="'social:employee:update'" type="warning" @click="openInsChange">参保变更</el-button>
        <el-button v-permission="'social:employee:create'" @click="openInsImport">导入</el-button>
      </el-space>
    </div>
    <el-table :data="insList" v-loading="insLoading" style="width: 100%" @selection-change="onInsSelectionChange">
      <el-table-column type="selection" width="50" />
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="employeeId" label="员工ID" width="120" />
      <el-table-column prop="schemeId" label="方案ID" width="120" />
      <el-table-column prop="baseAmount" label="参保基数" width="160" />
      <el-table-column prop="status" label="状态" width="100" />
      <el-table-column label="操作" width="220">
        <template #default="{ row }">
          <el-space>
            <el-button size="small" v-permission="'social:employee:update'" @click="openInsEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" v-permission="'social:employee:delete'" @click="removeIns(row)">删除</el-button>
          </el-space>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="insDialog" title="员工参保" width="640px">
      <el-form :model="insForm" label-width="120px">
        <el-form-item label="员工ID">
          <el-input v-model.number="insForm.employeeId" />
        </el-form-item>
        <el-form-item label="公司ID">
          <el-input v-model.number="insForm.companyId" />
        </el-form-item>
        <el-form-item label="参保方案">
          <el-select v-model.number="insForm.schemeId" placeholder="选择方案">
            <el-option v-for="s in schemes" :key="s.id" :value="s.id" :label="`${s.schemeCode} - ${s.name}`" />
          </el-select>
        </el-form-item>
        <el-form-item label="开始月份">
          <el-input v-model="insForm.startMonth" placeholder="YYYY-MM" />
        </el-form-item>
        <el-form-item label="结束月份">
          <el-input v-model="insForm.endMonth" placeholder="YYYY-MM" />
        </el-form-item>
        <el-form-item label="参保基数">
          <el-input v-model="insForm.baseAmount" />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="insForm.status" placeholder="选择状态">
            <el-option :value="1" label="在保" />
            <el-option :value="0" label="停保" />
            <el-option :value="2" label="暂停" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-space>
          <el-button @click="insDialog=false">取消</el-button>
          <el-button type="primary" @click="saveIns">保存</el-button>
        </el-space>
      </template>
    </el-dialog>

    <!-- 参保变更对话框 -->
    <el-dialog v-model="insChangeDialog" title="参保变更（批量）" width="520px">
      <div style="margin-bottom: 8px; color: #666;">对已选择的参保记录进行批量变更；不填写的字段将保持不变。</div>
      <el-form :model="insChangeForm" label-width="120px">
        <el-form-item label="参保方案">
          <el-select v-model.number="insChangeForm.schemeId" placeholder="可选">
            <el-option v-for="s in schemes" :key="s.id" :value="s.id" :label="`${s.schemeCode} - ${s.name}`" />
          </el-select>
        </el-form-item>
        <el-form-item label="参保基数">
          <el-input v-model="insChangeForm.baseAmount" placeholder="如 5000" />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model.number="insChangeForm.status" placeholder="可选">
            <el-option :value="1" label="在保" />
            <el-option :value="0" label="停保" />
            <el-option :value="2" label="暂停" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-space>
          <el-button @click="insChangeDialog=false">取消</el-button>
          <el-button type="primary" @click="confirmInsChange">确定变更</el-button>
        </el-space>
      </template>
    </el-dialog>

    <!-- 导入对话框 -->
    <el-dialog v-model="insImportDialog" title="导入参保记录（批量）" width="720px">
      <div style="margin-bottom: 8px; color: #666;">粘贴 JSON 数组，每个元素为参保记录对象。</div>
      <pre style="background:#f7f7f7; padding:8px; font-size:12px; border:1px solid #eee;">[
  { "employeeId": 1001, "companyId": 1, "schemeId": 10, "startMonth": "2024-01", "endMonth": "2024-12", "baseAmount": "5000", "status": 1 },
  { "employeeId": 1002, "companyId": 1, "schemeId": 10, "startMonth": "2024-03", "endMonth": "2024-12", "baseAmount": "6000", "status": 1 }
]</pre>
      <el-input type="textarea" v-model="insImportText" :rows="10" placeholder="粘贴 JSON 数组" />
      <template #footer>
        <el-space>
          <el-button @click="insImportDialog=false">取消</el-button>
          <el-button type="primary" @click="confirmInsImport">确认导入</el-button>
        </el-space>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { SocialInsuranceSchemeAPI, type SocialInsuranceScheme, SocialEmployeeInsuranceAPI, type SocialEmployeeInsurance } from '../../api/social'
import { useCrud } from '../../composables/useCrud'
import { useOptions } from '../../composables/useOptions'
import { ElMessage } from 'element-plus'

type InsFilters = Partial<{ employeeId: number; companyId: number; schemeId: number; status: number; startMonth: string; endMonth: string }>
const { list, loading, dialog, form, filters, search, openNew, openEdit, save, remove } =
  useCrud<SocialEmployeeInsurance, InsFilters>(SocialEmployeeInsuranceAPI, { entityName: '参保记录', initialForm: {} })

const { options: schemes, refresh: refreshSchemes } = useOptions<SocialInsuranceScheme>('social:schemes', async () => {
  const resp = await SocialInsuranceSchemeAPI.search({}, 1, 100)
  return resp.records
})
const insList = list
const insLoading = loading
const insDialog = dialog
const insForm = form as SocialEmployeeInsurance
const insFilters = filters as InsFilters

// 选择与批量操作
const selectedIns = ref<SocialEmployeeInsurance[]>([])
const onInsSelectionChange = (rows: SocialEmployeeInsurance[]) => { selectedIns.value = rows }

// 参保变更
const insChangeDialog = ref(false)
const insChangeForm = ref<Partial<{ schemeId: number; baseAmount: string; status: number }>>({})
const openInsChange = () => {
  if (!selectedIns.value.length) {
    ElMessage.warning('请先在表格中选择要变更的参保记录')
    return
  }
  insChangeDialog.value = true
}
const confirmInsChange = async () => {
  const ids = selectedIns.value.map(i => i.id!).filter(Boolean)
  if (!ids.length) { ElMessage.error('未获取到选中记录ID'); return }
  const ok = await SocialEmployeeInsuranceAPI.change(ids, { ...insChangeForm.value })
  if (ok) {
    ElMessage.success('参保记录批量变更成功')
    insChangeDialog.value = false
    insChangeForm.value = {}
    await searchIns()
  } else {
    ElMessage.error('变更失败')
  }
}

// 导入
const insImportDialog = ref(false)
const insImportText = ref('')
const openInsImport = () => { insImportDialog.value = true }
const confirmInsImport = async () => {
  try {
    const items = JSON.parse(insImportText.value || '[]') as SocialEmployeeInsurance[]
    if (!Array.isArray(items) || !items.length) {
      ElMessage.warning('请粘贴有效的参保记录数组')
      return
    }
    const ok = await SocialEmployeeInsuranceAPI.import(items)
    if (ok) {
      ElMessage.success('导入成功')
      insImportDialog.value = false
      insImportText.value = ''
      await searchIns()
    } else {
      ElMessage.error('导入失败')
    }
  } catch (e) {
    ElMessage.error('JSON 解析失败，请检查格式')
  }
}

const searchIns = () => search()
const openInsNew = () => openNew()
const openInsEdit = (row: SocialEmployeeInsurance) => openEdit(row)
const saveIns = () => save()
const removeIns = (row: SocialEmployeeInsurance) => remove(row)

onMounted(async () => {
  await refreshSchemes()
  await searchIns()
})
</script>

<style scoped>
</style>