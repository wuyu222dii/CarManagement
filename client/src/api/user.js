import request from '@/util/request'

export function login(data) {
  return request({
    url: '/users/login',
    method: 'post',
    data: data
  })
}


export function userInfo() {
  return request({
    url: '/users/userInfo',
    method: 'get'
  })
}


export function changePwd(data) {
  return request({
    url: '/users/changePwd',
    method: 'post',
    data
  })
}


export function updateMe(data) {
  return request({
    url: '/users/updateMe',
    method: 'post',
    data: data
  })
}


export function register(data) {
  return request({
    url: '/users/register',
    method: 'post',
    data: data
  })
}
