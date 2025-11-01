<template>
  <div class="data-overview">
    <h3>数据概览</h3>
    <el-row :gutter="20">
      <template v-if="!loading">
        <el-col :span="6" v-for="kpi in kpiData" :key="kpi.key">
          <el-card shadow="never" class="kpi-card" :body-style="{ padding: '12px' }">
            <div class="kpi-content">
              <div class="kpi-icon">
                <el-icon :size="26" :color="kpi.color">
                  <component :is="kpi.icon" />
                </el-icon>
              </div>
              <div class="kpi-info">
                <div class="kpi-value">{{ kpi.value }}</div>
                <div class="kpi-label" :title="kpi.label">{{ kpi.label }}</div>
              </div>
            </div>
          </el-card>
        </el-col>
      </template>
      <template v-else>
        <el-col :span="6" v-for="i in 4" :key="i">
          <el-card shadow="never" class="kpi-card" :body-style="{ padding: '12px' }">
            <el-skeleton animated :loading="true">
              <template #template>
                <div class="kpi-content">
                  <div class="kpi-icon">
                    <el-skeleton-item variant="circle" style="width:24px;height:24px" />
                  </div>
                  <div class="kpi-info" style="width:100%">
                    <el-skeleton-item variant="text" style="width:70%;height:20px" />
                    <el-skeleton-item variant="text" style="width:50%;height:16px" />
                  </div>
                </div>
              </template>
            </el-skeleton>
          </el-card>
        </el-col>
      </template>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import type { KpiItem } from '../../views/dashboard/demo'

defineProps<{ kpiData: KpiItem[]; loading?: boolean }>()
</script>

<style lang="scss" scoped>
.data-overview {
  margin-bottom: 24px;

  h3 {
    margin: 0 0 16px 0;
    color: var(--el-text-color-primary);
    font-size: 18px;
    font-weight: 600;
  }

  .kpi-card {
    border: 1px solid var(--el-border-color-light);
    transition: all 0.3s ease;
    height: 110px; /* 统一卡片高度 */
    display: flex;
    align-items: center;

    &:hover {
      box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
    }

    .kpi-content {
      display: flex;
      align-items: center;
      height: 100%;
      padding: 4px 0;

      .kpi-icon {
        margin-right: 12px;
        flex-shrink: 0;
      }

      .kpi-info {
        flex: 1;

        .kpi-value {
          font-size: 22px;
          font-weight: 600;
          color: var(--el-text-color-primary);
          margin-bottom: 6px;
          line-height: 1.2;
          overflow-wrap: anywhere; /* 避免数值被截断 */
        }

        .kpi-label {
          font-size: 14px;
          color: var(--el-text-color-secondary);
          white-space: nowrap;
          overflow: hidden;
          text-overflow: ellipsis; /* 保持统一高度，过长时截断并显示完整提示 */
        }
      }
    }
  }
}
</style>