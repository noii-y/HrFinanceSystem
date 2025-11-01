import { Money, User, Document, Warning, Coin, Wallet, UserFilled, OfficeBuilding } from '@element-plus/icons-vue'
import type { KpiItem, RecentAction, NavModule } from '../types/dashboard'

export const kpiData: KpiItem[] = [
  { key: 'salary', label: '本月薪资总额', value: '¥1,234,567', icon: Money, color: '#1e5eff' },
  { key: 'employees', label: '参保人数统计', value: '156人', icon: User, color: '#67c23a' },
  { key: 'pending', label: '待审批事项', value: '8项', icon: Warning, color: '#e6a23c' },
  { key: 'vouchers', label: '本月凭证数量', value: '342条', icon: Document, color: '#f56c6c' }
]

export const recentActions: RecentAction[] = [
  { id: 1, title: '创建薪资方案', description: '新建了"2024年1月薪资方案"', time: '2小时前', type: 'salary', color: '#1e5eff' },
  { id: 2, title: '审批社保申报', description: '通过了"12月社保缴费申报"', time: '4小时前', type: 'social', color: '#67c23a' },
  { id: 3, title: '生成财务凭证', description: '自动生成了156条薪资发放凭证', time: '1天前', type: 'finance', color: '#e6a23c' },
  { id: 4, title: '更新员工信息', description: '批量导入了新员工档案', time: '2天前', type: 'organization', color: '#909399' }
]

export const modules: NavModule[] = [
  { path: '/finance', title: '财务管理', description: '科目管理、凭证模板、费用分摊', icon: Coin, color: '#1e5eff' },
  { path: '/salary', title: '薪资管理', description: '薪资方案、薪资项、薪资组', icon: Wallet, color: '#67c23a' },
  { path: '/social', title: '社保管理', description: '社保方案、参保记录、缴费管理', icon: UserFilled, color: '#e6a23c' },
  { path: '/organization', title: '组织管理', description: '部门结构、员工信息、权限配置', icon: OfficeBuilding, color: '#f56c6c' }
]