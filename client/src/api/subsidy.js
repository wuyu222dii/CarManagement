import request from '@/util/request'

export function subsudyList() {
  return request({
    url: '/subsidy/list',
    method: 'get'
  })
}

export function saveOrUpdate(data) {
  return request({
    url: '/subsidy/saveOrUpdate',
    method: 'post',
    data
  })
}

export function del(id) {
  return request({
    url: '/subsidy/' + id,
    method: 'delete'
  })
}


export function query(data) {
  return request({
    url: '/subsidy/query',
    method: 'post',
    data
  })
}
