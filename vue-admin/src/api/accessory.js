import request from '@/utils/request'

export function list() {
  return request({
    url: '/accessory/list',
    method: 'get'
  })
}

export function saveOrUpdate(data) {
  return request({
    url: '/accessory/saveOrUpdate',
    method: 'post',
    data
  })
}

export function del(id) {
  return request({
    url: '/accessory/' + id,
    method: 'delete'
  })
}


export function query(data) {
  return request({
    url: '/accessory/query',
    method: 'post',
    data
  })
}
