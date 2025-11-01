<template>
  <div class="dashboard">
    <WelcomeSection
      user-name="管理员"
      :greeting-time="greetingTime"
      :current-date="currentDate"
    />

    <DataOverview :kpi-data="kpiData" :loading="loadingOverview" />

    <RecentActions :recent-actions="recentActions" :loading="loadingActions" />

    <QuickNav :modules="modules" />
  </div>
</template>

<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import WelcomeSection from '../../components/dashboard/WelcomeSection.vue'
import DataOverview from '../../components/dashboard/DataOverview.vue'
import RecentActions from '../../components/dashboard/RecentActions.vue'
import QuickNav from '../../components/dashboard/QuickNav.vue'
import { kpiData as demoKpi, recentActions as demoActions } from '@mock/dashboard'
import { fetchKpiData, fetchRecentActions, fetchNavModules } from '@/api/dashboard'

// 当前时间信息
const currentDate = computed(() => {
  return new Date().toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: 'long',
    day: 'numeric',
    weekday: 'long'
  })
})

const greetingTime = computed(() => {
  const hour = new Date().getHours()
  if (hour >= 6 && hour < 12) return '早上好'
  if (hour >= 12 && hour < 19) return '下午好'
  return '晚上好'
})

// 加载与数据状态
const loadingOverview = ref(true)
const loadingActions = ref(true)
const kpiData = ref(demoKpi)
const recentActions = ref(demoActions)
const modules = ref([] as Awaited<ReturnType<typeof fetchNavModules>>)

onMounted(async () => {
  // 并行拉取，失败时自动使用 demo 回退
  const [kpis, actions, navs] = await Promise.all([
    fetchKpiData(),
    fetchRecentActions(),
    fetchNavModules()
  ])
  kpiData.value = kpis
  recentActions.value = actions
  modules.value = navs
  loadingOverview.value = false
  loadingActions.value = false
})
</script>

<style lang="scss" scoped>
.dashboard {
  padding: 20px;
}
</style>