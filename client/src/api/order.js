import request from '@/util/request'

export function list(status) {
  return request({
    url: '/order/orderList',
    method: 'get',
    params: status
  })
}

export function changeStatus(data) {
  return request({
    url: '/order/changeStatus',
    method: 'post',
    data: data
  })
}
