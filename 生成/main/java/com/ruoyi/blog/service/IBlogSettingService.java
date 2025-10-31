package com.ruoyi.blog.service;

import java.util.List;
import com.ruoyi.blog.domain.BlogSetting;

/**
 * 站点配置(别名: conf)Service接口
 * 
 * @author cyx
 * @date 2025-10-31
 */
public interface IBlogSettingService 
{
    /**
     * 查询站点配置(别名: conf)
     * 
     * @param settingId 站点配置(别名: conf)主键
     * @return 站点配置(别名: conf)
     */
    public BlogSetting selectBlogSettingBySettingId(String settingId);

    /**
     * 查询站点配置(别名: conf)列表
     * 
     * @param blogSetting 站点配置(别名: conf)
     * @return 站点配置(别名: conf)集合
     */
    public List<BlogSetting> selectBlogSettingList(BlogSetting blogSetting);

    /**
     * 新增站点配置(别名: conf)
     * 
     * @param blogSetting 站点配置(别名: conf)
     * @return 结果
     */
    public int insertBlogSetting(BlogSetting blogSetting);

    /**
     * 修改站点配置(别名: conf)
     * 
     * @param blogSetting 站点配置(别名: conf)
     * @return 结果
     */
    public int updateBlogSetting(BlogSetting blogSetting);

    /**
     * 批量删除站点配置(别名: conf)
     * 
     * @param settingIds 需要删除的站点配置(别名: conf)主键集合
     * @return 结果
     */
    public int deleteBlogSettingBySettingIds(String[] settingIds);

    /**
     * 删除站点配置(别名: conf)信息
     * 
     * @param settingId 站点配置(别名: conf)主键
     * @return 结果
     */
    public int deleteBlogSettingBySettingId(String settingId);
}
