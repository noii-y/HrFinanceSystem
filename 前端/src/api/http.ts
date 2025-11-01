import axios from 'axios'

function getToken() {
  return localStorage.getItem('token') || ''
}
function getCompanyId() {
  const v = localStorage.getItem('companyId')
  return v ? v : ''
}

export const http = axios.create({
  baseURL: '/api',
  timeout: 15000
})

http.interceptors.request.use((config) => {
  const token = getToken()
  if (token) {
    config.headers = config.headers || {}
    config.headers.Authorization = `Bearer ${token}`
  }
  const companyId = getCompanyId()
  if (companyId) {
    config.headers = config.headers || {}
    config.headers['X-Company-Id'] = companyId
  }
  return config
})

http.interceptors.response.use(
  (resp) => {
    const data = resp?.data
    // 后端统一使用 ApiResponse<T> 包装，正常情况下解包为 data 字段
    if (data && typeof data === 'object' && 'data' in data) {
      return (data as any).data
    }
    // 兼容非标准返回（例如第三方服务或网关直返）
    return data
  },
  (error) => {
    const status = error?.response?.status
    if (status === 401) {
      localStorage.removeItem('token')
      const redirect = encodeURIComponent(window.location.pathname + window.location.search)
      window.location.href = `/login?redirect=${redirect}`
    }
    return Promise.reject(error)
  }
)