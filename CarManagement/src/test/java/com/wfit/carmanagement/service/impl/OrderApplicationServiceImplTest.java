package com.wfit.carmanagement.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.wfit.carmanagement.domain.pojo.CarInfo;
import com.wfit.carmanagement.domain.pojo.Order;
import com.wfit.carmanagement.domain.pojo.OrderInfo;
import com.wfit.carmanagement.domain.vo.BuyVO;
import com.wfit.carmanagement.exception.BusinessException;
import com.wfit.carmanagement.service.CarInfoService;
import com.wfit.carmanagement.service.OrderInfoService;
import com.wfit.carmanagement.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderApplicationServiceImplTest {

    @Mock
    private OrderService orderService;

    @Mock
    private OrderInfoService orderInfoService;

    @Mock
    private CarInfoService carInfoService;

    @InjectMocks
    private OrderApplicationServiceImpl orderApplicationService;

    private CarInfo carInfo;

    @BeforeEach
    void setUp() {
        carInfo = new CarInfo();
        carInfo.setId(1L);
        carInfo.setName("测试车型");
        carInfo.setPrice(200000.0);
        carInfo.setCount(5);
    }

    @Test
    void buySuccessWhenStockEnough() {
        BuyVO buyVO = new BuyVO();
        buyVO.setCarInfoId(1L);
        buyVO.setCount(1);
        buyVO.setTotalPrice(210000.0);
        buyVO.setDeposit(5000.0);
        buyVO.setPayStatus("全款");

        when(carInfoService.getById(1L)).thenReturn(carInfo);
        when(orderService.save(any(Order.class))).thenAnswer(invocation -> {
            Order order = invocation.getArgument(0);
            order.setId(100L);
            return true;
        });
        when(orderInfoService.save(any(OrderInfo.class))).thenReturn(true);

        orderApplicationService.buy(buyVO, 10L);

        verify(orderService).save(any(Order.class));
        verify(orderInfoService).save(any(OrderInfo.class));
    }

    @Test
    void buyFailsWhenOutOfStock() {
        carInfo.setCount(0);
        BuyVO buyVO = new BuyVO();
        buyVO.setCarInfoId(1L);
        buyVO.setCount(1);

        when(carInfoService.getById(1L)).thenReturn(carInfo);

        BusinessException ex = assertThrows(BusinessException.class,
                () -> orderApplicationService.buy(buyVO, 10L));
        assertEquals("库存不足", ex.getMessage());
    }

    @Test
    void userChangeStatusRejectsOtherUsersOrder() {
        Order order = new Order();
        order.setId(1L);
        order.setUserId(99L);
        order.setStatus("待支付");

        when(orderService.getById(1L)).thenReturn(order);

        BusinessException ex = assertThrows(BusinessException.class,
                () -> orderApplicationService.userChangeStatus(1L, "已支付", 10L));
        assertEquals(403, ex.getCode());
    }

    @Test
    void changeStatusToPaidDeductsStock() {
        Order order = new Order();
        order.setId(1L);
        order.setUserId(10L);
        order.setStatus("待支付");

        OrderInfo orderInfo = new OrderInfo();
        orderInfo.setOrderId(1L);
        orderInfo.setCarInfoId(1L);
        orderInfo.setCount(1);

        when(orderService.getById(1L)).thenReturn(order);
        when(orderService.updateById(any(Order.class))).thenReturn(true);
        when(orderInfoService.getOne(any())).thenReturn(orderInfo);
        when(carInfoService.update(any(LambdaUpdateWrapper.class))).thenReturn(true);

        assertTrue(orderApplicationService.changeStatus(1L, "已支付"));

        ArgumentCaptor<Order> captor = ArgumentCaptor.forClass(Order.class);
        verify(orderService).updateById(captor.capture());
        assertEquals("已支付", captor.getValue().getStatus());
        verify(carInfoService).update(any(LambdaUpdateWrapper.class));
    }
}
