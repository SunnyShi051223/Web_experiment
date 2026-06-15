package com.web1.service;

import java.util.Map;

public interface UserService {
    Map<String, Object> register(String username, String password, String email, String birthday, String avatar);
    Map<String, Object> login(String username, String password);
    Map<String, Object> updatePassword(String username, String oldPassword, String newPassword);
    Map<String, Object> getUserList(int page, int pageSize, String keyword, Long userId, boolean isAdmin);
    boolean updateProfile(Long id, String email, String birthday, String avatar);
    boolean deleteUser(Long id);
}
