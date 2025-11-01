import { createRouter, createWebHistory, type RouteRecordRaw } from 'vue-router'
import { useAuthStore } from '../stores/auth'
import { usePermissionStore } from '../stores/permission'

const routes: RouteRecordRaw[] = [
  {
    path: '/',
    component: () => import('../layout/Index.vue'),
    meta: { requiresAuth: true, title: '首页' },
    children: [
      { path: '', redirect: '/dashboard' },
      { path: 'dashboard', component: () => import('../views/dashboard/Index.vue'), meta: { title: '主页', icon: 'HomeFilled', group: '总览' } },
      {
        path: 'finance',
        component: () => import('../views/finance/Wrapper.vue'),
        meta: { title: '财务', icon: 'Coin', permission: 'finance:view', group: '业务' },
        redirect: '/finance/voucher',
        children: [
          { path: 'voucher', component: () => import('../views/finance/Voucher.vue'), meta: { title: '记账凭证', permission: 'finance:view' } },
          { path: 'entry', component: () => import('../views/finance/Entry.vue'), meta: { title: '记账分录', permission: 'finance:view' } },
          { path: 'template', component: () => import('../views/finance/Template.vue'), meta: { title: '自动记账规则', permission: 'finance:view' } },
          { path: 'account', component: () => import('../views/finance/Account.vue'), meta: { title: '科目管理', permission: 'finance:view' } },
          { path: 'allocation', component: () => import('../views/finance/Allocation.vue'), meta: { title: '费用分摊', permission: 'finance:view' } }
        ]
      },
      { path: 'report', component: () => import('../views/report/Index.vue'), meta: { title: '报表', icon: 'PieChart', permission: 'report:view', group: '业务' } },
      {
        path: 'salary',
        component: () => import('../views/salary/Wrapper.vue'),
        meta: { title: '薪资', icon: 'Wallet', permission: 'salary:view', group: '业务' },
        redirect: '/salary/scheme',
        children: [
          { path: 'scheme', component: () => import('../views/salary/Scheme.vue'), meta: { title: '薪酬方案', permission: 'salary:view' } },
          { path: 'item', component: () => import('../views/salary/Item.vue'), meta: { title: '薪酬项目', permission: 'salary:view' } },
          { path: 'group', component: () => import('../views/salary/Group.vue'), meta: { title: '员工分组', permission: 'salary:view' } },
          { path: 'batch', component: () => import('../views/salary/Batch.vue'), meta: { title: '发薪批次', permission: 'salary:view' } },
          { path: 'result', component: () => import('../views/salary/Result.vue'), meta: { title: '发薪结果', permission: 'salary:view' } }
        ]
      },
      {
        path: 'social',
        component: () => import('../views/social/Wrapper.vue'),
        meta: { title: '社保', icon: 'UserFilled', permission: 'social:view', group: '业务' },
        redirect: '/social/scheme',
        children: [
          { path: 'scheme', component: () => import('../views/social/Scheme.vue'), meta: { title: '社保方案', permission: 'social:view' } },
          { path: 'insurance', component: () => import('../views/social/Insurance.vue'), meta: { title: '员工参保', permission: 'social:view' } },
          { path: 'statement', component: () => import('../views/social/Statement.vue'), meta: { title: '申报与对账', permission: 'social:view' } }
        ]
      },
      {
        path: 'organization',
        component: () => import('../views/organization/Wrapper.vue'),
        meta: { title: '组织', icon: 'OfficeBuilding', permission: 'organization:view', group: '组织' },
        redirect: '/organization/company',
        children: [
          { path: 'company', component: () => import('../views/organization/Company.vue'), meta: { title: '公司', permission: 'organization:view' } },
          { path: 'employee', component: () => import('../views/organization/Employee.vue'), meta: { title: '员工', permission: 'organization:view' } },
          { path: 'contract', component: () => import('../views/organization/Contract.vue'), meta: { title: '合同', permission: 'organization:view' } }
        ]
      }
    ]
  },
  {
    path: '/login',
    component: () => import('../views/login/Index.vue'),
    meta: { title: '登录' }
  },
  {
    path: '/403',
    component: () => import('../views/error/Forbidden.vue'),
    meta: { title: '无权限' }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const title = to.matched.map(m => (m.meta?.title as string) || '').filter(Boolean).join(' - ')
  document.title = title || 'HR Finance System'

  const auth = useAuthStore()
  const requiresAuth = to.matched.some(m => m.meta?.requiresAuth)
  if (requiresAuth && !auth.isAuthenticated) {
    const redirect = encodeURIComponent(to.fullPath)
    return next(`/login?redirect=${redirect}`)
  }

  if (to.path === '/login' && auth.isAuthenticated) {
    const redirect = (to.query?.redirect as string) || '/'
    return next(redirect)
  }

  const permission = usePermissionStore()
  const required = to.meta?.permission as string | undefined

  const proceedWithPermission = () => {
    if (required && !permission.has(required)) {
      return next('/403')
    }
    next()
  }

  if (auth.isAuthenticated && !permission.permissions.size) {
    permission.loadFromServer().then(() => proceedWithPermission()).catch(() => proceedWithPermission())
    return
  }

  proceedWithPermission()
})

export default router