import { http } from './http'

// 公司
export interface OrgCompany {
  id?: number
  companyCode?: string
  name?: string
  shortName?: string
  parentId?: number
  taxRegionCode?: string
  currencyCode?: string
  legalPerson?: string
  establishedDate?: string
  status?: number
  remark?: string
}

export const OrgCompanyAPI = {
  list: () => http.get('/organization/org-company') as Promise<OrgCompany[]>,
  get: (id: number) => http.get(`/organization/org-company/${id}`) as Promise<OrgCompany>,
  create: (body: OrgCompany) => http.post('/organization/org-company', body) as Promise<boolean>,
  update: (id: number, body: OrgCompany) => http.put(`/organization/org-company/${id}`, body) as Promise<boolean>,
  remove: (id: number) => http.delete(`/organization/org-company/${id}`) as Promise<boolean>,
  batchAdjustStatus: (ids: number[], status: number) => http.post('/organization/org-company/batch-adjust', { ids, status }) as Promise<boolean>
}

// 员工
export interface OrgEmployee {
  id?: number
  companyId?: number
  deptId?: number
  employeeNo?: string
  name?: string
  gender?: number
  mobile?: string
  email?: string
  idCardNo?: string
  birthDate?: string
  positionTitle?: string
  employmentType?: number
  hireDate?: string
  status?: number
  contractId?: number
}

export const OrgEmployeeAPI = {
  list: () => http.get('/organization/org-employee') as Promise<OrgEmployee[]>,
  get: (id: number) => http.get(`/organization/org-employee/${id}`) as Promise<OrgEmployee>,
  create: (body: OrgEmployee) => http.post('/organization/org-employee', body) as Promise<boolean>,
  update: (id: number, body: OrgEmployee) => http.put(`/organization/org-employee/${id}`, body) as Promise<boolean>,
  remove: (id: number) => http.delete(`/organization/org-employee/${id}`) as Promise<boolean>
}

// 合同
export interface OrgContract {
  id?: number
  employeeId?: number
  contractNo?: string
  contractType?: number
  signDate?: string
  startDate?: string
  endDate?: string
  probationMonths?: number
  status?: number
  fileRef?: string
}

export const OrgContractAPI = {
  list: () => http.get('/organization/org-contract') as Promise<OrgContract[]>,
  get: (id: number) => http.get(`/organization/org-contract/${id}`) as Promise<OrgContract>,
  create: (body: OrgContract) => http.post('/organization/org-contract', body) as Promise<boolean>,
  update: (id: number, body: OrgContract) => http.put(`/organization/org-contract/${id}`, body) as Promise<boolean>,
  remove: (id: number) => http.delete(`/organization/org-contract/${id}`) as Promise<boolean>
}

// 部门
export interface OrgDepartment {
  id?: number
  companyId?: number
  deptCode?: string
  name?: string
  parentId?: number
  leaderEmployeeId?: number
  status?: number
}

export interface OrgDepartmentQuery {
  companyId?: number
  parentId?: number
  deptCode?: string
  name?: string
  status?: number
}

export const OrgDepartmentAPI = {
  list: () => http.get('/organization/org-department') as Promise<OrgDepartment[]>,
  get: (id: number) => http.get(`/organization/org-department/${id}`) as Promise<OrgDepartment>,
  create: (body: OrgDepartment) => http.post('/organization/org-department', body) as Promise<boolean>,
  update: (id: number, body: OrgDepartment) => http.put(`/organization/org-department/${id}`, body) as Promise<boolean>,
  remove: (id: number) => http.delete(`/organization/org-department/${id}`) as Promise<boolean>,
  search: (query?: OrgDepartmentQuery, page?: number, size?: number) =>
    http.post('/organization/org-department/search', {
      ...(query || {}),
      page: { page: page ?? 1, size: size ?? 10 }
    }) as Promise<{ total: number; records: OrgDepartment[] }>
}
