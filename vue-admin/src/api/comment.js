import request from '@/utils/request'

export function list() {
  return request({
    url: '/comment/list',
    method: 'get'
  })
}

export function update(data) {
  return request({
    url: '/comment',
    method: 'put',
    data
  })
}

export function del(id) {
  return request({
    url: '/comment/' + id,
    method: 'delete'
  })
}


export function add(data) {
  return request({
    url: '/comment',
    method: 'post',
    data
  })
}

export function query(data) {
  return request({
    url: '/comment/query',
    method: 'post',
    data
  })
}
