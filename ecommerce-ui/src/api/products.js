import http from './http'

export function listProducts(params) {
  return http.get('/product/list', { params }).then(res => res.data)
}

export function getProduct(id) {
  return http.get(`/product/${id}`).then(res => res.data?.data || res.data)
}

export function createProduct(data) {
  return http.post('/product', data).then(res => res.data)
}

export function updateProduct(id, data) {
  return http.put(`/product/${id}`, data).then(res => res.data)
}

export function deleteProduct(id) {
  return http.delete(`/product/${id}`).then(res => res.data)
}


