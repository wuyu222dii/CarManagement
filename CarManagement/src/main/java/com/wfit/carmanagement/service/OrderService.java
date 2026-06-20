package com.wfit.carmanagement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wfit.carmanagement.domain.pojo.Order;
import com.wfit.carmanagement.domain.pojo.User;
import com.wfit.carmanagement.domain.vo.OrderVO;
import org.springframework.stereotype.Service;


public interface OrderService extends IService<Order> {
    OrderVO selectInfoBySql(Long id);
}
