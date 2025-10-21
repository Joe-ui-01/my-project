import axios from 'axios'

const API_BASE_URL = 'http://localhost:8081/api'

const http = axios.create({
  baseURL: API_BASE_URL,
  timeout: 10000
})

http.interceptors.request.use(config => {
  // 可在此注入token
  return config
})

http.interceptors.response.use(
  response => response,
  error => {
    const message = error?.response?.data?.message || error.message || '请求失败'
    return Promise.reject(new Error(message))
  }
)

export default http


