package com.wfit.carmanagement.domain.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("t_car_info")
public class CarInfo {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long carId;
    private String name;
    private String color;
    private String brandName;
    private String img;
    private String descript;
    private Integer count;
    private Double price;

}
