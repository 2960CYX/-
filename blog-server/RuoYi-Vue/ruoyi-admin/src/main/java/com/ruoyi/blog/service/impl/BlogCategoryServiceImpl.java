package com.ruoyi.blog.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.blog.mapper.BlogCategoryMapper;
import com.ruoyi.blog.domain.BlogCategory;
import com.ruoyi.blog.service.IBlogCategoryService;

/**
 * 博客分类(别名: cate)Service业务层处理
 * 
 * @author cyx
 * @date 2025-10-31
 */
@Service
public class BlogCategoryServiceImpl implements IBlogCategoryService 
{
    @Autowired
    private BlogCategoryMapper blogCategoryMapper;

    /**
     * 查询博客分类(别名: cate)
     * 
     * @param categoryId 博客分类(别名: cate)主键
     * @return 博客分类(别名: cate)
     */
    @Override
    public BlogCategory selectBlogCategoryByCategoryId(String categoryId)
    {
        return blogCategoryMapper.selectBlogCategoryByCategoryId(categoryId);
    }

    /**
     * 查询博客分类(别名: cate)列表
     * 
     * @param blogCategory 博客分类(别名: cate)
     * @return 博客分类(别名: cate)
     */
    @Override
    public List<BlogCategory> selectBlogCategoryList(BlogCategory blogCategory)
    {
        return blogCategoryMapper.selectBlogCategoryList(blogCategory);
    }

    /**
     * 新增博客分类(别名: cate)
     * 
     * @param blogCategory 博客分类(别名: cate)
     * @return 结果
     */
    @Override
    public int insertBlogCategory(BlogCategory blogCategory)
    {
        return blogCategoryMapper.insertBlogCategory(blogCategory);
    }

    /**
     * 修改博客分类(别名: cate)
     * 
     * @param blogCategory 博客分类(别名: cate)
     * @return 结果
     */
    @Override
    public int updateBlogCategory(BlogCategory blogCategory)
    {
        return blogCategoryMapper.updateBlogCategory(blogCategory);
    }

    /**
     * 批量删除博客分类(别名: cate)
     * 
     * @param categoryIds 需要删除的博客分类(别名: cate)主键
     * @return 结果
     */
    @Override
    public int deleteBlogCategoryByCategoryIds(String[] categoryIds)
    {
        return blogCategoryMapper.deleteBlogCategoryByCategoryIds(categoryIds);
    }

    /**
     * 删除博客分类(别名: cate)信息
     * 
     * @param categoryId 博客分类(别名: cate)主键
     * @return 结果
     */
    @Override
    public int deleteBlogCategoryByCategoryId(String categoryId)
    {
        return blogCategoryMapper.deleteBlogCategoryByCategoryId(categoryId);
    }
}
