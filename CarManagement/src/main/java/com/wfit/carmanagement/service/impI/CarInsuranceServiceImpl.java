package com.wfit.carmanagement.service.impI;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wfit.carmanagement.domain.pojo.CarInsurance;
import com.wfit.carmanagement.mapper.CarInsuranceMapper;
import com.wfit.carmanagement.service.CarInsuranceService;
import org.springframework.stereotype.Service;

@Service
public class CarInsuranceServiceImpl extends ServiceImpl<CarInsuranceMapper, CarInsurance> implements CarInsuranceService {

}
