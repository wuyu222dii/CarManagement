import axios from 'axios'
import {Message} from 'element-ui'
import store from '@/store'
import router from '@/router/client'
import * as types from '@/store/mutation-types'

const service = axios.create({
  baseURL: '/api',
  timeout: 5000
})

service.interceptors.request.use(
  config => {
    const token = localStorage.getItem('clientToken')
    if (token) {
      config.headers['Authorization'] = token
    }
    return config
  },
  error => Promise.reject(error)
)

service.interceptors.response.use(
  response => {
    const res = response.data
    if (res.code !== 200) {
      Message({
        message: res.msg || 'Error',
        type: 'error',
        duration: 5 * 1000
      })

      if (res.code === 401) {
        store.commit(types.CLIENT_LOGOUT)
        router.replace({
          path: '/login',
          query: {redirect: router.currentRoute.fullPath}
        })
      }
      return Promise.reject(new Error(res.msg || 'Error'))
    }
    return res
  },
  error => {
    if (error.response && error.response.status === 401) {
      store.commit(types.CLIENT_LOGOUT)
      router.push('/login')
    }
    return Promise.reject(error)
  }
)

export default service
