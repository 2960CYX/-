package com.ruoyi.blog.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.blog.domain.BlogSetting;
import com.ruoyi.blog.service.IBlogSettingService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 站点配置(别名: conf)Controller
 * 
 * @author cyx
 * @date 2025-10-31
 */
@RestController
@RequestMapping("/blog/setting")
public class BlogSettingController extends BaseController
{
    @Autowired
    private IBlogSettingService blogSettingService;

    /**
     * 查询站点配置(别名: conf)列表
     */
    @PreAuthorize("@ss.hasPermi('blog:setting:list')")
    @GetMapping("/list")
    public TableDataInfo list(BlogSetting blogSetting)
    {
        startPage();
        List<BlogSetting> list = blogSettingService.selectBlogSettingList(blogSetting);
        return getDataTable(list);
    }

    /**
     * 导出站点配置(别名: conf)列表
     */
    @PreAuthorize("@ss.hasPermi('blog:setting:export')")
    @Log(title = "站点配置(别名: conf)", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BlogSetting blogSetting)
    {
        List<BlogSetting> list = blogSettingService.selectBlogSettingList(blogSetting);
        ExcelUtil<BlogSetting> util = new ExcelUtil<BlogSetting>(BlogSetting.class);
        util.exportExcel(response, list, "站点配置(别名: conf)数据");
    }

    /**
     * 获取站点配置(别名: conf)详细信息
     */
    @PreAuthorize("@ss.hasPermi('blog:setting:query')")
    @GetMapping(value = "/{settingId}")
    public AjaxResult getInfo(@PathVariable("settingId") String settingId)
    {
        return success(blogSettingService.selectBlogSettingBySettingId(settingId));
    }

    /**
     * 新增站点配置(别名: conf)
     */
    @PreAuthorize("@ss.hasPermi('blog:setting:add')")
    @Log(title = "站点配置(别名: conf)", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BlogSetting blogSetting)
    {
        return toAjax(blogSettingService.insertBlogSetting(blogSetting));
    }

    /**
     * 修改站点配置(别名: conf)
     */
    @PreAuthorize("@ss.hasPermi('blog:setting:edit')")
    @Log(title = "站点配置(别名: conf)", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BlogSetting blogSetting)
    {
        return toAjax(blogSettingService.updateBlogSetting(blogSetting));
    }

    /**
     * 删除站点配置(别名: conf)
     */
    @PreAuthorize("@ss.hasPermi('blog:setting:remove')")
    @Log(title = "站点配置(别名: conf)", businessType = BusinessType.DELETE)
	@DeleteMapping("/{settingIds}")
    public AjaxResult remove(@PathVariable String[] settingIds)
    {
        return toAjax(blogSettingService.deleteBlogSettingBySettingIds(settingIds));
    }
}
