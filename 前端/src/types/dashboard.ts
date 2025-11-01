export interface KpiItem {
  key: string
  label: string
  value: string
  icon: any
  color: string
}

export interface RecentAction {
  id: number
  title: string
  description: string
  time: string
  color?: string
  type?: 'salary' | 'social' | 'finance' | 'organization' | string
}

export interface NavModule {
  path: string
  title: string
  description: string
  icon: any
  color: string
}