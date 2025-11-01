import { defineStore } from 'pinia'
import { fetchPermissionsApi } from '../api/auth'

export const usePermissionStore = defineStore('permission', {
  state: () => ({
    permissions: new Set<string>(JSON.parse(localStorage.getItem('permissions') || '[]'))
  }),
  actions: {
    set(list: string[]) {
      this.permissions = new Set(list)
      localStorage.setItem('permissions', JSON.stringify(list))
    },
    async loadFromServer() {
      const list = await fetchPermissionsApi()
      if (Array.isArray(list)) this.set(list)
    }
  },
  getters: {
    has: (state) => (p: string) => {
      // 同义权限映射：org:* 与 organization:* 互通
      const variants = (code: string) => {
        if (code.startsWith('org:')) return [code, code.replace(/^org:/, 'organization:')]
        if (code.startsWith('organization:')) return [code, code.replace(/^organization:/, 'org:')]
        return [code]
      }
      return variants(p).some(v => state.permissions.has(v))
    }
  }
})