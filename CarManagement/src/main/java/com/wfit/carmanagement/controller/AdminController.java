package com.wfit.carmanagement.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.wfit.carmanagement.domain.Result;
import com.wfit.carmanagement.domain.TokenThreadLocal;
import com.wfit.carmanagement.domain.pojo.Admin;
import com.wfit.carmanagement.domain.pojo.User;
import com.wfit.carmanagement.domain.vo.ChangePwdVO;
import com.wfit.carmanagement.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

import static com.wfit.carmanagement.utils.JwtUtil.generateToken;
import static com.wfit.carmanagement.utils.Utils.getMD5Hash;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PutMapping
    public Result update(@RequestBody Admin admin) {
        return Result.success(adminService.updateById(admin));
    }

    @PostMapping("/login")
    public Result login(@RequestBody Admin admin) {
        HashMap<String,Object> retMap = new HashMap<>();
//        admin中的密码时明文（我传过来的）
        if (admin.getUsername() == null || admin.getPassword() == null) {
            return Result.error("未填写用户名密码！");
        }
        String username = admin.getUsername();
        QueryWrapper<Admin> queryWrapper = new QueryWrapper<>();
        Admin admin1 = adminService.getOne(queryWrapper.eq("username", username));
//      admin1是数据库中的密码位密文
        if (admin1 == null) {
            return Result.error("用户不存在");
        }

        if (getMD5Hash(admin.getPassword()).equals(admin1.getPassword())) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("userId", admin1.getId());
            //区分管理员和用户；token内容不一致
            map.put("role", "admin");
            String token = generateToken(map);
            retMap.put("token",token);
            retMap.put("user",admin1);
            return Result.success(retMap);
        }
        return Result.error("密码不正确！");
    }


    @GetMapping("/userInfo")
    public Result queryUserInfo() {
        Long userId = TokenThreadLocal.getUserId();
        return Result.success(adminService.getById(userId));
    }


    @PostMapping("/changePwd")
    public Result changePwd(@RequestBody ChangePwdVO changePwdVO) {
        Long userId = TokenThreadLocal.getUserId();
        Admin one = adminService.getById(userId);
        if(!one.getPassword().equals(getMD5Hash(changePwdVO.getOldPwd()))){
            return Result.error("旧密码错误");
        }
        one.setPassword(getMD5Hash(changePwdVO.getNewPwd()));
        adminService.updateById(one);
        return Result.success("修改密码成功");
    }
}
