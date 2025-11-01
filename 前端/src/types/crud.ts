// 通用 CRUD 类型，供前端各模块复用
export type SearchResult<T> = { records: T[]; total?: number }

export interface CrudApi<T, F = any> {
  search: (filters: F, page: number, size: number) => Promise<SearchResult<T>>
  create: (data: T) => Promise<boolean>
  update: (id: number, data: T) => Promise<boolean>
  remove: (id: number) => Promise<boolean>
}