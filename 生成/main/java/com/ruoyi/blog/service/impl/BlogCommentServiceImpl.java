package com.ruoyi.blog.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.blog.mapper.BlogCommentMapper;
import com.ruoyi.blog.domain.BlogComment;
import com.ruoyi.blog.service.IBlogCommentService;

/**
 * 评论(别名: cmt)Service业务层处理
 * 
 * @author cyx
 * @date 2025-10-31
 */
@Service
public class BlogCommentServiceImpl implements IBlogCommentService 
{
    @Autowired
    private BlogCommentMapper blogCommentMapper;

    /**
     * 查询评论(别名: cmt)
     * 
     * @param commentId 评论(别名: cmt)主键
     * @return 评论(别名: cmt)
     */
    @Override
    public BlogComment selectBlogCommentByCommentId(String commentId)
    {
        return blogCommentMapper.selectBlogCommentByCommentId(commentId);
    }

    /**
     * 查询评论(别名: cmt)列表
     * 
     * @param blogComment 评论(别名: cmt)
     * @return 评论(别名: cmt)
     */
    @Override
    public List<BlogComment> selectBlogCommentList(BlogComment blogComment)
    {
        return blogCommentMapper.selectBlogCommentList(blogComment);
    }

    /**
     * 新增评论(别名: cmt)
     * 
     * @param blogComment 评论(别名: cmt)
     * @return 结果
     */
    @Override
    public int insertBlogComment(BlogComment blogComment)
    {
        return blogCommentMapper.insertBlogComment(blogComment);
    }

    /**
     * 修改评论(别名: cmt)
     * 
     * @param blogComment 评论(别名: cmt)
     * @return 结果
     */
    @Override
    public int updateBlogComment(BlogComment blogComment)
    {
        return blogCommentMapper.updateBlogComment(blogComment);
    }

    /**
     * 批量删除评论(别名: cmt)
     * 
     * @param commentIds 需要删除的评论(别名: cmt)主键
     * @return 结果
     */
    @Override
    public int deleteBlogCommentByCommentIds(String[] commentIds)
    {
        return blogCommentMapper.deleteBlogCommentByCommentIds(commentIds);
    }

    /**
     * 删除评论(别名: cmt)信息
     * 
     * @param commentId 评论(别名: cmt)主键
     * @return 结果
     */
    @Override
    public int deleteBlogCommentByCommentId(String commentId)
    {
        return blogCommentMapper.deleteBlogCommentByCommentId(commentId);
    }
}
