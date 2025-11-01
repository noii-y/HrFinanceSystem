import type { Directive } from 'vue'
import { usePermissionStore } from '../stores/permission'

const permission: Directive = {
  mounted(el, binding) {
    const store = usePermissionStore()
    const required = binding.value
    const ok = Array.isArray(required)
      ? required.some((p) => store.has(p))
      : store.has(required)
    if (!ok && el.parentNode) {
      el.parentNode.removeChild(el)
    }
  }
}

export default permission