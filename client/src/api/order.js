import request from '@/util/request'

export function list(params) {
  return request({
    url: '/order/orderList',
    method: 'get',
    params
  })
}

export function changeStatus(data) {
  return request({
    url: '/order/userChangeStatus',
    method: 'post',
    data
  })
}
