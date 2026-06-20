import request from '@/utils/request'

export function list(params) {
  return request({
    url: '/order/list',
    method: 'get',
    params: params
  })
}

export function update(data) {
  return request({
    url: '/order',
    method: 'put',
    data
  })
}

export function del(id) {
  return request({
    url: '/order/' + id,
    method: 'delete'
  })
}


export function add(data) {
  return request({
    url: '/order',
    method: 'post',
    data
  })
}

export function query(data) {
  return request({
    url: '/order/query',
    method: 'post',
    data
  })
}


export function changeStatus(data) {
  return request({
    url: '/order/changeStatus',
    method: 'post',
    data
  })
}
