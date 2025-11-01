import type { KpiItem, RecentAction, NavModule } from '@types/dashboard'
import { KPI_COLOR, formatCurrency, formatActionTime } from '../utils/dashboard'

// 主页真实接口：失败时回退至 demo 数据
export async function fetchKpiData(): Promise<KpiItem[]> {
  try {
    const res = await fetch('/api/v1/dashboard/overview')
    if (!res.ok) throw new Error('Failed to fetch overview')
    const data = await res.json()
    // 适配后端返回结构到前端KPI数组
    const kpis: KpiItem[] = [
      { key: 'salary', label: '本月薪资总额', value: formatCurrency(data.salaryTotal), icon: (await import('@element-plus/icons-vue')).Money, color: KPI_COLOR.salary },
      { key: 'employees', label: '参保人数统计', value: `${data.insuredEmployeeCount}人`, icon: (await import('@element-plus/icons-vue')).User, color: KPI_COLOR.employees },
      { key: 'pending', label: '待审批事项', value: `${data.pendingApprovalCount}项`, icon: (await import('@element-plus/icons-vue')).Warning, color: KPI_COLOR.pending },
      { key: 'vouchers', label: '本月凭证数量', value: `${data.voucherCount}条`, icon: (await import('@element-plus/icons-vue')).Document, color: KPI_COLOR.vouchers }
    ]
    return kpis
  } catch (e) {
    const { kpiData } = await import('@mock/dashboard')
    return kpiData
  }
}

export async function fetchRecentActions(): Promise<RecentAction[]> {
  try {
    const res = await fetch('/api/v1/dashboard/recent-actions?limit=10')
    if (!res.ok) throw new Error('Failed to fetch actions')
    const data = await res.json()
    // 适配后端 RecentActionDTO 到前端 RecentAction
    const list: RecentAction[] = (data || []).map((it: any) => ({
      id: it.id,
      title: it.title,
      description: it.description,
      // 后端 Instant/ISO/epoch 统一到 YYYY-MM-DD HH:mm
      time: formatActionTime(it.time),
      type: it.type,
      // 保留 color 兼容历史 demo 数据；真实场景颜色由 type 映射
      color: undefined
    }))
    return list
  } catch (e) {
    const { recentActions } = await import('@mock/dashboard')
    return recentActions
  }
}

export async function fetchNavModules(): Promise<NavModule[]> {
  // 主页模块配置暂不走后端，保持前端静态
  const { modules } = await import('@mock/dashboard')
  return modules
}