<template>
  <div class="login-wrapper">
    <el-card class="login-card" shadow="hover">
      <h2>登录</h2>
      <div style="margin-bottom: 12px; color: #606266; font-size: 13px;">默认管理员账号：用户名 admin，密码 admin</div>
      <el-form :model="form" @submit.prevent>
        <el-form-item label="用户名">
          <el-input v-model="form.username" placeholder="请输入用户名" />
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="form.password" type="password" placeholder="请输入密码" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="onLogin">登录</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { reactive } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useAuthStore } from '../../stores/auth'
import { ElMessage } from 'element-plus'

const form = reactive({ username: '', password: '' })
const route = useRoute()
const router = useRouter()
const auth = useAuthStore()

const onLogin = async () => {
  if (!form.username || !form.password) return
  try {
    await auth.login(form.username, form.password)
    ElMessage.success('登录成功')
    const redirect = (route.query.redirect as string) || '/'
    router.replace(redirect)
  } catch (e) {
    ElMessage.error((e as any)?.message || '用户名不存在或者用户名或密码有误，请重试')
  }
}
</script>

<style scoped>
.login-wrapper {
  height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
}
.login-card { width: 360px; }
</style>