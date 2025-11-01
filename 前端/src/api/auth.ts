import { http } from './http'

export async function loginApi(payload: { username: string; password: string }) {
  // 后端可调整为实际路径，例如 /auth/api/login 或网关路径
  return await http.post('/auth/login', payload)
}

export async function fetchPermissionsApi() {
  return await http.get('/auth/permissions')
}