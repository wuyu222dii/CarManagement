package com.wfit.carmanagement.domain.vo;

import com.wfit.carmanagement.domain.pojo.Order;
import com.wfit.carmanagement.domain.pojo.OrderInfo;
import lombok.Data;

import java.util.List;
//继承主表
//内容写的是子表的属性值

@Data
public class OrderVO extends Order {
    private String userName;
}
