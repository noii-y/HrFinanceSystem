<template>
  <div>
    <el-card>
      <template #header>
        <div style="display:flex; justify-content:space-between; align-items:center;">
          <el-space>
            <el-icon><DataLine /></el-icon>
            <span>费用分摊</span>
            <el-tooltip effect="dark" content="费用分摊用于将某项费用按规则分配到不同对象（部门、项目等）。通过分摊方法与规则配置分摊逻辑，并可启停方案。" placement="top">
              <el-icon style="color:#909399"><QuestionFilled /></el-icon>
            </el-tooltip>
          </el-space>
        </div>
      </template>
      <div style="margin-bottom: 12px">
        <el-space wrap>
          <el-input v-model="filters.allocationCode" placeholder="方案编码" clearable style="width: 160px" />
          <el-input v-model="filters.name" placeholder="方案名称" clearable style="width: 160px" />
          <el-select v-model.number="filters.method" placeholder="分摊方法" clearable style="width: 160px">
            <el-option v-for="opt in allocationMethodOptions" :key="opt.value" :value="opt.value" :label="opt.label" />
          </el-select>
          <el-select v-model.number="filters.status" placeholder="状态" clearable style="width: 140px">
            <el-option v-for="opt in binaryStatusOptions" :key="opt.value" :value="opt.value" :label="opt.label" />
          </el-select>
          <el-button :loading="loading" @click="search">查询</el-button>
          <el-button @click="() => { resetFilters(); setPage(1); search() }">重置</el-button>
          <el-button type="primary" v-permission="'finance:allocation:create'" @click="openNew">新建</el-button>
        </el-space>
      </div>
      <el-table :data="list" v-loading="loading" style="width: 100%" :empty-text="'暂无数据'">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="allocationCode" label="方案编码" width="160" />
        <el-table-column prop="name" label="名称" width="160" />
        <el-table-column prop="method" label="方法" width="120" />
        <el-table-column label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="binaryStatusType(row.status)">{{ binaryStatusText(row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="220">
          <template #default="{ row }">
            <el-space>
              <el-button size="small" v-permission="'finance:allocation:update'" @click="openEdit(row)">编辑</el-button>
              <el-popconfirm title="确认删除该方案？" @confirm="remove(row)">
                <template #reference>
                  <el-button size="small" type="danger" v-permission="'finance:allocation:delete'">删除</el-button>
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

    <!-- 分摊表单 -->
    <el-dialog v-model="dialog" :title="(form as any).id ? '编辑分摊方案' : '新建分摊方案'">
      <el-form :model="form" label-width="100px">
        <el-form-item label="方案编码"><el-input v-model="form.allocationCode" /></el-form-item>
        <el-form-item label="名称"><el-input v-model="form.name" /></el-form-item>
        <el-form-item label="分摊方法">
          <el-select v-model.number="form.method" style="width: 180px">
            <el-option v-for="opt in allocationMethodOptions" :key="opt.value" :value="opt.value" :label="opt.label" />
          </el-select>
        </el-form-item>
        <el-form-item label="规则JSON"><el-input v-model="form.rulesJson" type="textarea" rows="4" /></el-form-item>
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
import { DataLine, QuestionFilled } from '@element-plus/icons-vue'
import { FinanceCostAllocation, FinanceCostAllocationAPI, FinanceCostAllocationQuery } from '../../api/finance'
import { useCrud } from '../../composables/useCrud'
import { useStaticOptions, binaryStatusOptions, allocationMethodOptions } from '../../composables/useOptions'

const { binaryStatusText, binaryStatusType } = useStaticOptions()

const { list, loading, dialog, form, filters, page, size, total, pageSizes, setPage, resetFilters, search, openNew, openEdit, save, remove } = useCrud<FinanceCostAllocation, FinanceCostAllocationQuery>(
  {
    search: (f, p, s) => FinanceCostAllocationAPI.search(f, p, s),
    create: (d) => FinanceCostAllocationAPI.create(d) as any,
    update: (id, d) => FinanceCostAllocationAPI.update(id, d) as any,
    remove: (id) => FinanceCostAllocationAPI.remove(id)
  },
  { entityName: '分摊方案' }
)

onMounted(async () => { await search() })
</script>

<style scoped>
</style>