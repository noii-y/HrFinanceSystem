<template>
  <div>
    <div style="margin-bottom: 12px; display:flex; justify-content: space-between;">
      <el-space>
        <el-button type="primary" v-permission="'organization:employee:create'" @click="openEmployeeNew">新建员工</el-button>
        <el-button :loading="employeeLoading" @click="loadEmployees">刷新</el-button>
      </el-space>
    </div>
    <el-table :data="employees" v-loading="employeeLoading" style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="employeeNo" label="员工编号" width="140" />
      <el-table-column prop="name" label="姓名" />
      <el-table-column prop="mobile" label="手机号" />
      <el-table-column prop="status" label="状态" width="100" />
      <el-table-column label="操作" width="220">
        <template #default="{ row }">
          <el-space>
            <el-button size="small" v-permission="'organization:employee:update'" @click="openEmployeeEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" v-permission="'organization:employee:delete'" @click="removeEmployee(row)">删除</el-button>
          </el-space>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="employeeDialog" title="员工信息" width="520px">
      <el-form :model="employeeForm" label-width="96px">
        <el-form-item label="员工编号">
          <el-input v-model="employeeForm.employeeNo" placeholder="请输入员工编号" />
        </el-form-item>
        <el-form-item label="姓名">
          <el-input v-model="employeeForm.name" placeholder="请输入姓名" />
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="employeeForm.mobile" placeholder="请输入手机号" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-space>
          <el-button @click="employeeDialog=false">取消</el-button>
          <el-button type="primary" @click="saveEmployee">保存</el-button>
        </el-space>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted } from 'vue'
import { OrgEmployeeAPI, type OrgEmployee } from '../../api/organization'
import { useCrud } from '../../composables/useCrud'

type EmployeeFilters = Partial<Record<string, never>>
const { list, loading, dialog, form, search, openNew, openEdit, save, remove } =
  useCrud<OrgEmployee, EmployeeFilters>({
    async search() { const records = await OrgEmployeeAPI.list(); return { records } },
    create: (data) => OrgEmployeeAPI.create(data),
    update: (id, data) => OrgEmployeeAPI.update(id, data),
    remove: (id) => OrgEmployeeAPI.remove(id)
  }, { entityName: '员工', initialForm: { employeeNo: '', name: '', mobile: '' } })

const employees = list
const employeeLoading = loading
const employeeDialog = dialog
const employeeForm = form as OrgEmployee

const loadEmployees = () => search()
const openEmployeeNew = () => openNew()
const openEmployeeEdit = (row: OrgEmployee) => openEdit(row)
const saveEmployee = () => save()
const removeEmployee = (row: OrgEmployee) => remove(row)

onMounted(() => { loadEmployees() })
</script>

<style scoped>
</style>