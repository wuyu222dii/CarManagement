import request from '@/utils/request'

export function list() {
  return request({
    url: '/orderInfo/list',
    method: 'get'
  })
}

export function update(data) {
  return request({
    url: '/orderInfo',
    method: 'put',
    data
  })
}

export function del(id) {
  return request({
    url: '/orderInfo/' + id,
    method: 'delete'
  })
}


export function add(data) {
  return request({
    url: '/orderInfo',
    method: 'post',
    data
  })
}

export function query(data) {
  return request({
    url: '/orderInfo/query',
    method: 'post',
    data
  })
}
