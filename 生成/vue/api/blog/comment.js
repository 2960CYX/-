import request from '@/utils/request'

// 查询评论(别名: cmt)列表
export function listComment(query) {
  return request({
    url: '/blog/comment/list',
    method: 'get',
    params: query
  })
}

// 查询评论(别名: cmt)详细
export function getComment(commentId) {
  return request({
    url: '/blog/comment/' + commentId,
    method: 'get'
  })
}

// 新增评论(别名: cmt)
export function addComment(data) {
  return request({
    url: '/blog/comment',
    method: 'post',
    data: data
  })
}

// 修改评论(别名: cmt)
export function updateComment(data) {
  return request({
    url: '/blog/comment',
    method: 'put',
    data: data
  })
}

// 删除评论(别名: cmt)
export function delComment(commentId) {
  return request({
    url: '/blog/comment/' + commentId,
    method: 'delete'
  })
}
