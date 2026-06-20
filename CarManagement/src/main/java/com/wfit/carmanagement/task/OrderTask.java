package com.wfit.carmanagement.task;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.wfit.carmanagement.domain.pojo.Order;
import com.wfit.carmanagement.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class OrderTask {

    @Autowired
    private OrderService orderService;

    @Scheduled(cron ="0 0/1 * * * ?")
    public void sayWord() {
        System.out.println("执行订单扫描任务");
        QueryWrapper<Order> wrapper = new QueryWrapper<>();
        wrapper.eq("status","待支付");
        orderService.list(wrapper).forEach(order -> {
            if (order.getCreateTime().getTime() + 1000 * 60 * 1 < System.currentTimeMillis()){
                order.setStatus("取消支付");
                orderService.updateById(order);
            }
        });
    }
}
