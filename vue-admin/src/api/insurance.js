import request from '@/utils/request'

export function list() {
  return request({
    url: '/insurance/list',
    method: 'get'
  })
}

export function saveOrUpdate(data) {
  return request({
    url: '/insurance/saveOrUpdate',
    method: 'post',
    data
  })
}

export function del(id) {
  return request({
    url: '/insurance/' + id,
    method: 'delete'
  })
}


export function query(data) {
  return request({
    url: '/insurance/query',
    method: 'post',
    data
  })
}
