package com.ruoyi.blog.mapper;

import java.util.List;
import com.ruoyi.blog.domain.BlogArticle;

/**
 * 博客文章(别名: art)Mapper接口
 * 
 * @author cyx
 * @date 2025-10-31
 */
public interface BlogArticleMapper 
{
    /**
     * 查询博客文章(别名: art)
     * 
     * @param articleId 博客文章(别名: art)主键
     * @return 博客文章(别名: art)
     */
    public BlogArticle selectBlogArticleByArticleId(String articleId);

    /**
     * 查询博客文章(别名: art)列表
     * 
     * @param blogArticle 博客文章(别名: art)
     * @return 博客文章(别名: art)集合
     */
    public List<BlogArticle> selectBlogArticleList(BlogArticle blogArticle);

    /**
     * 新增博客文章(别名: art)
     * 
     * @param blogArticle 博客文章(别名: art)
     * @return 结果
     */
    public int insertBlogArticle(BlogArticle blogArticle);

    /**
     * 修改博客文章(别名: art)
     * 
     * @param blogArticle 博客文章(别名: art)
     * @return 结果
     */
    public int updateBlogArticle(BlogArticle blogArticle);

    /**
     * 删除博客文章(别名: art)
     * 
     * @param articleId 博客文章(别名: art)主键
     * @return 结果
     */
    public int deleteBlogArticleByArticleId(String articleId);

    /**
     * 批量删除博客文章(别名: art)
     * 
     * @param articleIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBlogArticleByArticleIds(String[] articleIds);
}
