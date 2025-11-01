import { ref } from 'vue'

type CacheEntry<T> = { data: T[]; time: number; loading: boolean; inFlight?: Promise<T[]> }
const cache = new Map<string, CacheEntry<any>>()

export function useOptions<T = any>(key: string, fetcher: () => Promise<T[]>, ttlMs = 5 * 60 * 1000) {
  if (!cache.has(key)) {
    cache.set(key, { data: [], time: 0, loading: false })
  }
  const entry = cache.get(key) as CacheEntry<T>
  const options = ref<T[]>(entry.data)
  const loading = ref(entry.loading)

  async function refresh(force = false) {
    const now = Date.now()
    const fresh = entry.time && now - entry.time < ttlMs
    if (!force && fresh && entry.data.length > 0) {
      options.value = entry.data
      return entry.data
    }
    if (entry.inFlight) return entry.inFlight
    loading.value = true
    entry.loading = true
    entry.inFlight = (async () => {
      try {
        const data = await fetcher()
        entry.data = data
        entry.time = Date.now()
        options.value = data
        return data
      } finally {
        entry.loading = false
        loading.value = false
        entry.inFlight = undefined
      }
    })()
    return entry.inFlight
  }

  return { options, loading, refresh }
}

/**
 * 静态选项数据 - 用于常用的下拉选项
 */

// 通用二进制状态选项
export const binaryStatusOptions = [
  { label: '停用', value: 0 },
  { label: '启用', value: 1 }
]

// 会计科目余额方向选项
export const balanceDirectionOptions = [
  { label: '借', value: 1 },
  { label: '贷', value: 2 }
]

// 凭证状态选项
export const voucherStatusOptions = [
  { label: '草稿', value: 0 },
  { label: '审核', value: 1 },
  { label: '过账', value: 2 },
  { label: '作废', value: 3 }
]

// 费用分摊方法选项
export const allocationMethodOptions = [
  { label: '按人数', value: 1 },
  { label: '按工资', value: 2 },
  { label: '按比例自定义', value: 3 }
]

// 报表类型选项
export const reportTypeOptions = [
  { label: 'salary', value: 'salary' },
  { label: 'social', value: 'social' },
  { label: 'tax', value: 'tax' },
  { label: 'finance', value: 'finance' },
  { label: 'custom', value: 'custom' }
]

/**
 * 选项工具函数
 */
export function useStaticOptions() {
  // 根据值获取标签
  const getLabel = (options: Array<{label: string, value: any}>, value: any) => {
    const option = options.find(opt => opt.value === value)
    return option?.label || '未知'
  }

  // 根据值获取样式类型（用于 el-tag）
  const getTagType = (value: number, successValues: number[] = [1]) => {
    if (successValues.includes(value)) return 'success'
    if (value === 0) return 'info'
    if (value === 3) return 'danger' // 作废状态
    return 'warning'
  }

  // 二进制状态相关
  const binaryStatusText = (status: number) => getLabel(binaryStatusOptions, status)
  const binaryStatusType = (status: number) => getTagType(status)

  // 凭证状态相关
  const voucherStatusText = (status: number) => getLabel(voucherStatusOptions, status)
  const voucherStatusType = (status: number) => getTagType(status, [2]) // 过账为成功状态

  // 余额方向相关
  const balanceDirectionText = (direction: number) => getLabel(balanceDirectionOptions, direction)

  // 分摊方法相关
  const allocationMethodText = (method: number) => getLabel(allocationMethodOptions, method)

  return {
    // 选项数据
    binaryStatusOptions,
    balanceDirectionOptions,
    voucherStatusOptions,
    allocationMethodOptions,
    reportTypeOptions,
    
    // 工具函数
    getLabel,
    getTagType,
    binaryStatusText,
    binaryStatusType,
    voucherStatusText,
    voucherStatusType,
    balanceDirectionText,
    allocationMethodText
  }
}