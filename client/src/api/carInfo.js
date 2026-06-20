import request from '@/util/request'

export function carList(name) {
  return request({
    url: '/car/list?name='+name,
    method: 'get'
  })
}

export function carInfoList() {
  return request({
    url: '/carInfo/list',
    method: 'get'
  })
}


export function queryByCarId(id) {
  return request({
    url: '/carInfo/queryByCarId/' + id,
    method: 'get'
  })
}


export function queryById(id) {
  return request({
    url: '/carInfo/' + id,
    method: 'get'
  })
}
