import request from '@/utils/request'

export function login(data) {
  return request({
    url: '/users/login',
    method: 'post',
    data: data
  })
}

export function getUserList() {
  return request({
    url: '/users/list',
    method: 'get'
  })
}

export function addUser(data) {
  return request({
    url: '/users',
    method: 'post',
    data: data
  })
}

export function delUser(id) {
  return request({
    url: '/users/' + id,
    method: 'delete'
  })
}

export function updateUser(data) {
  return request({
    url: '/users/',
    method: 'put',
    data
  })
}


export function queryByUserName(params) {
  return request({
    url: '/users/queryByUserName',
    method: 'get',
    params: params
  })
}
