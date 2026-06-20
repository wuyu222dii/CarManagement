package com.wfit.carmanagement.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.wfit.carmanagement.annotate.RequireAdmin;
import com.wfit.carmanagement.domain.Result;
import com.wfit.carmanagement.domain.TokenThreadLocal;
import com.wfit.carmanagement.domain.pojo.User;
import com.wfit.carmanagement.domain.vo.ChangePwdVO;
import com.wfit.carmanagement.domain.vo.UserProfileVO;
import com.wfit.carmanagement.service.UserService;
import com.wfit.carmanagement.utils.JwtUtil;
import com.wfit.carmanagement.utils.PasswordUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        HashMap<String, Object> retMap = new HashMap<>();
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", user.getUsername());

        User one = userService.getOne(wrapper);
        if (one == null) {
            return Result.error("不存在该用户");
        }
        if (PasswordUtils.matches(user.getPassword(), one.getPassword())) {
            String upgraded = PasswordUtils.upgradeIfLegacy(user.getPassword(), one.getPassword());
            if (!upgraded.equals(one.getPassword())) {
                one.setPassword(upgraded);
                userService.updateById(one);
            }
            HashMap<String, Object> claims = new HashMap<>();
            claims.put("userId", one.getId());
            claims.put("expire", new Date());
            claims.put("role", "user");
            retMap.put("token", jwtUtil.generateToken(claims));
            retMap.put("user", UserProfileVO.fromUser(one));
            return Result.success("登录成功", retMap);
        }
        return Result.error("密码错误");
    }

    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        if (user.getPassword() == null || user.getUsername() == null) {
            return Result.error("请检查输入数据是否完整");
        }
        if (user.getPassword().length() < 6) {
            return Result.error("密码小于6位，请重新注册");
        }
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", user.getUsername());
        if (userService.getOne(wrapper) != null) {
            return Result.error("该用户已存在");
        }
        user.setPassword(PasswordUtils.encode(user.getPassword()));
        userService.save(user);
        return Result.success("注册成功");
    }

    @RequireAdmin
    @PostMapping
    public Result add(@RequestBody User user) {
        if (user.getPassword() != null) {
            user.setPassword(PasswordUtils.encode(user.getPassword()));
        }
        return Result.success(userService.save(user));
    }

    @RequireAdmin
    @GetMapping("/list")
    public Result list() {
        List<User> list = userService.list();
        list.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        list.forEach(u -> u.setPassword(null));
        return Result.success(list);
    }

    @RequireAdmin
    @PutMapping
    public Result update(@RequestBody User user) {
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            user.setPassword(PasswordUtils.encode(user.getPassword()));
        }
        return Result.success(userService.updateById(user));
    }

    @RequireAdmin
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable("id") Long id) {
        return Result.success(userService.removeById(id));
    }

    @RequireAdmin
    @GetMapping("/{id}")
    public Result queryUserById(@PathVariable("id") Long id) {
        User user = userService.getById(id);
        if (user != null) {
            user.setPassword(null);
        }
        return Result.success(user);
    }

    @GetMapping("/userInfo")
    public Result queryUserInfo() {
        Long userId = TokenThreadLocal.getUserId();
        User user = userService.getById(userId);
        return Result.success(user != null ? UserProfileVO.fromUser(user) : null);
    }

    @PostMapping("/changePwd")
    public Result changePwd(@RequestBody ChangePwdVO changePwdVO) {
        Long userId = TokenThreadLocal.getUserId();
        User one = userService.getById(userId);
        if (!PasswordUtils.matches(changePwdVO.getOldPwd(), one.getPassword())) {
            return Result.error("旧密码错误");
        }
        one.setPassword(PasswordUtils.encode(changePwdVO.getNewPwd()));
        userService.updateById(one);
        return Result.success("修改密码成功");
    }

    @PostMapping("/updateMe")
    public Result updateMe(@RequestBody User user) {
        Long userId = TokenThreadLocal.getUserId();
        User one = userService.getById(userId);
        one.setName(user.getName());
        one.setPhone(user.getPhone());
        one.setAge(user.getAge());
        one.setImg(user.getImg());
        userService.updateById(one);
        return Result.success("修改信息成功");
    }

    @RequireAdmin
    @GetMapping("/queryByUserName")
    public Result queryByUserName(String username) {
        List<User> list = userService.list(new QueryWrapper<User>().like("username", username));
        list.forEach(u -> u.setPassword(null));
        return Result.success(list);
    }
}
