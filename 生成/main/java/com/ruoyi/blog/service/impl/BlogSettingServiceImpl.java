package com.ruoyi.blog.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.blog.mapper.BlogSettingMapper;
import com.ruoyi.blog.domain.BlogSetting;
import com.ruoyi.blog.service.IBlogSettingService;

/**
 * 站点配置(别名: conf)Service业务层处理
 * 
 * @author cyx
 * @date 2025-10-31
 */
@Service
public class BlogSettingServiceImpl implements IBlogSettingService 
{
    @Autowired
    private BlogSettingMapper blogSettingMapper;

    /**
     * 查询站点配置(别名: conf)
     * 
     * @param settingId 站点配置(别名: conf)主键
     * @return 站点配置(别名: conf)
     */
    @Override
    public BlogSetting selectBlogSettingBySettingId(String settingId)
    {
        return blogSettingMapper.selectBlogSettingBySettingId(settingId);
    }

    /**
     * 查询站点配置(别名: conf)列表
     * 
     * @param blogSetting 站点配置(别名: conf)
     * @return 站点配置(别名: conf)
     */
    @Override
    public List<BlogSetting> selectBlogSettingList(BlogSetting blogSetting)
    {
        return blogSettingMapper.selectBlogSettingList(blogSetting);
    }

    /**
     * 新增站点配置(别名: conf)
     * 
     * @param blogSetting 站点配置(别名: conf)
     * @return 结果
     */
    @Override
    public int insertBlogSetting(BlogSetting blogSetting)
    {
        return blogSettingMapper.insertBlogSetting(blogSetting);
    }

    /**
     * 修改站点配置(别名: conf)
     * 
     * @param blogSetting 站点配置(别名: conf)
     * @return 结果
     */
    @Override
    public int updateBlogSetting(BlogSetting blogSetting)
    {
        return blogSettingMapper.updateBlogSetting(blogSetting);
    }

    /**
     * 批量删除站点配置(别名: conf)
     * 
     * @param settingIds 需要删除的站点配置(别名: conf)主键
     * @return 结果
     */
    @Override
    public int deleteBlogSettingBySettingIds(String[] settingIds)
    {
        return blogSettingMapper.deleteBlogSettingBySettingIds(settingIds);
    }

    /**
     * 删除站点配置(别名: conf)信息
     * 
     * @param settingId 站点配置(别名: conf)主键
     * @return 结果
     */
    @Override
    public int deleteBlogSettingBySettingId(String settingId)
    {
        return blogSettingMapper.deleteBlogSettingBySettingId(settingId);
    }
}
