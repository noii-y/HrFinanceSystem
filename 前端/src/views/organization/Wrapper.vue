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
  return (last?.meta?.title as string) || '组织中心'
})

const headerDesc = computed(() => {
  const p = route.path
  if (p.startsWith('/organization/company')) return '维护公司与部门信息，组织架构管理。'
  if (p.startsWith('/organization/employee')) return '管理员工档案，支持查询与维护。'
  if (p.startsWith('/organization/contract')) return '维护劳动合同，跟踪签订与状态。'
  return '组织中心：公司、员工与合同管理。'
})
</script>

<style scoped>
</style>