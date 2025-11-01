<template>
  <div>
    <div style="margin-bottom: 12px; display:flex; justify-content: space-between;">
      <el-space>
<el-button type="primary" v-permission="'organization:contract:create'" @click="openContractNew">新建合同</el-button>
        <el-button :loading="contractLoading" @click="loadContracts">刷新</el-button>
      </el-space>
    </div>
    <el-table :data="contracts" v-loading="contractLoading" style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="contractNo" label="合同编号" />
      <el-table-column prop="status" label="状态" width="100" />
      <el-table-column label="操作" width="220">
        <template #default="{ row }">
          <el-space>
<el-button size="small" v-permission="'organization:contract:update'" @click="openContractEdit(row)">编辑</el-button>
<el-button size="small" type="danger" v-permission="'organization:contract:delete'" @click="removeContract(row)">删除</el-button>
          </el-space>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="contractDialog" title="合同信息" width="520px">
      <el-form :model="contractForm" label-width="96px">
        <el-form-item label="合同编号">
          <el-input v-model="contractForm.contractNo" placeholder="请输入合同编号" />
        </el-form-item>
        <el-form-item label="开始日期">
          <el-input v-model="contractForm.startDate" placeholder="YYYY-MM-DD" />
        </el-form-item>
        <el-form-item label="结束日期">
          <el-input v-model="contractForm.endDate" placeholder="YYYY-MM-DD" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-space>
          <el-button @click="contractDialog=false">取消</el-button>
          <el-button type="primary" @click="saveContract">保存</el-button>
        </el-space>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted } from 'vue'
import { OrgContractAPI, type OrgContract } from '../../api/organization'
import { useCrud } from '../../composables/useCrud'

type ContractFilters = Partial<Record<string, never>>
const { list, loading, dialog, form, search, openNew, openEdit, save, remove } =
  useCrud<OrgContract, ContractFilters>({
    async search() { const records = await OrgContractAPI.list(); return { records } },
    create: (data) => OrgContractAPI.create(data),
    update: (id, data) => OrgContractAPI.update(id, data),
    remove: (id) => OrgContractAPI.remove(id)
  }, { entityName: '合同', initialForm: { contractNo: '', startDate: '', endDate: '' } })

const contracts = list
const contractLoading = loading
const contractDialog = dialog
const contractForm = form as OrgContract

const loadContracts = () => search()
const openContractNew = () => openNew()
const openContractEdit = (row: OrgContract) => openEdit(row)
const saveContract = () => save()
const removeContract = (row: OrgContract) => remove(row)

onMounted(() => { loadContracts() })
</script>

<style scoped>
</style>