import request from '@/utils/request'

export function list() {
  return request({
    url: '/carInfo/list',
    method: 'get'
  })
}

export function update(data) {
  return request({
    url: '/carInfo',
    method: 'put',
    data
  })
}

export function del(id) {
  return request({
    url: '/carInfo/' + id,
    method: 'delete'
  })
}


export function add(data) {
  return request({
    url: '/carInfo',
    method: 'post',
    data
  })
}

export function query(data) {
  return request({
    url: '/carInfo/query',
    method: 'post',
    data
  })
}
