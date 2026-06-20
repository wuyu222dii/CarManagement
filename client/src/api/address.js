import request from '@/util/request'

export function myAddress() {
  return request({
    url: '/address/myAddress',
    method: 'get'
  })
}


export function updateAddress(data) {
  return request({
    url: '/address',
    method: 'put',
    data
  })
}

export function setIsDefault(data) {
  return request({
    url: '/address/setIsDefault',
    method: 'post',
    data
  })
}

export function addAddress(data) {
  return request({
    url: '/address',
    method: 'post',
    data
  })
}

export function delAddress(id) {
  return request({
    url: '/address/' + id,
    method: 'delete'
  })
}
