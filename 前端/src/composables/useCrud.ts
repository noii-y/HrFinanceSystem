import { ref, reactive } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import type { SearchResult, CrudApi } from '@/types/crud'

export interface UseCrudOptions<T> {
  pageSize?: number
  pageSizes?: number[]
  initialForm?: Partial<T>
  confirmRemoveText?: string
  entityName?: string
  onError?: (error: unknown, action: 'search' | 'save' | 'remove') => void
  showErrorDetails?: boolean // 是否显示详细错误信息
  customErrorMessages?: {
    search?: string
    save?: string
    remove?: string
  }
}

export function useCrud<T extends Record<string, any>, F extends Record<string, any> = Record<string, any>>(
  api: CrudApi<T, F>,
  opts: UseCrudOptions<T> = {}
) {
  const pageSizes = opts.pageSizes ?? [10, 20, 50, 100]
  const defaultPageSize = opts.pageSize ?? (pageSizes[0] ?? 10)
  const list = ref<T[]>([])
  const loading = ref(false)
  const dialog = ref(false)
  const form = reactive<T>({} as T)
  const filters = reactive<F>({} as F)
  const page = ref(1)
  const size = ref(defaultPageSize)
  const total = ref(0)

  // 统一错误处理函数
  function handleError(error: unknown, action: 'search' | 'save' | 'remove') {
    console.error(`${action} error:`, error)
    
    // 调用自定义错误处理器
    opts.onError?.(error, action)
    
    // 提取错误信息
    let errorMessage = opts.customErrorMessages?.[action]
    if (!errorMessage) {
      if (error && typeof error === 'object' && 'message' in error) {
        errorMessage = (error as any).message
      } else if (error && typeof error === 'object' && 'response' in error) {
        const response = (error as any).response
        errorMessage = response?.data?.message || response?.statusText || '请求失败'
      } else {
        errorMessage = action === 'search' ? '查询失败' : action === 'save' ? '保存失败' : '删除失败'
      }
    }
    
    // 显示错误信息
    if (opts.showErrorDetails && error && typeof error === 'object') {
      const details = JSON.stringify(error, null, 2)
      ElMessage.error({
        message: `${errorMessage}\n详细信息: ${details}`,
        duration: 5000
      })
    } else {
      ElMessage.error(errorMessage)
    }
  }

  async function search() {
    try {
      loading.value = true
      // 兼容无参 search 的适配器
      const hasArgs = (api.search as any).length >= 3
      const resp: SearchResult<T> = hasArgs
        ? await (api.search as any)(filters, page.value, size.value)
        : await (api.search as any)()
      list.value = resp.records
      total.value = typeof resp.total === 'number' ? resp.total : resp.records.length
    } catch (e) {
      handleError(e, 'search')
    } finally {
      loading.value = false
    }
  }

  function openNew() {
    ;(form as any).id = undefined
    Object.assign(form, opts.initialForm || {})
    dialog.value = true
  }

  function openEdit(row: T) {
    Object.assign(form, row)
    dialog.value = true
  }

  async function save() {
    try {
      const isNew = !(form as any).id
      const ok = isNew
        ? await api.create(form)
        : await api.update(Number((form as any).id), form)
      if (ok) {
        ElMessage.success('保存成功')
        dialog.value = false
        await search()
      } else {
        ElMessage.error('保存失败')
      }
    } catch (e) {
      handleError(e, 'save')
    }
  }

  async function remove(row: T) {
    try {
      const tip = opts.confirmRemoveText || `确定删除该${opts.entityName || '记录'}？`
      await ElMessageBox.confirm(tip, '提示', { type: 'warning' })
      const ok = await api.remove(Number((row as any).id))
      if (ok) {
        ElMessage.success('删除成功')
        await search()
      } else {
        ElMessage.error('删除失败')
      }
    } catch (e) {
      // 如果是用户取消确认，不显示错误信息
      if (e === 'cancel' || (e && typeof e === 'object' && (e as any).action === 'cancel')) {
        return
      }
      handleError(e, 'remove')
    }
  }

  function setPage(p: number) { page.value = Math.max(1, p) }
  function setPageSize(s: number) { size.value = Math.max(1, s) }
  function resetFilters() { Object.keys(filters).forEach(k => delete (filters as any)[k]) }
  function resetForm() { Object.keys(form).forEach(k => delete (form as any)[k]); Object.assign(form, opts.initialForm || {}) }

  return { list, loading, dialog, form, filters, page, size, total, pageSizes, setPage, setPageSize, resetFilters, resetForm, search, openNew, openEdit, save, remove }
}