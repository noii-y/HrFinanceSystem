<template>
  <div class="quick-nav">
    <h3>快捷导航</h3>
    <el-row :gutter="20">
      <el-col :span="6" v-for="module in modules" :key="module.path">
        <el-card shadow="hover" class="nav-card" @click="navigateTo(module.path)">
          <div class="nav-content">
            <div class="nav-icon">
              <el-icon :size="32" :color="module.color">
                <component :is="module.icon" />
              </el-icon>
            </div>
            <div class="nav-info">
              <h4>{{ module.title }}</h4>
              <p>{{ module.description }}</p>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'
import type { NavModule } from '../../views/dashboard/demo'

defineProps<{ modules: NavModule[] }>()

const router = useRouter()
const navigateTo = (path: string) => {
  router.push(path)
}
</script>

<style lang="scss" scoped>
.quick-nav {
  h3 {
    margin: 0 0 16px 0;
    color: var(--el-text-color-primary);
    font-size: 18px;
    font-weight: 600;
  }

  .nav-card {
    cursor: pointer;
    transition: all 0.3s ease;
    height: 120px;
    border: 1px solid var(--el-border-color-light);

    &:hover {
      transform: translateY(-2px);
      box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
    }

    .nav-content {
      display: flex;
      align-items: center;
      height: 100%;
      padding: 8px 0;

      .nav-icon {
        margin-right: 16px;
        flex-shrink: 0;
      }

      .nav-info {
        flex: 1;

        h4 {
          margin: 0 0 4px 0;
          color: var(--el-text-color-primary);
          font-size: 16px;
          font-weight: 600;
        }

        p {
          margin: 0;
          color: var(--el-text-color-secondary);
          font-size: 14px;
        }
      }
    }
  }
}
</style>