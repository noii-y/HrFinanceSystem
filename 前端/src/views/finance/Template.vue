<template>
  <div>
    <el-card>
      <template #header>
        <div style="display:flex; justify-content:space-between; align-items:center;">
          <el-space>
            <el-icon><Edit /></el-icon>
            <span>自动记账规则</span>
            <el-tooltip effect="dark" content="用于为特定业务场景（如薪资发放）预设生成凭证的规则，应用后可自动生成凭证结构与分录，提升效率与一致性。" placement="top">
              <el-icon style="color:#909399"><QuestionFilled /></el-icon>
            </el-tooltip>
          </el-space>
        </div>
      </template>
      <div style="margin-bottom: 12px">
        <el-space wrap>
          <el-input v-model="tplFilters.templateCode" placeholder="模板编码" clearable style="width: 160px" />
          <el-input v-model="tplFilters.name" placeholder="模板名称" clearable style="width: 160px" />
          <el-input v-model="tplFilters.scene" placeholder="场景（如薪资发放）" clearable style="width: 200px" />
          <el-select v-model.number="tplFilters.status" placeholder="状态" clearable style="width: 140px">
            <el-option :value="0" label="停用" />
            <el-option :value="1" label="启用" />
          </el-select>
          <el-button :loading="tplLoading" @click="searchTemplates">查询</el-button>
          <el-button @click="resetTemplates">重置</el-button>
          <el-button type="primary" v-permission="'finance:voucher-template:create'" @click="openTemplateDialog()">新建</el-button>
        </el-space>
      </div>
      <el-table :data="tplList" v-loading="tplLoading" style="width: 100%" :empty-text="'暂无数据'">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="templateCode" label="模板编码" width="160" />
        <el-table-column prop="name" label="名称" width="160" />
        <el-table-column prop="scene" label="场景" width="180" />
        <el-table-column label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="binaryStatusType(row.status)">{{ binaryStatusText(row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="220">
          <template #default="{ row }">
            <el-space>
              <el-button size="small" v-permission="'finance:voucher-template:update'" @click="openTemplateDialog(row)">编辑</el-button>
              <el-popconfirm title="确认删除该模板？" @confirm="removeTemplate(row)">
                <template #reference>
                  <el-button size="small" type="danger" v-permission="'finance:voucher-template:delete'">删除</el-button>
                </template>
              </el-popconfirm>
            </el-space>
          </template>
        </el-table-column>
      </el-table>
      <div style="margin-top: 8px; text-align: right">
        <el-pagination
          v-model:current-page="tplPage.page"
          v-model:page-size="tplPage.size"
          layout="total, prev, pager, next, sizes"
          :page-sizes="[10,20,50]"
          :total="tplTotal"
          @current-change="searchTemplates"
          @size-change="searchTemplates"
        />
      </div>
    </el-card>

    <!-- 模板表单 -->
    <el-dialog v-model="tplDialog.visible" :title="tplDialog.form.id ? '编辑模板' : '新建模板'">
      <el-form :model="tplDialog.form" label-width="100px">
        <el-form-item label="模板编码"><el-input v-model="tplDialog.form.templateCode" /></el-form-item>
        <el-form-item label="名称"><el-input v-model="tplDialog.form.name" /></el-form-item>
        <el-form-item label="场景"><el-input v-model="tplDialog.form.scene" /></el-form-item>
        <el-form-item label="规则JSON"><el-input v-model="tplDialog.form.rulesJson" type="textarea" rows="4" /></el-form-item>
        <el-form-item label="状态">
          <el-select v-model.number="tplDialog.form.status" style="width: 180px">
            <el-option :value="0" label="停用" />
            <el-option :value="1" label="启用" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-space>
          <el-button @click="tplDialog.visible = false">取消</el-button>
          <el-button type="primary" @click="saveTemplate">保存</el-button>
        </el-space>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { Edit, QuestionFilled } from '@element-plus/icons-vue'
import { FinanceVoucherTemplate, FinanceVoucherTemplateAPI, FinanceVoucherTemplateQuery } from '../../api/finance'

function binaryStatusText(s: number) { return s===1?'启用':'停用' }
function binaryStatusType(s: number) { return s===1?'success':'info' }

const tplFilters = reactive<FinanceVoucherTemplateQuery>({})
const tplList = ref<FinanceVoucherTemplate[]>([])
const tplLoading = ref(false)
const tplPage = reactive({ page: 1, size: 10 })
const tplTotal = ref(0)
const tplDialog = reactive<{ visible: boolean; form: FinanceVoucherTemplate }>({ visible: false, form: {} })

async function searchTemplates() {
  tplLoading.value = true
  try {
    const resp = await FinanceVoucherTemplateAPI.search(tplFilters, tplPage.page, tplPage.size)
    tplList.value = resp.records
    tplTotal.value = resp.total
  } catch (e) { ElMessage.error('查询失败') } finally { tplLoading.value = false }
}
function openTemplateDialog(row?: FinanceVoucherTemplate) {
  tplDialog.form = row ? { ...row } : {}
  tplDialog.visible = true
}
async function saveTemplate() {
  try {
    const f = tplDialog.form
    if (f.id) await FinanceVoucherTemplateAPI.update(Number(f.id), f)
    else await FinanceVoucherTemplateAPI.create(f)
    ElMessage.success('保存成功')
    tplDialog.visible = false
    await searchTemplates()
  } catch (e) { ElMessage.error('保存失败') }
}
async function removeTemplate(row: FinanceVoucherTemplate) {
  try { await FinanceVoucherTemplateAPI.remove(Number(row.id)); ElMessage.success('删除成功'); searchTemplates() } catch (e) { ElMessage.error('删除失败') }
}
function resetTemplates() { Object.assign(tplFilters, { templateCode: undefined, name: undefined, scene: undefined, status: undefined }); tplPage.page = 1; searchTemplates() }

onMounted(async () => { await searchTemplates() })
</script>

<style scoped>
</style>