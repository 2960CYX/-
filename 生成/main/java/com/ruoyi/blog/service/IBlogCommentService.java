package com.ruoyi.blog.service;

import java.util.List;
import com.ruoyi.blog.domain.BlogComment;

/**
 * 评论(别名: cmt)Service接口
 * 
 * @author cyx
 * @date 2025-10-31
 */
public interface IBlogCommentService 
{
    /**
     * 查询评论(别名: cmt)
     * 
     * @param commentId 评论(别名: cmt)主键
     * @return 评论(别名: cmt)
     */
    public BlogComment selectBlogCommentByCommentId(String commentId);

    /**
     * 查询评论(别名: cmt)列表
     * 
     * @param blogComment 评论(别名: cmt)
     * @return 评论(别名: cmt)集合
     */
    public List<BlogComment> selectBlogCommentList(BlogComment blogComment);

    /**
     * 新增评论(别名: cmt)
     * 
     * @param blogComment 评论(别名: cmt)
     * @return 结果
     */
    public int insertBlogComment(BlogComment blogComment);

    /**
     * 修改评论(别名: cmt)
     * 
     * @param blogComment 评论(别名: cmt)
     * @return 结果
     */
    public int updateBlogComment(BlogComment blogComment);

    /**
     * 批量删除评论(别名: cmt)
     * 
     * @param commentIds 需要删除的评论(别名: cmt)主键集合
     * @return 结果
     */
    public int deleteBlogCommentByCommentIds(String[] commentIds);

    /**
     * 删除评论(别名: cmt)信息
     * 
     * @param commentId 评论(别名: cmt)主键
     * @return 结果
     */
    public int deleteBlogCommentByCommentId(String commentId);
}
