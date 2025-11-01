import { http } from './http'
import type { SearchResult } from '@/types/crud'

// 薪资方案
export interface SalaryScheme {
  id?: number
  companyId?: number
  schemeCode?: string
  name?: string
  effectiveDate?: string
  status?: number
  description?: string
  createdAt?: string
  updatedAt?: string
}

export const SalarySchemeAPI = {
  list: () => http.get('/salary/salary-scheme') as Promise<SalaryScheme[]>,
  get: (id: number) => http.get(`/salary/salary-scheme/${id}`) as Promise<SalaryScheme>,
  create: (body: SalaryScheme) => http.post('/salary/salary-scheme', body) as Promise<boolean>,
  update: (id: number, body: SalaryScheme) => http.put(`/salary/salary-scheme/${id}`, body) as Promise<boolean>,
  remove: (id: number) => http.delete(`/salary/salary-scheme/${id}`) as Promise<boolean>
}

// 薪资项
export interface SalaryItem {
  id?: number
  schemeId?: number
  itemCode?: string
  name?: string
  itemType?: number
  calcFormula?: string
  isTaxable?: number
  isSocialBase?: number
  isVisible?: number
  precisionScale?: number
  sortOrder?: number
  createdAt?: string
  updatedAt?: string
}

export interface SalaryItemQuery {
  schemeId?: number
  itemType?: number
  isVisible?: number
  itemCode?: string
  name?: string
}

export const SalaryItemAPI = {
  list: () => http.get('/salary/salary-item') as Promise<SalaryItem[]>,
  get: (id: number) => http.get(`/salary/salary-item/${id}`) as Promise<SalaryItem>,
  create: (body: SalaryItem) => http.post('/salary/salary-item', body) as Promise<boolean>,
  update: (id: number, body: SalaryItem) => http.put(`/salary/salary-item/${id}`, body) as Promise<boolean>,
  remove: (id: number) => http.delete(`/salary/salary-item/${id}`) as Promise<boolean>,
  search: (query?: SalaryItemQuery, page?: number, size?: number) =>
    http.post(`/salary/salary-item/search${page||size?`?${page?`page=${page}`:''}${page&&size?'&':''}${size?`size=${size}`:''}`:''}`, query || {}) as Promise<SearchResult<SalaryItem>>,
  export: (query?: SalaryItemQuery) =>
    http.post('/salary/salary-item/export', query || {}) as Promise<SalaryItem[]>,
  import: (items: SalaryItem[]) =>
    http.post('/salary/salary-item/import', items) as Promise<boolean>
}

// 薪资组
export interface SalaryGroup {
  id?: number
  companyId?: number
  groupCode?: string
  name?: string
  schemeId?: number
  deptId?: number
  cycle?: number
  status?: number
  createdAt?: string
  updatedAt?: string
}

export interface SalaryGroupQuery {
  companyId?: number
  schemeId?: number
  deptId?: number
  status?: number
  groupCode?: string
  name?: string
}

export const SalaryGroupAPI = {
  list: () => http.get('/salary/salary-group') as Promise<SalaryGroup[]>,
  get: (id: number) => http.get(`/salary/salary-group/${id}`) as Promise<SalaryGroup>,
  create: (body: SalaryGroup) => http.post('/salary/salary-group', body) as Promise<boolean>,
  update: (id: number, body: SalaryGroup) => http.put(`/salary/salary-group/${id}`, body) as Promise<boolean>,
  remove: (id: number) => http.delete(`/salary/salary-group/${id}`) as Promise<boolean>,
  search: (query?: SalaryGroupQuery, page?: number, size?: number) =>
    http.post(`/salary/salary-group/search${page||size?`?${page?`page=${page}`:''}${page&&size?'&':''}${size?`size=${size}`:''}`:''}`, query || {}) as Promise<SearchResult<SalaryGroup>>
}

// 薪资核算批次
export interface SalaryCalcBatch {
  id?: number
  groupId?: number
  period?: string
  status?: number
  triggerType?: number
  totalEmployees?: number
  remark?: string
  createdAt?: string
  updatedAt?: string
}

export interface SalaryCalcBatchQuery {
  groupId?: number
  period?: string
  status?: number
  triggerType?: number
}

export const SalaryCalcBatchAPI = {
  list: () => http.get('/salary/salary-calc-batch') as Promise<SalaryCalcBatch[]>,
  get: (id: number) => http.get(`/salary/salary-calc-batch/${id}`) as Promise<SalaryCalcBatch>,
  create: (body: SalaryCalcBatch) => http.post('/salary/salary-calc-batch', body) as Promise<boolean>,
  update: (id: number, body: SalaryCalcBatch) => http.put(`/salary/salary-calc-batch/${id}`, body) as Promise<boolean>,
  remove: (id: number) => http.delete(`/salary/salary-calc-batch/${id}`) as Promise<boolean>,
  search: (query?: SalaryCalcBatchQuery, page?: number, size?: number) =>
    http.post(`/salary/salary-calc-batch/search${page||size?`?${page?`page=${page}`:''}${page&&size?'&':''}${size?`size=${size}`:''}`:''}`, query || {}) as Promise<SearchResult<SalaryCalcBatch>>,
  calculate: (id: number) => http.post(`/salary/salary-calc-batch/${id}/calculate`) as Promise<boolean>
}

// 薪资核算结果
export interface SalaryResult {
  id?: number
  batchId?: number
  employeeId?: number
  grossAmount?: string
  netAmount?: string
  taxAmount?: string
  socialAmount?: string
  detailsJson?: string
  issued?: number
  createdAt?: string
  updatedAt?: string
}

export interface SalaryResultQuery {
  batchId?: number
  employeeId?: number
  issued?: number
}

export const SalaryResultAPI = {
  list: () => http.get('/salary/salary-result') as Promise<SalaryResult[]>,
  get: (id: number) => http.get(`/salary/salary-result/${id}`) as Promise<SalaryResult>,
  create: (body: SalaryResult) => http.post('/salary/salary-result', body) as Promise<boolean>,
  update: (id: number, body: SalaryResult) => http.put(`/salary/salary-result/${id}`, body) as Promise<boolean>,
  remove: (id: number) => http.delete(`/salary/salary-result/${id}`) as Promise<boolean>,
  search: (query?: SalaryResultQuery, page?: number, size?: number) =>
    http.post(`/salary/salary-result/search${page||size?`?${page?`page=${page}`:''}${page&&size?'&':''}${size?`size=${size}`:''}`:''}`, query || {}) as Promise<SearchResult<SalaryResult>>
}