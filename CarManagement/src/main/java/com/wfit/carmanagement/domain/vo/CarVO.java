package com.wfit.carmanagement.domain.vo;

import com.wfit.carmanagement.domain.pojo.Car;
import com.wfit.carmanagement.domain.pojo.CarInfo;
import lombok.Data;

import java.util.List;

@Data
public class CarVO extends Car {
    private List<CarInfo> list;
}
