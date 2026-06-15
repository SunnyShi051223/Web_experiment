package com.web1.service.impl;

import com.web1.entity.Article;
import com.web1.mapper.ArticleMapper;
import com.web1.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ArticleServiceImpl implements ArticleService {

    @Autowired
    private ArticleMapper articleMapper;

    /**
     * 获取文章列表
     * 管理员看全部，普通用户只看自己的
     */
    @Override
    public Map<String, Object> getArticleList(int page, int pageSize, String keyword, Long userId, boolean isAdmin) {
        Map<String, Object> result = new HashMap<>();
        int offset = (page - 1) * pageSize;

        List<Article> list;
        int total;

        if (isAdmin) {
            // 管理员看全部
            if (keyword != null && !keyword.trim().isEmpty()) {
                list = articleMapper.findByKeyword(keyword.trim(), offset, pageSize);
                total = articleMapper.countByKeyword(keyword.trim());
            } else {
                list = articleMapper.findByPage(offset, pageSize);
                total = articleMapper.count();
            }
        } else {
            // 普通用户只看自己的文章
            list = articleMapper.findByUserId(userId, offset, pageSize);
            total = articleMapper.countByUserId(userId);
        }

        result.put("list", list);
        result.put("total", total);
        result.put("page", page);
        result.put("pageSize", pageSize);
        return result;
    }

    @Override
    public boolean addArticle(Article article) {
        return articleMapper.insert(article) > 0;
    }

    @Override
    public boolean updateArticle(Article article) {
        return articleMapper.update(article) > 0;
    }

    @Override
    public boolean deleteArticle(Long id) {
        return articleMapper.deleteById(id) > 0;
    }
}
