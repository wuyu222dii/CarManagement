import request from '@/util/request'

export function getCommentByCarId(id) {
  return request({
    url: '/comment/getCommentByCarId/' + id,
    method: 'get'
  })
}


export function submitComment(data) {
  return request({
    url: '/comment/submitComment',
    method: 'post',
    data
  })
}
