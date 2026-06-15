package com.web1.controller;

import com.web1.common.Result;
import com.web1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;

/**
 * 用户控制器 - 接收前端请求，调用UserService完成业务
 */
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    /** 上传头像 */
    @PostMapping("/upload")
    public Result<?> uploadAvatar(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return Result.error("请选择文件");
        }
        String uploadDir = System.getProperty("user.dir") + File.separator + "upload" + File.separator;
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        String originalName = file.getOriginalFilename();
        String ext = originalName != null && originalName.contains(".")
            ? originalName.substring(originalName.lastIndexOf(".")) : ".jpg";
        String fileName = UUID.randomUUID().toString() + ext;

        try {
            file.transferTo(new File(uploadDir + fileName));
            String url = "/upload/" + fileName;
            return Result.success("上传成功", url);
        } catch (IOException e) {
            return Result.error("上传失败：" + e.getMessage());
        }
    }

    /** 注册 */
    @PostMapping("/register")
    public Result<?> register(@RequestBody Map<String, String> params) {
        Map<String, Object> res = userService.register(
            params.get("username"), params.get("password"),
            params.get("email"), params.get("birthday"),
            params.get("avatar"));
        if ((Boolean) res.get("success")) {
            return Result.success(res.get("message"));
        }
        return Result.error((String) res.get("message"));
    }

    /** 登录 */
    @PostMapping("/login")
    public Result<?> login(@RequestBody Map<String, String> params) {
        Map<String, Object> res = userService.login(params.get("username"), params.get("password"));
        if ((Boolean) res.get("success")) {
            return Result.success("登录成功", res.get("userInfo"));
        }
        return Result.error((String) res.get("message"));
    }

    /** 修改密码 */
    @PostMapping("/updatePwd")
    public Result<?> updatePwd(@RequestBody Map<String, String> params) {
        Map<String, Object> res = userService.updatePassword(
            params.get("username"), params.get("oldPassword"), params.get("newPassword"));
        if ((Boolean) res.get("success")) {
            return Result.success(res.get("message"));
        }
        return Result.error((String) res.get("message"));
    }

    /** 编辑个人信息 */
    @PutMapping("/update")
    public Result<?> updateProfile(@RequestBody Map<String, String> params) {
        Long id = Long.parseLong(params.get("id"));
        boolean success = userService.updateProfile(id, params.get("email"), params.get("birthday"), params.get("avatar"));
        return success ? Result.success("修改成功") : Result.error("修改失败");
    }

    /** 用户列表（分页） - 需要传入当前用户ID和角色 */
    @GetMapping("/list")
    public Result<?> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam Long userId,
            @RequestParam(defaultValue = "user") String role) {
        boolean isAdmin = "admin".equals(role);
        return Result.success(userService.getUserList(page, pageSize, keyword, userId, isAdmin));
    }

    /** 删除用户 */
    @DeleteMapping("/delete")
    public Result<?> delete(@RequestParam Long id) {
        return userService.deleteUser(id) ? Result.success("删除成功") : Result.error("删除失败");
    }
}
