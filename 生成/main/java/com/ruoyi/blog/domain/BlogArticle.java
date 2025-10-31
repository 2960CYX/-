package com.ruoyi.blog.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 博客文章(别名: art)对象 blog_article
 * 
 * @author cyx
 * @date 2025-10-31
 */
public class BlogArticle extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 文章ID */
    private String articleId;

    /** 标题 */
    @Excel(name = "标题")
    private String title;

    /** URL 别名 */
    @Excel(name = "URL 别名")
    private String alias;

    /** 分类ID */
    @Excel(name = "分类ID")
    private String categoryId;

    /** 封面图地址 */
    @Excel(name = "封面图地址")
    private String coverUrl;

    /** 摘要 */
    @Excel(name = "摘要")
    private String summary;

    /** Markdown 内容 */
    @Excel(name = "Markdown 内容")
    private String contentMd;

    /** 渲染后的 HTML */
    @Excel(name = "渲染后的 HTML")
    private String contentHtml;

    /** 发布状态(0草稿1发布2下线) */
    @Excel(name = "发布状态(0草稿1发布2下线)")
    private String status;

    /** 允许评论(0否1是) */
    @Excel(name = "允许评论(0否1是)")
    private String allowComment;

    /** 浏览量 */
    @Excel(name = "浏览量")
    private String viewCount;

    /** 发布时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "发布时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date publishTime;

    /** 创建人 */
    @Excel(name = "创建人")
    private Long createdBy;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createdTime;

    /** 更新人 */
    @Excel(name = "更新人")
    private Long updatedBy;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date updatedTime;

    public void setArticleId(String articleId) 
    {
        this.articleId = articleId;
    }

    public String getArticleId() 
    {
        return articleId;
    }

    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }

    public void setAlias(String alias) 
    {
        this.alias = alias;
    }

    public String getAlias() 
    {
        return alias;
    }

    public void setCategoryId(String categoryId) 
    {
        this.categoryId = categoryId;
    }

    public String getCategoryId() 
    {
        return categoryId;
    }

    public void setCoverUrl(String coverUrl) 
    {
        this.coverUrl = coverUrl;
    }

    public String getCoverUrl() 
    {
        return coverUrl;
    }

    public void setSummary(String summary) 
    {
        this.summary = summary;
    }

    public String getSummary() 
    {
        return summary;
    }

    public void setContentMd(String contentMd) 
    {
        this.contentMd = contentMd;
    }

    public String getContentMd() 
    {
        return contentMd;
    }

    public void setContentHtml(String contentHtml) 
    {
        this.contentHtml = contentHtml;
    }

    public String getContentHtml() 
    {
        return contentHtml;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setAllowComment(String allowComment) 
    {
        this.allowComment = allowComment;
    }

    public String getAllowComment() 
    {
        return allowComment;
    }

    public void setViewCount(String viewCount) 
    {
        this.viewCount = viewCount;
    }

    public String getViewCount() 
    {
        return viewCount;
    }

    public void setPublishTime(Date publishTime) 
    {
        this.publishTime = publishTime;
    }

    public Date getPublishTime() 
    {
        return publishTime;
    }

    public void setCreatedBy(Long createdBy) 
    {
        this.createdBy = createdBy;
    }

    public Long getCreatedBy() 
    {
        return createdBy;
    }

    public void setCreatedTime(Date createdTime) 
    {
        this.createdTime = createdTime;
    }

    public Date getCreatedTime() 
    {
        return createdTime;
    }

    public void setUpdatedBy(Long updatedBy) 
    {
        this.updatedBy = updatedBy;
    }

    public Long getUpdatedBy() 
    {
        return updatedBy;
    }

    public void setUpdatedTime(Date updatedTime) 
    {
        this.updatedTime = updatedTime;
    }

    public Date getUpdatedTime() 
    {
        return updatedTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("articleId", getArticleId())
            .append("title", getTitle())
            .append("alias", getAlias())
            .append("categoryId", getCategoryId())
            .append("coverUrl", getCoverUrl())
            .append("summary", getSummary())
            .append("contentMd", getContentMd())
            .append("contentHtml", getContentHtml())
            .append("status", getStatus())
            .append("allowComment", getAllowComment())
            .append("viewCount", getViewCount())
            .append("publishTime", getPublishTime())
            .append("createdBy", getCreatedBy())
            .append("createdTime", getCreatedTime())
            .append("updatedBy", getUpdatedBy())
            .append("updatedTime", getUpdatedTime())
            .append("remark", getRemark())
            .toString();
    }
}
