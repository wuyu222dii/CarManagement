package com.wfit.carmanagement.domain.vo;

import com.wfit.carmanagement.domain.pojo.Admin;
import com.wfit.carmanagement.domain.pojo.User;
import lombok.Data;

@Data
public class UserProfileVO {
    private Long id;
    private String name;
    private Integer age;
    private String phone;
    private String img;
    private String username;

    public static UserProfileVO fromUser(User user) {
        UserProfileVO vo = new UserProfileVO();
        vo.setId(user.getId());
        vo.setName(user.getName());
        vo.setAge(user.getAge());
        vo.setPhone(user.getPhone());
        vo.setImg(user.getImg());
        vo.setUsername(user.getUsername());
        return vo;
    }

    public static UserProfileVO fromAdmin(Admin admin) {
        UserProfileVO vo = new UserProfileVO();
        vo.setId(admin.getId());
        vo.setName(admin.getName());
        vo.setPhone(admin.getPhone());
        vo.setImg(admin.getImg());
        vo.setUsername(admin.getUsername());
        return vo;
    }
}
