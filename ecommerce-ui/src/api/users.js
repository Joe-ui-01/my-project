import http from './http'

export function getUserPage(params) {
  return http.get('/user/list', { params }).then(res => res.data)
}

export function getUserDetail(id) {
  return http.get(`/user/${id}`).then(res => res.data)
}

export function createUser(data) {
  return http.post('/user', data).then(res => res.data)
}

export function updateUser(id, data) {
  return http.put(`/user/${id}`, data).then(res => res.data)
}

export function deleteUser(id) {
  return http.delete(`/user/${id}`).then(res => res.data)
}


