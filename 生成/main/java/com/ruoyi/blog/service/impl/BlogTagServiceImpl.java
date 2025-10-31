package com.ruoyi.blog.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.blog.mapper.BlogTagMapper;
import com.ruoyi.blog.domain.BlogTag;
import com.ruoyi.blog.service.IBlogTagService;

/**
 * 博客标签(别名: tag)Service业务层处理
 * 
 * @author cyx
 * @date 2025-10-31
 */
@Service
public class BlogTagServiceImpl implements IBlogTagService 
{
    @Autowired
    private BlogTagMapper blogTagMapper;

    /**
     * 查询博客标签(别名: tag)
     * 
     * @param tagId 博客标签(别名: tag)主键
     * @return 博客标签(别名: tag)
     */
    @Override
    public BlogTag selectBlogTagByTagId(String tagId)
    {
        return blogTagMapper.selectBlogTagByTagId(tagId);
    }

    /**
     * 查询博客标签(别名: tag)列表
     * 
     * @param blogTag 博客标签(别名: tag)
     * @return 博客标签(别名: tag)
     */
    @Override
    public List<BlogTag> selectBlogTagList(BlogTag blogTag)
    {
        return blogTagMapper.selectBlogTagList(blogTag);
    }

    /**
     * 新增博客标签(别名: tag)
     * 
     * @param blogTag 博客标签(别名: tag)
     * @return 结果
     */
    @Override
    public int insertBlogTag(BlogTag blogTag)
    {
        return blogTagMapper.insertBlogTag(blogTag);
    }

    /**
     * 修改博客标签(别名: tag)
     * 
     * @param blogTag 博客标签(别名: tag)
     * @return 结果
     */
    @Override
    public int updateBlogTag(BlogTag blogTag)
    {
        return blogTagMapper.updateBlogTag(blogTag);
    }

    /**
     * 批量删除博客标签(别名: tag)
     * 
     * @param tagIds 需要删除的博客标签(别名: tag)主键
     * @return 结果
     */
    @Override
    public int deleteBlogTagByTagIds(String[] tagIds)
    {
        return blogTagMapper.deleteBlogTagByTagIds(tagIds);
    }

    /**
     * 删除博客标签(别名: tag)信息
     * 
     * @param tagId 博客标签(别名: tag)主键
     * @return 结果
     */
    @Override
    public int deleteBlogTagByTagId(String tagId)
    {
        return blogTagMapper.deleteBlogTagByTagId(tagId);
    }
}
