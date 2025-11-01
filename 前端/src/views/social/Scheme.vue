<template>
  <div>
    <div style="margin-bottom: 12px;">
      <el-space wrap>
        <el-input v-model="schemeFilters.schemeCode" placeholder="方案编码包含" clearable style="width: 160px" />
        <el-input v-model="schemeFilters.name" placeholder="方案名称包含" clearable style="width: 160px" />
        <el-input v-model="schemeFilters.regionCode" placeholder="参保地编码" clearable style="width: 140px" />
        <el-select v-model="schemeFilters.status" placeholder="状态" clearable style="width: 140px">
          <el-option :value="1" label="启用" />
          <el-option :value="0" label="停用" />
        </el-select>
        <el-button :loading="schemeLoading" @click="searchSchemes">查询</el-button>
        <el-button type="primary" v-permission="'social:scheme:create'" @click="openSchemeNew">新建方案</el-button>
      </el-space>
    </div>
    <el-table :data="schemes" v-loading="schemeLoading" style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="schemeCode" label="方案编码" width="140" />
      <el-table-column prop="name" label="方案名称" />
      <el-table-column prop="regionCode" label="参保地编码" width="120" />
      <el-table-column prop="status" label="状态" width="100" />
      <el-table-column label="操作" width="220">
        <template #default="{ row }">
          <el-space>
            <el-button size="small" v-permission="'social:scheme:update'" @click="openSchemeEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" v-permission="'social:scheme:delete'" @click="removeScheme(row)">删除</el-button>
          </el-space>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="schemeDialog" title="社保方案" width="640px">
      <el-form :model="schemeForm" label-width="120px">
        <el-form-item label="方案编码">
          <el-input v-model="schemeForm.schemeCode" />
        </el-form-item>
        <el-form-item label="方案名称">
          <el-input v-model="schemeForm.name" />
        </el-form-item>
        <el-form-item label="参保地编码">
          <el-input v-model="schemeForm.regionCode" />
        </el-form-item>
        <el-form-item label="基数下限">
          <el-input v-model="schemeForm.baseLower" />
        </el-form-item>
        <el-form-item label="基数上限">
          <el-input v-model="schemeForm.baseUpper" />
        </el-form-item>
        <el-form-item label="养老(个人%)">
          <el-input v-model="schemeForm.pensionRateEmp" />
        </el-form-item>
        <el-form-item label="养老(公司%)">
          <el-input v-model="schemeForm.pensionRateCmp" />
        </el-form-item>
        <el-form-item label="医疗(个人%)">
          <el-input v-model="schemeForm.medicalRateEmp" />
        </el-form-item>
        <el-form-item label="医疗(公司%)">
          <el-input v-model="schemeForm.medicalRateCmp" />
        </el-form-item>
        <el-form-item label="失业(个人%)">
          <el-input v-model="schemeForm.unemploymentRateEmp" />
        </el-form-item>
        <el-form-item label="失业(公司%)">
          <el-input v-model="schemeForm.unemploymentRateCmp" />
        </el-form-item>
        <el-form-item label="工伤(公司%)">
          <el-input v-model="schemeForm.injuryRateCmp" />
        </el-form-item>
        <el-form-item label="生育(公司%)">
          <el-input v-model="schemeForm.maternityRateCmp" />
        </el-form-item>
        <el-form-item label="公积金(个人%)">
          <el-input v-model="schemeForm.housingRateEmp" />
        </el-form-item>
        <el-form-item label="公积金(公司%)">
          <el-input v-model="schemeForm.housingRateCmp" />
        </el-form-item>
        <el-form-item label="生效日期">
          <el-date-picker v-model="schemeForm.effectiveDate" type="date" placeholder="选择日期" />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="schemeForm.status" placeholder="选择状态">
            <el-option :value="1" label="启用" />
            <el-option :value="0" label="停用" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-space>
          <el-button @click="schemeDialog=false">取消</el-button>
          <el-button type="primary" @click="saveScheme">保存</el-button>
        </el-space>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted } from 'vue'
import { SocialInsuranceSchemeAPI, type SocialInsuranceScheme } from '../../api/social'
import { useCrud } from '../../composables/useCrud'

type SchemeFilters = Partial<{ schemeCode: string; name: string; regionCode: string; status: number }>
const { list, loading, dialog, form, filters, search, openNew, openEdit, save, remove } =
  useCrud<SocialInsuranceScheme, SchemeFilters>(SocialInsuranceSchemeAPI, {
    entityName: '社保方案',
    initialForm: {}
  })

const schemes = list
const schemeLoading = loading
const schemeDialog = dialog
const schemeForm = form as SocialInsuranceScheme
const schemeFilters = filters as SchemeFilters

const searchSchemes = () => search()
const openSchemeNew = () => openNew()
const openSchemeEdit = (row: SocialInsuranceScheme) => openEdit(row)
const saveScheme = () => save()
const removeScheme = (row: SocialInsuranceScheme) => remove(row)

onMounted(async () => { await searchSchemes() })
</script>

<style scoped>
</style>