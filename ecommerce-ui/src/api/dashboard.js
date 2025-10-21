import http from './http'

export function fetchDashboard() {
  return http.get('/common/dashboard').then(res => res.data)
}

export function fetchHealth() {
  return http.get('/common/health').then(res => res.data)
}