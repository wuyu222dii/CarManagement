import request from '@/utils/request'

export function list() {
  return request({
    url: '/car/list',
    method: 'get'
  })
}

export function update(data) {
  return request({
    url: '/car',
    method: 'put',
    data
  })
}

export function del(id) {
  return request({
    url: '/car/' + id,
    method: 'delete'
  })
}


export function add(data) {
  return request({
    url: '/car',
    method: 'post',
    data
  })
}

export function query(data) {
  return request({
    url: '/car/query',
    method: 'post',
    data
  })
}
