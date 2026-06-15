package com.web1.service;

import com.web1.entity.Article;
import java.util.Map;

public interface ArticleService {
    Map<String, Object> getArticleList(int page, int pageSize, String keyword, Long userId, boolean isAdmin);
    boolean addArticle(Article article);
    boolean updateArticle(Article article);
    boolean deleteArticle(Long id);
}
