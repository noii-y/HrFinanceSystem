import { defineStore } from 'pinia'

export const useUiStore = defineStore('ui', {
  state: () => ({
    isDark: localStorage.getItem('ui.isDark') === 'true',
    // 商务蓝默认主题：更沉稳的蓝色
    primaryColor: localStorage.getItem('ui.primaryColor') || '#1e5eff'
  }),
  actions: {
    toggleDark() { this.isDark = !this.isDark; localStorage.setItem('ui.isDark', String(this.isDark)) },
    setPrimary(color: string) { this.primaryColor = color; localStorage.setItem('ui.primaryColor', color) }
  }
})