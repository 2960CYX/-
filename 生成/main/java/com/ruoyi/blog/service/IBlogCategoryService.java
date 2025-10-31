package com.ruoyi.blog.service;

import java.util.List;
import com.ruoyi.blog.domain.BlogCategory;

/**
 * 博客分类(别名: cate)Service接口
 * 
 * @author cyx
 * @date 2025-10-31
 */
public interface IBlogCategoryService 
{
    /**
     * 查询博客分类(别名: cate)
     * 
     * @param categoryId 博客分类(别名: cate)主键
     * @return 博客分类(别名: cate)
     */
    public BlogCategory selectBlogCategoryByCategoryId(String categoryId);

    /**
     * 查询博客分类(别名: cate)列表
     * 
     * @param blogCategory 博客分类(别名: cate)
     * @return 博客分类(别名: cate)集合
     */
    public List<BlogCategory> selectBlogCategoryList(BlogCategory blogCategory);

    /**
     * 新增博客分类(别名: cate)
     * 
     * @param blogCategory 博客分类(别名: cate)
     * @return 结果
     */
    public int insertBlogCategory(BlogCategory blogCategory);

    /**
     * 修改博客分类(别名: cate)
     * 
     * @param blogCategory 博客分类(别名: cate)
     * @return 结果
     */
    public int updateBlogCategory(BlogCategory blogCategory);

    /**
     * 批量删除博客分类(别名: cate)
     * 
     * @param categoryIds 需要删除的博客分类(别名: cate)主键集合
     * @return 结果
     */
    public int deleteBlogCategoryByCategoryIds(String[] categoryIds);

    /**
     * 删除博客分类(别名: cate)信息
     * 
     * @param categoryId 博客分类(别名: cate)主键
     * @return 结果
     */
    public int deleteBlogCategoryByCategoryId(String categoryId);
}
