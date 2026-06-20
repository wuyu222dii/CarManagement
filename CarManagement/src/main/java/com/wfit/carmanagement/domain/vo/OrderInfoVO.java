package com.wfit.carmanagement.domain.vo;

import com.wfit.carmanagement.domain.pojo.OrderInfo;
import lombok.Data;

@Data
public class OrderInfoVO extends OrderInfo {
    private String carName;
    private String address;
}
