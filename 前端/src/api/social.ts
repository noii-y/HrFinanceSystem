import { http } from './http'
import type { SearchResult } from '@/types/crud'

// 社保方案
export interface SocialInsuranceScheme {
  id?: number
  companyId?: number
  schemeCode?: string
  name?: string
  regionCode?: string
  baseLower?: string
  baseUpper?: string
  pensionRateEmp?: string
  pensionRateCmp?: string
  medicalRateEmp?: string
  medicalRateCmp?: string
  unemploymentRateEmp?: string
  unemploymentRateCmp?: string
  injuryRateCmp?: string
  maternityRateCmp?: string
  housingRateEmp?: string
  housingRateCmp?: string
  effectiveDate?: string
  status?: number
  createdAt?: string
  updatedAt?: string
}

export interface SocialInsuranceSchemeQuery {
  companyId?: number
  regionCode?: string
  status?: number
  schemeCode?: string
  name?: string
}

export const SocialInsuranceSchemeAPI = {
  list: () => http.get('/social/social-insurance-scheme') as Promise<SocialInsuranceScheme[]>,
  get: (id: number) => http.get(`/social/social-insurance-scheme/${id}`) as Promise<SocialInsuranceScheme>,
  create: (body: SocialInsuranceScheme) => http.post('/social/social-insurance-scheme', body) as Promise<boolean>,
  update: (id: number, body: SocialInsuranceScheme) => http.put(`/social/social-insurance-scheme/${id}`, body) as Promise<boolean>,
  remove: (id: number) => http.delete(`/social/social-insurance-scheme/${id}`) as Promise<boolean>,
  search: (query?: SocialInsuranceSchemeQuery, page?: number, size?: number) =>
    http.post(`/social/social-insurance-scheme/search${page||size?`?${page?`page=${page}`:''}${page&&size?'&':''}${size?`size=${size}`:''}`:''}`, query || {}) as Promise<SearchResult<SocialInsuranceScheme>>
}

// 员工参保
export interface SocialEmployeeInsurance {
  id?: number
  employeeId?: number
  companyId?: number
  schemeId?: number
  startMonth?: string
  endMonth?: string
  baseAmount?: string
  status?: number
  createdAt?: string
  updatedAt?: string
}

export interface SocialEmployeeInsuranceQuery {
  employeeId?: number
  companyId?: number
  schemeId?: number
  status?: number
  startMonth?: string
  endMonth?: string
}

export const SocialEmployeeInsuranceAPI = {
  list: () => http.get('/social/social-employee-insurance') as Promise<SocialEmployeeInsurance[]>,
  get: (id: number) => http.get(`/social/social-employee-insurance/${id}`) as Promise<SocialEmployeeInsurance>,
  create: (body: SocialEmployeeInsurance) => http.post('/social/social-employee-insurance', body) as Promise<boolean>,
  update: (id: number, body: SocialEmployeeInsurance) => http.put(`/social/social-employee-insurance/${id}`, body) as Promise<boolean>,
  remove: (id: number) => http.delete(`/social/social-employee-insurance/${id}`) as Promise<boolean>,
  search: (query?: SocialEmployeeInsuranceQuery, page?: number, size?: number) =>
    http.post(`/social/social-employee-insurance/search${page||size?`?${page?`page=${page}`:''}${page&&size?'&':''}${size?`size=${size}`:''}`:''}`, query || {}) as Promise<SearchResult<SocialEmployeeInsurance>>,
  change: (ids: number[], payload: { schemeId?: number; baseAmount?: string; status?: number }) =>
    http.post('/social/social-employee-insurance/change', { ids, ...payload }) as Promise<boolean>,
  import: (items: SocialEmployeeInsurance[]) =>
    http.post('/social/social-employee-insurance/import', items) as Promise<boolean>
}

// 申报与对账
export interface SocialStatement {
  id?: number
  companyId?: number
  period?: string
  totalEmpCount?: number
  empContribAmount?: string
  cmpContribAmount?: string
  housingAmount?: string
  status?: number
  fileRef?: string
  createdAt?: string
  updatedAt?: string
}

export interface SocialStatementQuery {
  companyId?: number
  period?: string
  status?: number
}

export const SocialStatementAPI = {
  list: () => http.get('/social/social-statement') as Promise<SocialStatement[]>,
  get: (id: number) => http.get(`/social/social-statement/${id}`) as Promise<SocialStatement>,
  create: (body: SocialStatement) => http.post('/social/social-statement', body) as Promise<boolean>,
  update: (id: number, body: SocialStatement) => http.put(`/social/social-statement/${id}`, body) as Promise<boolean>,
  remove: (id: number) => http.delete(`/social/social-statement/${id}`) as Promise<boolean>,
  search: (query?: SocialStatementQuery, page?: number, size?: number) =>
    http.post(`/social/social-statement/search${page||size?`?${page?`page=${page}`:''}${page&&size?'&':''}${size?`size=${size}`:''}`:''}`, query || {}) as Promise<SearchResult<SocialStatement>>
}