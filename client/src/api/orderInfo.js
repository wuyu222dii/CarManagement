import request from '@/util/request'

export function buy(data) {
  return request({
    url: '/orderInfo/buy',
    method: 'post',
    data: data
  })
}


export function queryByOrderId(id) {
  return request({
    url: '/orderInfo/queryByOrderId/' + id,
    method: 'get'
  })
}

export function generateContract(params){
  return request({
    url: '/orderInfo/generateContract',
    method: 'post',
    data: params
  })
}
