import request from '@/util/request'

export function carList() {
  return request({
    url: '/car/list',
    method: 'get'
  })
}
