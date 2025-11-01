<template>
  <div>
    <div style="margin-bottom: 12px; display:flex; justify-content: space-between;">
      <el-space>
<el-button type="primary" v-permission="'organization:company:create'" @click="openCompanyNew">新建公司</el-button>
        <el-button :loading="companyLoading" @click="loadCompanies">刷新</el-button>
        <!-- 组织关键操作 -->
        <el-button type="success" @click="openDeptNew">新建部门</el-button>
        <el-button type="warning" @click="openBatchAdjust">批量调整</el-button>
      </el-space>
    </div>
    <el-table :data="companies" v-loading="companyLoading" style="width: 100%" @selection-change="onSelectionChange">
      <el-table-column type="selection" width="52" />
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="公司名称" />
      <el-table-column prop="shortName" label="简称" />
      <el-table-column prop="status" label="状态" width="100" />
      <el-table-column label="操作" width="220">
        <template #default="{ row }">
          <el-space>
<el-button size="small" v-permission="'organization:company:update'" @click="openCompanyEdit(row)">编辑</el-button>
<el-button size="small" type="danger" v-permission="'organization:company:delete'" @click="removeCompany(row)">删除</el-button>
          </el-space>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="companyDialog" title="公司信息" width="520px">
      <el-form :model="companyForm" label-width="96px">
        <el-form-item label="公司名称">
          <el-input v-model="companyForm.name" placeholder="请输入公司名称" />
        </el-form-item>
        <el-form-item label="简称">
          <el-input v-model="companyForm.shortName" placeholder="请输入简称" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="companyForm.remark" type="textarea" placeholder="备注" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-space>
          <el-button @click="companyDialog=false">取消</el-button>
          <el-button type="primary" @click="saveCompany">保存</el-button>
        </el-space>
      </template>
    </el-dialog>
    <!-- 新建部门对话框 -->
    <el-dialog v-model="deptDialog" title="新建部门" width="520px">
      <el-form :model="deptForm" label-width="96px">
        <el-form-item label="所属公司ID">
          <el-input v-model.number="deptForm.companyId" placeholder="公司ID" />
        </el-form-item>
        <el-form-item label="部门编码">
          <el-input v-model="deptForm.deptCode" placeholder="请输入编码" />
        </el-form-item>
        <el-form-item label="部门名称">
          <el-input v-model="deptForm.name" placeholder="请输入名称" />
        </el-form-item>
        <el-form-item label="上级部门ID">
          <el-input v-model.number="deptForm.parentId" placeholder="上级部门ID（可选）" />
        </el-form-item>
        <el-form-item label="状态">
          <el-switch v-model="deptForm.status" :active-value="1" :inactive-value="0" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-space>
          <el-button @click="deptDialog=false">取消</el-button>
          <el-button type="primary" @click="saveDept">创建</el-button>
        </el-space>
      </template>
    </el-dialog>

    <!-- 批量调整对话框 -->
    <el-dialog v-model="batchDialog" title="批量调整公司状态" width="420px">
      <div>
        <p>已选择公司数量：{{ selectedIds.length }}</p>
        <el-radio-group v-model="newStatus">
          <el-radio :label="1">启用</el-radio>
          <el-radio :label="0">停用</el-radio>
        </el-radio-group>
      </div>
      <template #footer>
        <el-space>
          <el-button @click="batchDialog=false">取消</el-button>
          <el-button type="primary" @click="confirmBatchAdjust">确认调整</el-button>
        </el-space>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { OrgCompanyAPI, type OrgCompany, OrgDepartmentAPI, type OrgDepartment } from '../../api/organization'
import { useCrud } from '../../composables/useCrud'

type CompanyFilters = Partial<Record<string, never>>
const { list, loading, dialog, form, search, openNew, openEdit, save, remove } =
  useCrud<OrgCompany, CompanyFilters>({
    // 适配 useCrud 的搜索接口（原接口为 list，无筛选与分页）
    async search() {
      const records = await OrgCompanyAPI.list()
      return { records }
    },
    create: (data) => OrgCompanyAPI.create(data),
    update: (id, data) => OrgCompanyAPI.update(id, data),
    remove: (id) => OrgCompanyAPI.remove(id)
  }, { entityName: '公司', initialForm: { name: '', shortName: '', remark: '' } })

const companies = list
const companyLoading = loading
const companyDialog = dialog
const companyForm = form as OrgCompany

const loadCompanies = () => search()
const openCompanyNew = () => openNew()
const openCompanyEdit = (row: OrgCompany) => openEdit(row)
const saveCompany = () => save()
const removeCompany = (row: OrgCompany) => remove(row)

onMounted(() => { loadCompanies() })

// 新建部门对话框
const deptDialog = ref(false)
const deptForm = ref<OrgDepartment>({ companyId: undefined, deptCode: '', name: '', parentId: undefined, status: 1 })
function openDeptNew() { deptDialog.value = true }
async function saveDept() {
  const ok = await OrgDepartmentAPI.create(deptForm.value)
  if (ok) {
    ElMessage.success('部门创建成功')
    deptDialog.value = false
    deptForm.value = { companyId: undefined, deptCode: '', name: '', parentId: undefined, status: 1 }
  } else {
    ElMessage.error('部门创建失败')
  }
}

// 批量调整对话框
const batchDialog = ref(false)
const selectedIds = ref<number[]>([])
const newStatus = ref<number>(1)
function onSelectionChange(rows: OrgCompany[]) { selectedIds.value = rows.map(r => Number(r.id)) }
function openBatchAdjust() { batchDialog.value = true }
async function confirmBatchAdjust() {
  if (!selectedIds.value.length) { ElMessage.warning('请至少选择一家公司'); return }
  const ok = await OrgCompanyAPI.batchAdjustStatus(selectedIds.value, newStatus.value)
  if (ok) {
    ElMessage.success('批量调整成功')
    batchDialog.value = false
    await loadCompanies()
  } else {
    ElMessage.error('批量调整失败')
  }
}
</script>

<style scoped>
</style>