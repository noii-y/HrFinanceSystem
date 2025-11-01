<template>
  <div>
    <el-card shadow="never">
      <template #header>
        <div style="display:flex; align-items:center; justify-content:space-between;">
          <el-space>
            <span>{{ headerTitle }}</span>
            <el-tooltip placement="top" :content="headerDesc">
              <el-icon><QuestionFilled /></el-icon>
            </el-tooltip>
          </el-space>
        </div>
      </template>
      <router-view />
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import { QuestionFilled } from '@element-plus/icons-vue'

const route = useRoute()

const headerTitle = computed(() => {
  const last = route.matched[route.matched.length - 1]
  return (last?.meta?.title as string) || '社保与公积金'
})

const headerDesc = computed(() => {
  const p = route.path
  if (p.startsWith('/social/scheme')) return '配置社保方案，定义险种与缴费比例。'
  if (p.startsWith('/social/insurance')) return '维护员工参保记录，支持增减与变更。'
  if (p.startsWith('/social/statement')) return '进行申报与对账，核对缴费明细。'
  return '社保与公积金：方案配置、参保管理与申报对账。'
})
</script>

<style scoped>
</style>