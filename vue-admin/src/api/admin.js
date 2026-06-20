import request from '@/utils/request'

export function login(data) {
  return request({
    url: '/admin/login',
    method: 'post',
    data: data
  })
}

export function getInfo() {
  return request({
    url: '/admin/userInfo',
    method: 'get'
  })
}

export function updateAdmin(data) {
  return request({
    url: '/admin/',
    method: 'put',
    data
  })
}

export function changePwd(data) {
  return request({
    url: '/admin/changePwd',
    method: 'post',
    data
  })
}
