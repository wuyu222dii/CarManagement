package com.wfit.carmanagement.service.impI;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wfit.carmanagement.domain.pojo.Car;
import com.wfit.carmanagement.domain.pojo.OrderInfo;
import com.wfit.carmanagement.mapper.CarMapper;
import com.wfit.carmanagement.mapper.OrderInfoMapper;
import com.wfit.carmanagement.service.CarService;
import com.wfit.carmanagement.service.OrderInfoService;
import org.springframework.stereotype.Service;

@Service
public class OrderInfoServiceImpl extends ServiceImpl<OrderInfoMapper, OrderInfo> implements OrderInfoService {
}
