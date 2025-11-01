<template>
  <div class="p-4">
    <el-card shadow="never">
      <template #header>
        <div class="card-header">
          <span>报表模板</span>
        </div>
      </template>

      <el-form :inline="true" :model="filters" class="mb-3">
        <el-form-item label="模板编码">
          <el-input v-model="filters.code" placeholder="编码" clearable />
        </el-form-item>
        <el-form-item label="名称">
          <el-input v-model="filters.name" placeholder="名称" clearable />
        </el-form-item>
        <el-form-item label="类型">
          <el-select v-model="filters.type" placeholder="类型" clearable style="width: 160px">
            <el-option v-for="opt in reportTypeOptions" :key="opt.value" :value="opt.value" :label="opt.label" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="filters.status" placeholder="状态" clearable style="width: 140px">
            <el-option v-for="opt in binaryStatusOptions" :key="opt.value" :value="opt.value" :label="opt.label" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="search">查询</el-button>
          <el-button @click="() => { resetFilters(); setPage(1); search() }">重置</el-button>
        </el-form-item>
        <el-form-item>
          <el-button type="success" v-permission="'report-template:create'" @click="openNew">新建模板</el-button>
        </el-form-item>
        <!-- 报表操作：导出与打印 -->
        <el-form-item>
          <el-button type="warning" @click="onExport">导出</el-button>
          <el-button type="info" @click="onPrint">打印</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="list" stripe style="width: 100%" v-loading="loading" :empty-text="'暂无数据'">
        <el-table-column prop="code" label="编码" width="160" />
        <el-table-column prop="name" label="名称" min-width="180" />
        <el-table-column prop="type" label="类型" width="120" />
        <el-table-column label="状态" width="100">
          <template #default="scope">
            <el-tag :type="binaryStatusType(scope.row.status)">{{ binaryStatusText(scope.row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="创建时间" width="180" />
        <el-table-column prop="updatedAt" label="更新时间" width="180" />
        <el-table-column label="操作" width="220" fixed="right">
          <template #default="scope">
            <el-button size="small" v-permission="'report-template:update'" @click="openEdit(scope.row)">编辑</el-button>
            <el-button size="small" type="danger" v-permission="'report-template:delete'" @click="remove(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="mt-3 flex justify-end">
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

    <el-dialog v-model="dialog" :title="(form as any).id ? '编辑报表模板' : '新建报表模板'" width="600px">
      <el-form :model="form" label-width="96px">
        <el-form-item label="编码">
          <el-input v-model="form.code" placeholder="唯一编码" />
        </el-form-item>
        <el-form-item label="名称">
          <el-input v-model="form.name" placeholder="模板名称" />
        </el-form-item>
        <el-form-item label="类型">
          <el-select v-model="form.type" placeholder="类型">
            <el-option v-for="opt in reportTypeOptions" :key="opt.value" :value="opt.value" :label="opt.label" />
          </el-select>
        </el-form-item>
        <el-form-item label="内容JSON">
          <el-input v-model="form.contentJson" type="textarea" :rows="6" placeholder="模板配置 JSON" />
        </el-form-item>
        <el-form-item label="状态">
          <el-switch v-model="form.status" :active-value="1" :inactive-value="0" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialog=false">取消</el-button>
        <el-button type="primary" @click="save">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { ReportTemplateAPI, type ReportTemplate, type ReportTemplateQuery } from '../../api/report'
import { useCrud } from '../../composables/useCrud'
import { useStaticOptions, binaryStatusOptions, reportTypeOptions } from '../../composables/useOptions'

const { binaryStatusText, binaryStatusType } = useStaticOptions()

const { list, loading, dialog, form, filters, page, size, total, pageSizes, setPage, resetFilters, search, openNew, openEdit, save, remove } = useCrud<ReportTemplate, ReportTemplateQuery>(
  {
    search: (f, p, s) => ReportTemplateAPI.search(f, p, s),
    create: (d) => ReportTemplateAPI.create(d) as any,
    update: (id, d) => ReportTemplateAPI.update(id, d) as any,
    remove: (id) => ReportTemplateAPI.remove(id)
  },
  { entityName: '报表模板' }
)

onMounted(search)

async function onExport() {
  try {
    const data = await ReportTemplateAPI.export(filters)
    const blob = new Blob([JSON.stringify(data, null, 2)], { type: 'application/json' })
    const url = URL.createObjectURL(blob)
    const a = document.createElement('a')
    a.href = url
    a.download = `report-templates-${new Date().toISOString().slice(0,10)}.json`
    document.body.appendChild(a)
    a.click()
    document.body.removeChild(a)
    URL.revokeObjectURL(url)
    ElMessage.success('导出成功')
  } catch (e: any) {
    ElMessage.error(e?.message || '导出失败')
  }
}

async function onPrint() {
  try {
    const ok = await ReportTemplateAPI.print(filters)
    if (ok) {
      ElMessage.success('打印任务已发送')
      // 实际项目可在此渲染预览并调用 window.print()
    } else {
      ElMessage.error('打印失败')
    }
  } catch (e: any) {
    ElMessage.error(e?.message || '打印失败')
  }
}
</script>

<style scoped>
.card-header { display: flex; align-items: center; justify-content: space-between; }
</style>