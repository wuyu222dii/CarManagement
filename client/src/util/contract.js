/**
 * 统一合同 docx 访问地址（兼容库里存的绝对 URL）
 */
export function normalizeContractUrl(url) {
  if (!url) {
    return ''
  }
  if (url.startsWith('/api/contract/') || url.startsWith('/contract/')) {
    return url
  }
  try {
    const parsed = new URL(url)
    if (parsed.pathname.startsWith('/api/contract/')) {
      return parsed.pathname
    }
    if (parsed.pathname.startsWith('/contract/')) {
      return parsed.pathname
    }
  } catch (e) {
    // 非 URL 字符串，原样返回
  }
  return url
}
