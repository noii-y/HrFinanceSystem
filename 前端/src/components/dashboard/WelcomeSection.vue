<template>
  <el-card shadow="never" class="welcome-card">
    <div class="welcome-content">
      <div class="welcome-text">
        <h2>欢迎回来！</h2>
        <p class="user-info">当前用户：{{ userName }} | {{ greetingTime }}</p>
        <p class="date-info">今日：{{ currentDate }}</p>
      </div>
      <div class="system-status">
        <el-tag type="success" size="large">
          <el-icon><CircleCheckFilled /></el-icon>
          系统运行正常
        </el-tag>
      </div>
    </div>
  </el-card>
</template>

<script setup lang="ts">
import { CircleCheckFilled } from '@element-plus/icons-vue'

defineProps<{ userName: string; greetingTime: string; currentDate: string }>()
</script>

<style lang="scss" scoped>
.welcome-card {
  margin-bottom: 24px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  border: none;

  .welcome-content {
    display: flex;
    justify-content: space-between;
    align-items: center;

    .welcome-text {
      h2 {
        margin: 0 0 8px 0;
        font-size: 24px;
        font-weight: 600;
      }
      .user-info, .date-info {
        margin: 4px 0;
        opacity: 0.9;
        font-size: 14px;
      }
    }

    .system-status {
      text-align: right;

      .el-tag {
        padding: 8px 16px;
        font-size: 14px;

        .el-icon {
          margin-right: 6px;
        }
      }
    }
  }
}
</style>