import { http } from './http'
import type { SearchResult } from '@/types/crud'

export interface ReportTemplate {
  id?: number
  code?: string
  name?: string
  type?: string // salary/social/tax/finance/custom
  contentJson?: string
  status?: number // 0-停用 1-启用
  createdAt?: string
  updatedAt?: string
}

export interface ReportTemplateQuery {
  code?: string
  name?: string
  type?: string
  status?: number
}

export const ReportTemplateAPI = {
  list: () => http.get('/report/report-template') as Promise<ReportTemplate[]>,
  get: (id: number) => http.get(`/report/report-template/${id}`) as Promise<ReportTemplate>,
  create: (body: ReportTemplate) => http.post('/report/report-template', body) as Promise<boolean>,
  update: (id: number, body: ReportTemplate) => http.put(`/report/report-template/${id}`, body) as Promise<boolean>,
  remove: (id: number) => http.delete(`/report/report-template/${id}`) as Promise<boolean>,
  search: (query?: ReportTemplateQuery, page?: number, size?: number) =>
    http.post('/report/report-template/search', {
      ...(query || {}),
      page: { page: page ?? 1, size: size ?? 10 }
    }) as Promise<SearchResult<ReportTemplate>>,
  export: (query?: ReportTemplateQuery) =>
    http.post('/report/report-template/export', {
      ...(query || {})
    }) as Promise<ReportTemplate[]>,
  print: (query?: ReportTemplateQuery) =>
    http.post('/report/report-template/print', {
      ...(query || {})
    }) as Promise<boolean>
}