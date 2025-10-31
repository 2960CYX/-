package com.ruoyi.blog.service;

import java.util.List;
import com.ruoyi.blog.domain.BlogTag;

/**
 * 博客标签(别名: tag)Service接口
 * 
 * @author cyx
 * @date 2025-10-31
 */
public interface IBlogTagService 
{
    /**
     * 查询博客标签(别名: tag)
     * 
     * @param tagId 博客标签(别名: tag)主键
     * @return 博客标签(别名: tag)
     */
    public BlogTag selectBlogTagByTagId(String tagId);

    /**
     * 查询博客标签(别名: tag)列表
     * 
     * @param blogTag 博客标签(别名: tag)
     * @return 博客标签(别名: tag)集合
     */
    public List<BlogTag> selectBlogTagList(BlogTag blogTag);

    /**
     * 新增博客标签(别名: tag)
     * 
     * @param blogTag 博客标签(别名: tag)
     * @return 结果
     */
    public int insertBlogTag(BlogTag blogTag);

    /**
     * 修改博客标签(别名: tag)
     * 
     * @param blogTag 博客标签(别名: tag)
     * @return 结果
     */
    public int updateBlogTag(BlogTag blogTag);

    /**
     * 批量删除博客标签(别名: tag)
     * 
     * @param tagIds 需要删除的博客标签(别名: tag)主键集合
     * @return 结果
     */
    public int deleteBlogTagByTagIds(String[] tagIds);

    /**
     * 删除博客标签(别名: tag)信息
     * 
     * @param tagId 博客标签(别名: tag)主键
     * @return 结果
     */
    public int deleteBlogTagByTagId(String tagId);
}
