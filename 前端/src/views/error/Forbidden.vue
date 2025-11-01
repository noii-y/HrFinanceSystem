<template>
  <div class="forbidden-wrapper">
    <el-result icon="warning" title="无权限访问" sub-title="请联系管理员为你开通相应权限">
      <template #extra>
        <el-button type="primary" @click="goHome">返回首页</el-button>
      </template>
    </el-result>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'
const router = useRouter()
const goHome = () => router.push('/dashboard')
</script>

<style scoped>
.forbidden-wrapper { padding: 48px; }
</style>