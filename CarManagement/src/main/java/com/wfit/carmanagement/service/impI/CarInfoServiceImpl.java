package com.wfit.carmanagement.service.impI;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wfit.carmanagement.domain.pojo.CarInfo;
import com.wfit.carmanagement.mapper.CarInfoMapper;
import com.wfit.carmanagement.service.CarInfoService;
import org.springframework.stereotype.Service;

@Service
public class CarInfoServiceImpl extends ServiceImpl<CarInfoMapper, CarInfo> implements CarInfoService {
}
