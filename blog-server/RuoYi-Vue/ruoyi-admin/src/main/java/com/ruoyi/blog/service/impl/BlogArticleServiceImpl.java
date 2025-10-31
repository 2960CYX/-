package com.ruoyi.blog.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.blog.mapper.BlogArticleMapper;
import com.ruoyi.blog.domain.BlogArticle;
import com.ruoyi.blog.service.IBlogArticleService;

/**
 * 博客文章(别名: art)Service业务层处理
 * 
 * @author cyx
 * @date 2025-10-31
 */
@Service
public class BlogArticleServiceImpl implements IBlogArticleService 
{
    @Autowired
    private BlogArticleMapper blogArticleMapper;

    /**
     * 查询博客文章(别名: art)
     * 
     * @param articleId 博客文章(别名: art)主键
     * @return 博客文章(别名: art)
     */
    @Override
    public BlogArticle selectBlogArticleByArticleId(String articleId)
    {
        return blogArticleMapper.selectBlogArticleByArticleId(articleId);
    }

    /**
     * 查询博客文章(别名: art)列表
     * 
     * @param blogArticle 博客文章(别名: art)
     * @return 博客文章(别名: art)
     */
    @Override
    public List<BlogArticle> selectBlogArticleList(BlogArticle blogArticle)
    {
        return blogArticleMapper.selectBlogArticleList(blogArticle);
    }

    /**
     * 新增博客文章(别名: art)
     * 
     * @param blogArticle 博客文章(别名: art)
     * @return 结果
     */
    @Override
    public int insertBlogArticle(BlogArticle blogArticle)
    {
        return blogArticleMapper.insertBlogArticle(blogArticle);
    }

    /**
     * 修改博客文章(别名: art)
     * 
     * @param blogArticle 博客文章(别名: art)
     * @return 结果
     */
    @Override
    public int updateBlogArticle(BlogArticle blogArticle)
    {
        return blogArticleMapper.updateBlogArticle(blogArticle);
    }

    /**
     * 批量删除博客文章(别名: art)
     * 
     * @param articleIds 需要删除的博客文章(别名: art)主键
     * @return 结果
     */
    @Override
    public int deleteBlogArticleByArticleIds(String[] articleIds)
    {
        return blogArticleMapper.deleteBlogArticleByArticleIds(articleIds);
    }

    /**
     * 删除博客文章(别名: art)信息
     * 
     * @param articleId 博客文章(别名: art)主键
     * @return 结果
     */
    @Override
    public int deleteBlogArticleByArticleId(String articleId)
    {
        return blogArticleMapper.deleteBlogArticleByArticleId(articleId);
    }
}
