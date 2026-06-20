package com.wfit.carmanagement.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.wfit.carmanagement.domain.pojo.CarInfo;
import com.wfit.carmanagement.domain.pojo.Order;
import com.wfit.carmanagement.domain.pojo.OrderInfo;
import com.wfit.carmanagement.domain.vo.BuyVO;
import com.wfit.carmanagement.exception.BusinessException;
import com.wfit.carmanagement.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service
public class OrderApplicationServiceImpl implements OrderApplicationService {

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderInfoService orderInfoService;

    @Autowired
    private CarInfoService carInfoService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void buy(BuyVO buyVO, Long userId) {
        CarInfo carInfo = carInfoService.getById(buyVO.getCarInfoId());
        if (carInfo == null) {
            throw new BusinessException("车型不存在");
        }
        int buyCount = buyVO.getCount() == null ? 1 : buyVO.getCount();
        if (carInfo.getCount() == null || carInfo.getCount() < buyCount) {
            throw new BusinessException("库存不足");
        }

        Order order = new Order();
        order.setDeposit(buyVO.getDeposit());
        order.setUserId(userId);
        order.setStatus("待支付");
        order.setPrice(buyVO.getTotalPrice());
        order.setCreateTime(new Date());
        order.setPayStatus(buyVO.getPayStatus());
        orderService.save(order);

        OrderInfo orderInfo = new OrderInfo();
        orderInfo.setOrderId(order.getId());
        orderInfo.setCar(carInfo.getName());
        orderInfo.setCount(buyCount);
        orderInfo.setPrice(carInfo.getPrice());
        orderInfo.setTotalPrice(buyVO.getTotalPrice());
        orderInfo.setAddress(buyVO.getAddress());
        orderInfo.setAccessoryIds(buyVO.getAccessoryIds());
        orderInfo.setInsuranceIds(buyVO.getInsuranceIds());
        orderInfo.setNecessaryIds(buyVO.getNecessaryIds());
        orderInfo.setContractInfo(buyVO.getContractInfo());
        orderInfo.setCarInfoId(buyVO.getCarInfoId());
        orderInfoService.save(orderInfo);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean changeStatus(Long orderId, String newStatus) {
        Order old = orderService.getById(orderId);
        if (old == null) {
            throw new BusinessException("订单不存在");
        }

        if ("已发货".equals(newStatus) && !"已支付".equals(old.getStatus())) {
            throw new BusinessException("修改状态异常");
        }
        if ("已支付".equals(newStatus)) {
            if (!"待支付".equals(old.getStatus())) {
                throw new BusinessException("修改状态异常");
            }
            old.setPayTime(new Date());
        }

        old.setStatus(newStatus);
        boolean updated = orderService.updateById(old);
        if (!updated) {
            return false;
        }

        if ("已支付".equals(newStatus)) {
            deductStockForOrder(orderId);
        }
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean userChangeStatus(Long orderId, String newStatus, Long userId) {
        Order order = orderService.getById(orderId);
        if (order == null) {
            throw new BusinessException("订单不存在");
        }
        if (!userId.equals(order.getUserId())) {
            throw new BusinessException(403, "无权操作该订单");
        }
        String current = order.getStatus();
        if ("已支付".equals(newStatus) && !"待支付".equals(current)) {
            throw new BusinessException("当前状态无法付款");
        }
        if ("已收货".equals(newStatus) && !"已发货".equals(current)) {
            throw new BusinessException("当前状态无法确认收货");
        }
        if ("取消支付".equals(newStatus) && !"待支付".equals(current)) {
            throw new BusinessException("当前状态无法取消");
        }
        if (!"已支付".equals(newStatus) && !"已收货".equals(newStatus) && !"取消支付".equals(newStatus)) {
            throw new BusinessException("不支持的状态变更");
        }
        return changeStatus(orderId, newStatus);
    }

    private void deductStockForOrder(Long orderId) {
        OrderInfo info = orderInfoService.getOne(new LambdaQueryWrapper<OrderInfo>()
                .eq(OrderInfo::getOrderId, orderId));
        if (info == null || info.getCarInfoId() == null) {
            return;
        }
        int buyCount = info.getCount() == null ? 1 : info.getCount();
        boolean stockReduced = carInfoService.update(new LambdaUpdateWrapper<CarInfo>()
                .eq(CarInfo::getId, info.getCarInfoId())
                .ge(CarInfo::getCount, buyCount)
                .setSql("count = count - " + buyCount));
        if (!stockReduced) {
            throw new BusinessException("库存不足，无法完成支付");
        }
    }
}
