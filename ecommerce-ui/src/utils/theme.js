const STORAGE_KEY = 'eui_theme'

export function loadTheme() {
  try {
    const t = JSON.parse(localStorage.getItem(STORAGE_KEY) || '{}')
    return {
      primaryColor: t.primaryColor || '#409EFF',
      isDark: !!t.isDark,
    }
  } catch (e) {
    return { primaryColor: '#409EFF', isDark: false }
  }
}

export function saveTheme(theme) {
  localStorage.setItem(STORAGE_KEY, JSON.stringify(theme))
}

export function applyThemeToDom({ primaryColor, isDark }) {
  const root = document.documentElement
  root.style.setProperty('--primary-color', primaryColor)
  root.style.setProperty('--aside-bg', isDark ? '#0b1220' : '#e3f2fd')
  root.style.setProperty('--text-color', isDark ? '#f8fafc' : '#1f2937')
  root.style.setProperty('--text-color-secondary', isDark ? '#cbd5e1' : '#6b7280')
  root.style.setProperty('--text-color-light', isDark ? '#94a3b8' : '#9ca3af')
  root.style.setProperty('--card-bg', isDark ? '#1e293b' : '#ffffff')
  root.style.setProperty('--border-color', isDark ? '#334155' : '#e5e7eb')
  root.style.setProperty('--background-color', isDark ? '#0f172a' : '#f5f7fa')
  root.style.setProperty('--hover-bg', isDark ? '#334155' : '#f9fafb')
  document.body.style.background = isDark ? '#0f172a' : '#f5f7fa'
}


