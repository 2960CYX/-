import request from '@/utils/request'

// 查询站点配置(别名: conf)列表
export function listSetting(query) {
  return request({
    url: '/blog/setting/list',
    method: 'get',
    params: query
  })
}

// 查询站点配置(别名: conf)详细
export function getSetting(settingId) {
  return request({
    url: '/blog/setting/' + settingId,
    method: 'get'
  })
}

// 新增站点配置(别名: conf)
export function addSetting(data) {
  return request({
    url: '/blog/setting',
    method: 'post',
    data: data
  })
}

// 修改站点配置(别名: conf)
export function updateSetting(data) {
  return request({
    url: '/blog/setting',
    method: 'put',
    data: data
  })
}

// 删除站点配置(别名: conf)
export function delSetting(settingId) {
  return request({
    url: '/blog/setting/' + settingId,
    method: 'delete'
  })
}
