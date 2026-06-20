package com.wfit.carmanagement.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.wfit.carmanagement.domain.Result;
import com.wfit.carmanagement.domain.TokenThreadLocal;
import com.wfit.carmanagement.domain.pojo.User;
import com.wfit.carmanagement.domain.vo.ChangePwdVO;
import com.wfit.carmanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import static com.wfit.carmanagement.utils.JwtUtil.generateToken;
import static com.wfit.carmanagement.utils.Utils.getMD5Hash;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;


    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        HashMap<String,Object> retMap = new HashMap<>();
        System.out.println(getMD5Hash(user.getPassword()));
        HashMap<String, Object> map = new HashMap<>();
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", user.getUsername());

        User one = userService.getOne(wrapper);
        if (one == null) {
            return Result.error("不存在该用户");
        }
        String password = one.getPassword();
        if (password.equals(getMD5Hash(user.getPassword()))) {
            map.put("userId", one.getId());
            map.put("expire", new Date());
            map.put("role", "user");
            retMap.put("token", generateToken(map));
            retMap.put("user",one);
            return Result.success("登录成功",retMap);
        } else {
            return Result.error("密码错误");
        }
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
        User one = userService.getOne(wrapper);
        if (one != null) {
            return Result.error("该用户已存在");
        }
        String md5Hash = getMD5Hash(user.getPassword());
        user.setPassword(md5Hash);
        userService.save(user);
        return Result.success("注册成功");
    }

    @PostMapping
    public Result add(@RequestBody User user) {
        return Result.success(userService.save(user));
    }

    @GetMapping("/list")
    public Result list() {
        List<User> list = userService.list();
        list.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        return Result.success(list);
    }

    @PutMapping
    public Result update(@RequestBody User user) {
        return Result.success(userService.updateById(user));
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable("id") Long id) {
        return Result.success(userService.removeById(id));
    }

    @GetMapping("/{id}")
    public Result queryUserById(@PathVariable("id") Long id) {
        return Result.success(userService.getById(id));
    }

    @GetMapping("/userInfo")
    public Result queryUserInfo() {
        Long userId = TokenThreadLocal.getUserId();
        return Result.success(userService.getById(userId));
    }

    @PostMapping("/changePwd")
    public Result changePwd(@RequestBody ChangePwdVO changePwdVO) {
        Long userId = TokenThreadLocal.getUserId();
        User one = userService.getById(userId);
        if(!one.getPassword().equals(getMD5Hash(changePwdVO.getOldPwd()))){
            return Result.error("旧密码错误");
        }
        one.setPassword(getMD5Hash(changePwdVO.getNewPwd()));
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

    @GetMapping("/queryByUserName")
    public Result queryByUserName(String username) {
        List<User> list = userService.list().stream().filter(item->item.getUsername().contains(username)).collect(Collectors.toList());
        return Result.success(list);
    }
}
