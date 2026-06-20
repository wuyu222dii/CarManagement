package com.wfit.carmanagement.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.wfit.carmanagement.annotate.RequireAdmin;
import com.wfit.carmanagement.domain.Result;
import com.wfit.carmanagement.domain.TokenThreadLocal;
import com.wfit.carmanagement.domain.pojo.Admin;
import com.wfit.carmanagement.domain.vo.ChangePwdVO;
import com.wfit.carmanagement.domain.vo.UserProfileVO;
import com.wfit.carmanagement.service.AdminService;
import com.wfit.carmanagement.utils.JwtUtil;
import com.wfit.carmanagement.utils.PasswordUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private JwtUtil jwtUtil;

    @RequireAdmin
    @PutMapping
    public Result update(@RequestBody Admin admin) {
        if (admin.getPassword() != null && !admin.getPassword().isEmpty()) {
            admin.setPassword(PasswordUtils.encode(admin.getPassword()));
        }
        return Result.success(adminService.updateById(admin));
    }

    @PostMapping("/login")
    public Result login(@RequestBody Admin admin) {
        HashMap<String, Object> retMap = new HashMap<>();
        if (admin.getUsername() == null || admin.getPassword() == null) {
            return Result.error("未填写用户名密码！");
        }
        QueryWrapper<Admin> queryWrapper = new QueryWrapper<>();
        Admin admin1 = adminService.getOne(queryWrapper.eq("username", admin.getUsername()));
        if (admin1 == null) {
            return Result.error("用户不存在");
        }

        if (PasswordUtils.matches(admin.getPassword(), admin1.getPassword())) {
            String upgraded = PasswordUtils.upgradeIfLegacy(admin.getPassword(), admin1.getPassword());
            if (!upgraded.equals(admin1.getPassword())) {
                admin1.setPassword(upgraded);
                adminService.updateById(admin1);
            }
            HashMap<String, Object> claims = new HashMap<>();
            claims.put("userId", admin1.getId());
            claims.put("role", "admin");
            retMap.put("token", jwtUtil.generateToken(claims));
            retMap.put("user", UserProfileVO.fromAdmin(admin1));
            return Result.success(retMap);
        }
        return Result.error("密码不正确！");
    }

    @RequireAdmin
    @GetMapping("/userInfo")
    public Result queryUserInfo() {
        Long userId = TokenThreadLocal.getUserId();
        Admin admin = adminService.getById(userId);
        return Result.success(admin != null ? UserProfileVO.fromAdmin(admin) : null);
    }

    @RequireAdmin
    @PostMapping("/changePwd")
    public Result changePwd(@RequestBody ChangePwdVO changePwdVO) {
        Long userId = TokenThreadLocal.getUserId();
        Admin one = adminService.getById(userId);
        if (!PasswordUtils.matches(changePwdVO.getOldPwd(), one.getPassword())) {
            return Result.error("旧密码错误");
        }
        one.setPassword(PasswordUtils.encode(changePwdVO.getNewPwd()));
        adminService.updateById(one);
        return Result.success("修改密码成功");
    }
}
