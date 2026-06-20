package com.wfit.carmanagement.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wfit.carmanagement.domain.pojo.Car;
import com.wfit.carmanagement.domain.pojo.Order;
import com.wfit.carmanagement.domain.vo.OrderVO;
import com.wfit.carmanagement.mapper.CarMapper;
import com.wfit.carmanagement.mapper.OrderMapper;
import com.wfit.carmanagement.service.CarService;
import com.wfit.carmanagement.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {
    @Autowired
    private OrderMapper orderMapper;

    @Override
    public OrderVO selectInfoBySql(Long id) {
        return orderMapper.selectInfoBySql(id);
    }
}
