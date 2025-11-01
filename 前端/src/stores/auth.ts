import { defineStore } from 'pinia'
import { loginApi } from '../api/auth'
import { usePermissionStore } from './permission'

export const useAuthStore = defineStore('auth', {
  state: () => ({
    isAuthenticated: !!localStorage.getItem('token'),
    token: localStorage.getItem('token') || '',
    companyId: localStorage.getItem('companyId') || ''
  }),
  actions: {
    async login(username: string, password: string) {
      // 优先尝试后端登录
      try {
        const resp = await loginApi({ username, password })
        const token = resp?.token || ''
        const companyId = String(resp?.companyId || '')
        if (token) {
          this.token = token
          this.companyId = companyId
          this.isAuthenticated = true
          localStorage.setItem('token', token)
          if (companyId) localStorage.setItem('companyId', companyId)
          return
        }
      } catch (e) {
        // 忽略错误，进入默认管理员登录流程
      }

      // 默认管理员登录（无后端时使用）：admin/admin
      if (username === 'admin' && password === 'admin') {
        const token = 'dev-admin-token'
        const companyId = '1'
        this.token = token
        this.companyId = companyId
        this.isAuthenticated = true
        localStorage.setItem('token', token)
        localStorage.setItem('companyId', companyId)
        // 赋予默认权限，确保菜单与页面可访问
        const defaultPerms = [
          'finance:view', 'salary:view', 'social:view', 'organization:view', 'report:view',
          // 薪资模块操作权限（用于预览与演示）
          'salary:compute',
          'salary:scheme:create', 'salary:scheme:update', 'salary:scheme:delete',
          'salary:item:create', 'salary:item:update', 'salary:item:delete',
          'salary:group:create', 'salary:group:update', 'salary:group:delete',
          'salary:batch:create', 'salary:batch:update', 'salary:batch:delete',
          'salary:result:update', 'salary:result:delete',
          // 社保模块操作权限（用于预览与演示）
          'social:scheme:create', 'social:scheme:update', 'social:scheme:delete',
          'social:employee:create', 'social:employee:update', 'social:employee:delete',
          'social:statement:create', 'social:statement:update', 'social:statement:delete',
          // 财务模块操作权限（用于预览与演示）
          'finance:account:create', 'finance:account:update', 'finance:account:delete',
          'finance:voucher:create', 'finance:voucher:update', 'finance:voucher:delete',
          'finance:voucher-entry:create', 'finance:voucher-entry:update', 'finance:voucher-entry:delete',
          'finance:voucher-template:create', 'finance:voucher-template:update', 'finance:voucher-template:delete',
          'finance:allocation:create', 'finance:allocation:update', 'finance:allocation:delete',
          // 报表模块操作权限（用于预览与演示）
          'report-template:create', 'report-template:update', 'report-template:delete',
          // 组织模块操作权限（用于预览与演示）
          'organization:company:create', 'organization:company:update', 'organization:company:delete',
          'organization:employee:create', 'organization:employee:update', 'organization:employee:delete',
          'organization:contract:create', 'organization:contract:update', 'organization:contract:delete'
        ]
        localStorage.setItem('permissions', JSON.stringify(defaultPerms))
        const permission = usePermissionStore()
        permission.set(defaultPerms)
        return
      }

      throw new Error('用户名不存在或者用户名或密码有误，请重试')
    },
    setToken(token: string) {
      this.token = token
      this.isAuthenticated = !!token
      if (token) localStorage.setItem('token', token)
      else localStorage.removeItem('token')
    },
    setCompanyId(companyId: string) {
      this.companyId = companyId
      if (companyId) localStorage.setItem('companyId', companyId)
    },
    logout() {
      this.token = ''
      this.companyId = ''
      this.isAuthenticated = false
      localStorage.removeItem('token')
      localStorage.removeItem('companyId')
    }
  }
})