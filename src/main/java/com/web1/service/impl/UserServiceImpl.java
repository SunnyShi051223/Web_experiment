package com.web1.service.impl;

import com.web1.entity.User;
import com.web1.mapper.UserMapper;
import com.web1.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    private UserMapper userMapper;

    /** 用户注册 */
    @Override
    public Map<String, Object> register(String username, String password, String email, String birthday, String avatar) {
        log.info("=== Service.register() 被调用，用户名：{}", username);
        Map<String, Object> result = new HashMap<>();

        if (username == null || username.trim().isEmpty()) {
            result.put("success", false);
            result.put("message", "用户名不能为空");
            return result;
        }
        if (password == null || password.trim().isEmpty()) {
            result.put("success", false);
            result.put("message", "密码不能为空");
            return result;
        }

        // 检查用户名是否已存在
        User existing = userMapper.findByUsername(username.trim());
        if (existing != null) {
            result.put("success", false);
            result.put("message", "用户名已存在");
            return result;
        }

        User user = new User();
        user.setUsername(username.trim());
        user.setPassword(password);
        user.setEmail(email);
        user.setBirthday(birthday);
        user.setAvatar(avatar != null && !avatar.isEmpty()
            ? avatar
            : "https://cube.elemecdn.com/0/88/03b0d39583f48206768a7534e55bcpng.png");
        user.setRole("user");

        int rows = userMapper.insert(user);
        result.put("success", rows > 0);
        result.put("message", rows > 0 ? "注册成功" : "注册失败");
        return result;
    }

    /** 用户登录 */
    @Override
    public Map<String, Object> login(String username, String password) {
        log.info("=== Service.login() 被调用，用户名：{}", username);
        Map<String, Object> result = new HashMap<>();

        if (username == null || username.trim().isEmpty()) {
            result.put("success", false);
            result.put("message", "用户名不能为空");
            return result;
        }

        User user = userMapper.findByUsername(username.trim());
        if (user == null) {
            result.put("success", false);
            result.put("message", "用户不存在");
            return result;
        }
        if (!password.equals(user.getPassword())) {
            result.put("success", false);
            result.put("message", "密码错误");
            return result;
        }

        // 返回用户信息（不含密码）
        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("id", user.getId());
        userInfo.put("username", user.getUsername());
        userInfo.put("email", user.getEmail());
        userInfo.put("avatar", user.getAvatar());
        userInfo.put("role", user.getRole());

        result.put("success", true);
        result.put("message", "登录成功");
        result.put("userInfo", userInfo);
        return result;
    }

    /** 修改密码 */
    @Override
    public Map<String, Object> updatePassword(String username, String oldPassword, String newPassword) {
        log.info("=== Service.updatePassword() 被调用，用户名：{}", username);
        Map<String, Object> result = new HashMap<>();

        User user = userMapper.findByUsername(username);
        if (user == null) {
            result.put("success", false);
            result.put("message", "用户不存在");
            return result;
        }
        if (!oldPassword.equals(user.getPassword())) {
            result.put("success", false);
            result.put("message", "旧密码错误");
            return result;
        }

        int rows = userMapper.updatePassword(user.getId(), newPassword);
        result.put("success", rows > 0);
        result.put("message", rows > 0 ? "密码修改成功" : "密码修改失败");
        return result;
    }

    /** 获取用户列表（分页+搜索） - 管理员看全部，普通用户只看自己 */
    @Override
    public Map<String, Object> getUserList(int page, int pageSize, String keyword, Long userId, boolean isAdmin) {
        log.info("=== Service.getUserList() 被调用，userId：{}，角色：{}", userId, isAdmin ? "管理员" : "普通用户");
        Map<String, Object> result = new HashMap<>();

        if (!isAdmin) {
            // 普通用户只返回自己的信息
            User user = userMapper.findById(userId);
            List<User> list = new java.util.ArrayList<>();
            if (user != null) {
                user.setPassword(null);
                list.add(user);
            }
            result.put("list", list);
            result.put("total", list.size());
            result.put("page", 1);
            result.put("pageSize", pageSize);
            return result;
        }

        // 管理员看全部
        int offset = (page - 1) * pageSize;
        List<User> list;
        int total;
        if (keyword != null && !keyword.trim().isEmpty()) {
            list = userMapper.findByKeyword(keyword.trim(), offset, pageSize);
            total = userMapper.countByKeyword(keyword.trim());
        } else {
            list = userMapper.findByPage(offset, pageSize);
            total = userMapper.count();
        }

        for (User u : list) { u.setPassword(null); }

        result.put("list", list);
        result.put("total", total);
        result.put("page", page);
        result.put("pageSize", pageSize);
        return result;
    }

    @Override
    public boolean updateProfile(Long id, String email, String birthday, String avatar) {
        return userMapper.updateProfile(id, email, birthday, avatar) > 0;
    }

    @Override
    public boolean deleteUser(Long id) {
        return userMapper.deleteById(id) > 0;
    }
}
