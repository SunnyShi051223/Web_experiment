package com.web1.controller;

import com.web1.common.Result;
import com.web1.entity.Article;
import com.web1.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 文章控制器 - 接收前端请求，调用ArticleService完成业务
 */
@RestController
@RequestMapping("/api/article")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    /** 文章列表（分页） - 管理员看全部，普通用户看自己的 */
    @GetMapping("/list")
    public Result<?> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam Long userId,
            @RequestParam(defaultValue = "user") String role) {
        boolean isAdmin = "admin".equals(role);
        return Result.success(articleService.getArticleList(page, pageSize, keyword, userId, isAdmin));
    }

    /** 新增文章 */
    @PostMapping("/add")
    public Result<?> add(@RequestBody Article article) {
        return articleService.addArticle(article) ? Result.success("新增成功") : Result.error("新增失败");
    }

    /** 更新文章 */
    @PutMapping("/update")
    public Result<?> update(@RequestBody Article article) {
        return articleService.updateArticle(article) ? Result.success("更新成功") : Result.error("更新失败");
    }

    /** 删除文章 */
    @DeleteMapping("/delete")
    public Result<?> delete(@RequestParam Long id) {
        return articleService.deleteArticle(id) ? Result.success("删除成功") : Result.error("删除失败");
    }
}
