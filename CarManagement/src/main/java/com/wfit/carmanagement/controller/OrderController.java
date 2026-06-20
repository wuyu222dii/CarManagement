package com.wfit.carmanagement.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.wfit.carmanagement.annotate.RequireAdmin;
import com.wfit.carmanagement.domain.Result;
import com.wfit.carmanagement.domain.TokenThreadLocal;
import com.wfit.carmanagement.domain.pojo.*;
import com.wfit.carmanagement.domain.vo.OrderVO;
import com.wfit.carmanagement.service.*;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderInfoService orderInfoService;

    @Autowired
    private UserService userService;

    @Autowired
    private CarInfoService carInfoService;

    @Autowired
    private OrderApplicationService orderApplicationService;


    @RequireAdmin
    @PostMapping
    public Result add(@RequestBody Order order) {
        return Result.success(orderService.save(order));
    }

    @RequireAdmin
    @PutMapping
    public Result update(@RequestBody Order order) {
        return Result.success(orderService.updateById(order));
    }

    @RequireAdmin
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable("id") Long id) {
        OrderInfo orderInfo = new OrderInfo();
        orderInfo.setOrderId(id);
        orderInfoService.remove(new QueryWrapper<>(orderInfo));
        return Result.success(orderService.removeById(id));
    }

    @RequireAdmin
    @GetMapping("/{id}")
    public Result queryUserById(@PathVariable("id") Long id) {
        return Result.success(orderService.getById(id));
    }

    @RequireAdmin
    @GetMapping("/list")
    public Result queryUser(String status) {
        QueryWrapper<Order> wrapper = new QueryWrapper<>();
        if(!status.equals("全部订单") ){
            wrapper.eq("status",status);
        }
        List<Order> list = orderService.list(wrapper);
        List<OrderVO> orderVOS = new ArrayList<>();
        for(Order order:list){
            OrderVO orderVO = new OrderVO();
            User user = userService.getById(order.getUserId());
            BeanUtils.copyProperties(order,orderVO);
            orderVO.setUserName(user.getUsername());
            orderVOS.add(orderVO);
        }
        orderVOS.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        return Result.success(orderVOS);
    }

    @GetMapping("/orderList")
    public Result orderList(String status) {
        QueryWrapper<Order> wrapper = new QueryWrapper<>();
        if(!status.equals("全部订单") ){
            wrapper.eq("status",status);
        }
        wrapper.eq("user_id",TokenThreadLocal.getUserId());
        List<Order> list = orderService.list(wrapper);
        List<OrderVO> orderVOS = new ArrayList<>();
        for(Order order:list){
            OrderVO orderVO = new OrderVO();
            User user = userService.getById(order.getUserId());
            BeanUtils.copyProperties(order,orderVO);
            orderVO.setUserName(user.getUsername());
            orderVOS.add(orderVO);
        }
        orderVOS.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        return Result.success(orderVOS);
    }

    @RequireAdmin
    @PostMapping("/changeStatus")
    public Result changeStatus(@RequestBody Order order) {
        return Result.success(orderApplicationService.changeStatus(order.getId(), order.getStatus()));
    }

    @PostMapping("/userChangeStatus")
    public Result userChangeStatus(@RequestBody Order order) {
        return Result.success(orderApplicationService.userChangeStatus(
                order.getId(), order.getStatus(), TokenThreadLocal.getUserId()));
    }


////    一对一
//    @GetMapping("/info/{id}")
//    public Result queryInfo(@PathVariable("id") Long id){
//        Order order = orderService.getById(id);
//        QueryWrapper<OrderInfo> wrapper = new QueryWrapper<>();
////        wrapper用于生成sql的查询语句
//        wrapper.eq("order_id",id);
//        OrderInfo info = orderInfoService.getOne(wrapper);
//        OrderVO orderVO = new OrderVO();
////        BeanUtils.copyProperties用于将相同的属性值进行赋值
//        BeanUtils.copyProperties(info,orderVO);
//        BeanUtils.copyProperties(order,orderVO);
//        orderVO.setInfoPrice(info.getPrice());
//        return Result.success(orderVO);
//    }

    @RequireAdmin
    @PostMapping("/query")
    public Result query(@RequestBody OrderVO query){
        if(query.getStatus().equals("全部订单")){
            query.setStatus(null);
        }
        List<Order> orders = new ArrayList<>();
        if(StringUtils.checkValNotNull(query.getUserName())){
            LambdaQueryWrapper<User> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.like(StringUtils.checkValNotNull(query.getUserName()),User::getUsername,query.getUserName());
            List<User> users = userService.list(lambdaQueryWrapper);
            if(!users.isEmpty()){
                long userId = users.get(0).getId();
                LambdaQueryWrapper<Order> orderLambdaQueryWrapper = new LambdaQueryWrapper<>();
                orderLambdaQueryWrapper.eq(Order::getUserId,userId);
                orders = orderService.list(orderLambdaQueryWrapper);
            }
        }else{
            orders = orderService.list();
        }


        List<OrderVO> orderVOS = new ArrayList<>();
        for(Order order:orders){
            if(StringUtils.checkValNotNull(query.getStatus())){
                if(!order.getStatus().equals(query.getStatus())){
                    continue;
                }
            }
            OrderVO orderVO = new OrderVO();
            User user = userService.getById(order.getUserId());
            BeanUtils.copyProperties(order,orderVO);
            orderVO.setUserName(user.getUsername());
            orderVOS.add(orderVO);
        }
        orderVOS.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        return Result.success(orderVOS);
    }


}
