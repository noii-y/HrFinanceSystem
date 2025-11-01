<template>
  <div class="recent-actions">
    <h3>最近操作</h3>
    <el-card shadow="never">
      <template v-if="!loading">
        <el-timeline>
          <el-timeline-item
            v-for="action in recentActions"
            :key="action.id"
            :timestamp="action.time"
            :color="getColor(action)"
          >
            <div class="action-content">
              <span class="action-title">{{ action.title }}</span>
              <span class="action-desc">{{ action.description }}</span>
            </div>
          </el-timeline-item>
        </el-timeline>
      </template>
      <template v-else>
        <el-skeleton animated :loading="true">
          <template #template>
            <div style="padding: 8px 0">
              <el-skeleton-item variant="text" style="width:30%" />
              <el-skeleton-item variant="text" style="width:60%" />
            </div>
            <div style="padding: 8px 0">
              <el-skeleton-item variant="text" style="width:40%" />
              <el-skeleton-item variant="text" style="width:50%" />
            </div>
            <div style="padding: 8px 0">
              <el-skeleton-item variant="text" style="width:35%" />
              <el-skeleton-item variant="text" style="width:55%" />
            </div>
          </template>
        </el-skeleton>
      </template>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import type { RecentAction } from '../../views/dashboard/demo'
import { getActionColor } from '../../utils/dashboard'

defineProps<{ recentActions: RecentAction[]; loading?: boolean }>()
const getColor = (a: RecentAction) => getActionColor({ type: a.type, color: a.color })
</script>

<style lang="scss" scoped>
.recent-actions {
  margin-bottom: 24px;

  h3 {
    margin: 0 0 16px 0;
    color: var(--el-text-color-primary);
    font-size: 18px;
    font-weight: 600;
  }

  .action-content {
    display: flex;
    flex-direction: column;

    .action-title {
      font-weight: 600;
      color: var(--el-text-color-primary);
      margin-bottom: 4px;
    }

    .action-desc {
      font-size: 14px;
      color: var(--el-text-color-secondary);
    }
  }
}
</style>