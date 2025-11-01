<template>
  <el-container class="layout">
    <el-aside class="aside">
      <el-menu router :default-active="activePath">
        <template v-for="item in menuTree" :key="item.path">
          <el-sub-menu v-if="item.children && item.children.length" :index="item.path">
            <template #title>
              <el-icon><component :is="item.iconComponent" /></el-icon>
              <span>{{ item.title }}</span>
            </template>
            <el-menu-item v-for="child in item.children" :key="child.path" :index="child.path">
              <el-icon><component :is="child.iconComponent" /></el-icon>
              <span style="margin-left: 6px">{{ child.title }}</span>
            </el-menu-item>
          </el-sub-menu>
          <el-menu-item v-else :index="item.path">
            <el-icon><component :is="item.iconComponent" /></el-icon>
            <span>{{ item.title }}</span>
          </el-menu-item>
        </template>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header class="header">
        <el-breadcrumb separator="/">
          <el-breadcrumb-item v-for="m in breadcrumbs" :key="m.path">{{ m.meta.title }}</el-breadcrumb-item>
        </el-breadcrumb>
        <div style="flex:1" />
        <el-space>
          <el-switch v-model="ui.isDark" active-text="暗色" inactive-text="明亮" />
        </el-space>
      </el-header>
      <el-main class="main">
        <router-view />
      </el-main>
      <el-footer class="footer"></el-footer>
    </el-container>
  </el-container>
  
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import router from '../router'
import { usePermissionStore } from '../stores/permission'
import { useUiStore } from '../stores/ui'
import { HomeFilled, Coin, Wallet, UserFilled, OfficeBuilding, PieChart, Document, List, Edit, Collection, DataLine } from '@element-plus/icons-vue'

const route = useRoute()
const permission = usePermissionStore()

const activePath = computed(() => route.path || '/dashboard')

const menuTree = computed(() => {
  const items = [
    { path: '/dashboard', title: '主页', iconComponent: HomeFilled },
    {
      path: '/finance', title: '财务', iconComponent: Coin, permission: 'finance:view',
      children: [
        { path: '/finance/voucher', title: '记账凭证', iconComponent: Document },
        { path: '/finance/entry', title: '记账分录', iconComponent: List },
        { path: '/finance/template', title: '自动记账规则', iconComponent: Edit },
        { path: '/finance/account', title: '科目管理', iconComponent: Collection },
        { path: '/finance/allocation', title: '成本分摊', iconComponent: DataLine }
      ]
    },
    {
      path: '/salary', title: '薪资', iconComponent: Wallet, permission: 'salary:view',
      children: [
        { path: '/salary/scheme', title: '薪酬方案', iconComponent: Edit },
        { path: '/salary/item', title: '薪酬项目', iconComponent: List },
        { path: '/salary/group', title: '员工分组', iconComponent: Collection },
        { path: '/salary/batch', title: '发薪批次', iconComponent: DataLine },
        { path: '/salary/result', title: '发薪结果', iconComponent: Document }
      ]
    },
    {
      path: '/social', title: '社保', iconComponent: UserFilled, permission: 'social:view',
      children: [
        { path: '/social/scheme', title: '社保方案', iconComponent: Edit },
        { path: '/social/insurance', title: '员工参保', iconComponent: List },
        { path: '/social/statement', title: '申报对账', iconComponent: Document }
      ]
    },
    {
      path: '/organization', title: '组织', iconComponent: OfficeBuilding, permission: 'organization:view',
      children: [
        { path: '/organization/company', title: '公司', iconComponent: OfficeBuilding },
        { path: '/organization/employee', title: '员工', iconComponent: UserFilled },
        { path: '/organization/contract', title: '合同', iconComponent: Document }
      ]
    },
    { path: '/report', title: '其它功能', iconComponent: PieChart, permission: 'report:view' }
  ]
  return items
    .filter(i => !i.permission || permission.has(i.permission))
    .map(i => ({ ...i, children: i.children?.filter(c => !i.permission || permission.has(i.permission)) || [] }))
})

const breadcrumbs = computed(() => route.matched.filter(m => m.path !== '/'))
const ui = useUiStore()
</script>

<style lang="scss" scoped>
.layout { height: 100vh; }
.aside { border-right: 1px solid #eee; }
.header { font-weight: 600; }
.main { padding: 16px; }
.footer {
  height: 88px;
  padding: 0 16px;
  display: flex;
  align-items: center;
  border-top: 1px solid #eee;
  background: #f8f9fa;
}
</style>