import request from '@/utils/request'

export function list() {
  return request({
    url: '/necessary/list',
    method: 'get'
  })
}

export function saveOrUpdate(data) {
  return request({
    url: '/necessary/saveOrUpdate',
    method: 'post',
    data
  })
}

export function del(id) {
  return request({
    url: '/necessary/' + id,
    method: 'delete'
  })
}


export function query(data) {
  return request({
    url: '/necessary/query',
    method: 'post',
    data
  })
}
