// 主页相关的共享工具与类型

export type ActionType = 'salary' | 'social' | 'finance' | 'organization'

export const ACTION_TYPE_COLOR: Record<ActionType, string> = {
  salary: '#1e5eff',
  social: '#67c23a',
  finance: '#e6a23c',
  organization: '#909399'
}

export const DEFAULT_ACTION_COLOR = '#909399'

export function getActionColor(input: { type?: string; color?: string }): string {
  const { type, color } = input
  if (type && ACTION_TYPE_COLOR[type as ActionType]) return ACTION_TYPE_COLOR[type as ActionType]
  return color ?? DEFAULT_ACTION_COLOR
}

// KPI颜色统一映射（用于数据概览）
export type KpiKey = 'salary' | 'employees' | 'pending' | 'vouchers'
export const KPI_COLOR: Record<KpiKey, string> = {
  salary: '#1e5eff',
  employees: '#67c23a',
  pending: '#e6a23c',
  vouchers: '#f56c6c'
}

// 金额格式化（后端 BigDecimal -> 前端展示，如 ¥1,234,567.00）
export function formatCurrency(input: number | string): string {
  const num = typeof input === 'string' ? Number(input) : input
  if (!isFinite(num)) return ''
  return `¥${num.toLocaleString('zh-CN', { minimumFractionDigits: 2, maximumFractionDigits: 2 })}`
}

// 时间格式化（后端 Instant/ISO/epoch -> YYYY-MM-DD HH:mm）
export function formatActionTime(input: string | number | Date): string {
  let d: Date
  if (input instanceof Date) {
    d = input
  } else if (typeof input === 'number') {
    // 兼容秒/毫秒级时间戳
    d = new Date(input > 1e12 ? input : input * 1000)
  } else {
    // ISO 字符串或其他可被 Date 解析的格式
    d = new Date(input)
  }
  const pad = (n: number) => (n < 10 ? `0${n}` : `${n}`)
  const yyyy = d.getFullYear()
  const MM = pad(d.getMonth() + 1)
  const dd = pad(d.getDate())
  const hh = pad(d.getHours())
  const mm = pad(d.getMinutes())
  return `${yyyy}-${MM}-${dd} ${hh}:${mm}`
}