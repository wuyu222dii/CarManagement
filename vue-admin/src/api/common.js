import request from "@/utils/request";

export function analysis() {
  return request({
    url: '/common/analysis',
    method: 'get'
  })
}
