import http from './http'

export function listOrders(params) {
  return http.get('/order/list', { params }).then(res => res.data)
}

export function getOrder(id) {
  return http.get(`/order/${id}`).then(res => res.data?.data || res.data)
}

export function updateOrderStatus(id, status) {
  return http.put(`/order/${id}/status`, null, { params: { status } }).then(res => res.data)
}

export function deleteOrder(id) {
  return http.delete(`/order/${id}`).then(res => res.data)
}


