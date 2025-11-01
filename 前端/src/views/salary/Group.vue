<template>
  <div>
    <div style="margin-bottom: 12px; display:flex; justify-content: space-between;">
      <el-space>
        <el-select v-model="groupFilters.schemeId" placeholder="关联方案" clearable style="width: 180px">
          <el-option v-for="s in schemes" :key="s.id" :value="s.id" :label="s.name || s.schemeCode" />
        </el-select>
        <el-select v-model="groupFilters.status" placeholder="状态" clearable style="width: 140px">
          <el-option :value="1" label="启用" />
          <el-option :value="0" label="停用" />
        </el-select>
        <el-input v-model="groupFilters.groupCode" placeholder="组编码包含" clearable style="width: 160px" />
        <el-input v-model="groupFilters.name" placeholder="组名称包含" clearable style="width: 160px" />
        <el-button type="primary" v-permission="'salary:group:create'" @click="openGroupNew">新建薪资组</el-button>
        <el-button :loading="groupLoading" @click="searchGroups">查询</el-button>
      </el-space>
    </div>
    <el-table :data="groups" v-loading="groupLoading" style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="groupCode" label="组编码" width="140" />
      <el-table-column prop="name" label="组名称" />
      <el-table-column prop="cycle" label="周期" width="100" />
      <el-table-column prop="status" label="状态" width="100" />
      <el-table-column label="操作" width="220">
        <template #default="{ row }">
          <el-space>
            <el-button size="small" v-permission="'salary:group:update'" @click="openGroupEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" v-permission="'salary:group:delete'" @click="removeGroup(row)">删除</el-button>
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
        @current-change="(p:number)=>{ setPage(p); searchGroups() }"
        @size-change="(s:number)=>{ setPageSize(s); searchGroups() }"
      />
    </div>

    <el-dialog v-model="groupDialog" title="薪资组" width="640px">
      <el-form :model="groupForm" label-width="120px">
        <el-form-item label="组编码">
          <el-input v-model="groupForm.groupCode" placeholder="请输入编码" />
        </el-form-item>
        <el-form-item label="组名称">
          <el-input v-model="groupForm.name" placeholder="请输入名称" />
        </el-form-item>
        <el-form-item label="关联方案">
          <el-select v-model="groupForm.schemeId" placeholder="请选择方案" style="width:100%">
            <el-option v-for="s in schemes" :key="s.id" :value="s.id" :label="s.name || s.schemeCode" />
          </el-select>
        </el-form-item>
        <el-form-item label="适用部门ID">
          <el-input v-model="groupForm.deptId" placeholder="可留空" />
        </el-form-item>
        <el-form-item label="核算周期">
          <el-select v-model="groupForm.cycle" placeholder="请选择周期">
            <el-option :value="1" label="月度" />
            <el-option :value="2" label="季度" />
            <el-option :value="3" label="年度" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="groupForm.status" placeholder="请选择">
            <el-option :value="1" label="启用" />
            <el-option :value="0" label="停用" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-space>
          <el-button @click="groupDialog=false">取消</el-button>
          <el-button type="primary" @click="saveGroup">保存</el-button>
        </el-space>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted } from 'vue'
import { useCrud } from '../../composables/useCrud'
import { useOptions } from '../../composables/useOptions'
import { SalarySchemeAPI, type SalaryScheme, SalaryGroupAPI, type SalaryGroup } from '../../api/salary'

// 方案下拉使用缓存
const { options: schemes, refresh: refreshSchemes } = useOptions<SalaryScheme>(
  'salary-schemes',
  async () => await SalarySchemeAPI.list()
)

// 统一到 useCrud
const {
  list: groups,
  loading: groupLoading,
  dialog: groupDialog,
  form: groupForm,
  filters: groupFilters,
  page,
  size,
  total,
  pageSizes,
  setPage,
  setPageSize,
  search: searchGroups,
  openNew: openGroupNew,
  openEdit: openGroupEdit,
  save: saveGroup,
  remove: removeGroup
} = useCrud<SalaryGroup, { schemeId?: number; status?: number; groupCode?: string; name?: string }>(
  SalaryGroupAPI,
  {
    pageSize: 10,
    entityName: '薪资组',
    initialForm: { groupCode: '', name: '', schemeId: undefined, deptId: undefined, cycle: 1, status: 1 }
  }
)

onMounted(async () => { await refreshSchemes(); await searchGroups() })
</script>

<style scoped>
</style>