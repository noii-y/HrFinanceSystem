import { http } from './http'
import type { SearchResult } from '@/types/crud'

// 会计科目
export interface FinanceAccount {
  id?: number
  companyId?: number
  accountCode?: string
  name?: string
  parentId?: number
  levelNo?: number
  balanceDirection?: number
  currencyCode?: string
  status?: number
  createdAt?: string
  updatedAt?: string
}

export interface FinanceAccountQuery {
  companyId?: number
  accountCode?: string
  name?: string
  status?: number
}

export const FinanceAccountAPI = {
  list: () => http.get('/finance/finance-account') as Promise<FinanceAccount[]>,
  get: (id: number) => http.get(`/finance/finance-account/${id}`) as Promise<FinanceAccount>,
  create: (body: FinanceAccount) => http.post('/finance/finance-account', body) as Promise<boolean>,
  update: (id: number, body: FinanceAccount) => http.put(`/finance/finance-account/${id}`, body) as Promise<boolean>,
  remove: (id: number) => http.delete(`/finance/finance-account/${id}`) as Promise<boolean>,
  search: (query?: FinanceAccountQuery, page?: number, size?: number) =>
    http.post(`/finance/finance-account/search${page||size?`?${page?`page=${page}`:''}${page&&size?'&':''}${size?`size=${size}`:''}`:''}`, query || {}) as Promise<SearchResult<FinanceAccount>>
}

// 费用分摊方案
export interface FinanceCostAllocation {
  id?: number
  companyId?: number
  allocationCode?: string
  name?: string
  method?: number
  rulesJson?: string
  status?: number
  createdAt?: string
  updatedAt?: string
}

export interface FinanceCostAllocationQuery {
  companyId?: number
  allocationCode?: string
  name?: string
  method?: number
  status?: number
}

export const FinanceCostAllocationAPI = {
  list: () => http.get('/finance/finance-cost-allocation') as Promise<FinanceCostAllocation[]>,
  get: (id: number) => http.get(`/finance/finance-cost-allocation/${id}`) as Promise<FinanceCostAllocation>,
  create: (body: FinanceCostAllocation) => http.post('/finance/finance-cost-allocation', body) as Promise<boolean>,
  update: (id: number, body: FinanceCostAllocation) => http.put(`/finance/finance-cost-allocation/${id}`, body) as Promise<boolean>,
  remove: (id: number) => http.delete(`/finance/finance-cost-allocation/${id}`) as Promise<boolean>,
  search: (query?: FinanceCostAllocationQuery, page?: number, size?: number) =>
    http.post(`/finance/finance-cost-allocation/search${page||size?`?${page?`page=${page}`:''}${page&&size?'&':''}${size?`size=${size}`:''}`:''}`, query || {}) as Promise<SearchResult<FinanceCostAllocation>>
}

// 凭证
export interface FinanceVoucher {
  id?: number
  companyId?: number
  voucherNo?: string
  voucherDate?: string
  period?: string
  sourceScene?: string
  totalDebit?: string
  totalCredit?: string
  status?: number
  createdAt?: string
  updatedAt?: string
}

export interface FinanceVoucherQuery {
  companyId?: number
  voucherNo?: string
  period?: string
  status?: number
}

export const FinanceVoucherAPI = {
  list: () => http.get('/finance/finance-voucher') as Promise<FinanceVoucher[]>,
  get: (id: number) => http.get(`/finance/finance-voucher/${id}`) as Promise<FinanceVoucher>,
  create: (body: FinanceVoucher) => http.post('/finance/finance-voucher', body) as Promise<boolean>,
  update: (id: number, body: FinanceVoucher) => http.put(`/finance/finance-voucher/${id}`, body) as Promise<boolean>,
  remove: (id: number) => http.delete(`/finance/finance-voucher/${id}`) as Promise<boolean>,
  search: (query?: FinanceVoucherQuery, page?: number, size?: number) =>
    http.post(`/finance/finance-voucher/search${page||size?`?${page?`page=${page}`:''}${page&&size?'&':''}${size?`size=${size}`:''}`:''}`, query || {}) as Promise<SearchResult<FinanceVoucher>>,
  post: (id: number) => http.post(`/finance/finance-voucher/${id}/post`) as Promise<boolean>,
  unpost: (id: number) => http.post(`/finance/finance-voucher/${id}/unpost`) as Promise<boolean>
}

// 凭证分录
export interface FinanceVoucherEntry {
  id?: number
  voucherId?: number
  entryNo?: number
  accountId?: number
  debitAmount?: string
  creditAmount?: string
  summary?: string
  createdAt?: string
  updatedAt?: string
}

export interface FinanceVoucherEntryQuery {
  voucherId?: number
  accountId?: number
  summary?: string
}

export const FinanceVoucherEntryAPI = {
  list: () => http.get('/finance/finance-voucher-entry') as Promise<FinanceVoucherEntry[]>,
  get: (id: number) => http.get(`/finance/finance-voucher-entry/${id}`) as Promise<FinanceVoucherEntry>,
  create: (body: FinanceVoucherEntry) => http.post('/finance/finance-voucher-entry', body) as Promise<boolean>,
  update: (id: number, body: FinanceVoucherEntry) => http.put(`/finance/finance-voucher-entry/${id}`, body) as Promise<boolean>,
  remove: (id: number) => http.delete(`/finance/finance-voucher-entry/${id}`) as Promise<boolean>,
  search: (query?: FinanceVoucherEntryQuery, page?: number, size?: number) =>
    http.post('/finance/finance-voucher-entry/search', { ...(query || {}), page: { page: page || 1, size: size || 10 } }) as Promise<SearchResult<FinanceVoucherEntry>>
}

// 凭证模板
export interface FinanceVoucherTemplate {
  id?: number
  companyId?: number
  templateCode?: string
  name?: string
  scene?: string
  rulesJson?: string
  status?: number
  createdAt?: string
  updatedAt?: string
}

export interface FinanceVoucherTemplateQuery {
  companyId?: number
  templateCode?: string
  name?: string
  scene?: string
  status?: number
}

export const FinanceVoucherTemplateAPI = {
  list: () => http.get('/finance/finance-voucher-template') as Promise<FinanceVoucherTemplate[]>,
  get: (id: number) => http.get(`/finance/finance-voucher-template/${id}`) as Promise<FinanceVoucherTemplate>,
  create: (body: FinanceVoucherTemplate) => http.post('/finance/finance-voucher-template', body) as Promise<boolean>,
  update: (id: number, body: FinanceVoucherTemplate) => http.put(`/finance/finance-voucher-template/${id}`, body) as Promise<boolean>,
  remove: (id: number) => http.delete(`/finance/finance-voucher-template/${id}`) as Promise<boolean>,
  search: (query?: FinanceVoucherTemplateQuery, page?: number, size?: number) =>
    http.post(`/finance/finance-voucher-template/search${page||size?`?${page?`page=${page}`:''}${page&&size?'&':''}${size?`size=${size}`:''}`:''}`, query || {}) as Promise<SearchResult<FinanceVoucherTemplate>>
}