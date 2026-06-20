package com.wfit.carmanagement.domain.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("t_car")
public class Car {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String img;
}
