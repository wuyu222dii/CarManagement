package com.wfit.carmanagement.domain.vo;

import lombok.Data;

@Data
public class BuyVO {
    private Long carInfoId;
    private Integer count;
    private String address;


    private String payStatus;
    private Double totalPrice;
    private String insuranceIds;
    private String accessoryIds;
    private String necessaryIds;
    private String contractInfo;
    private Double deposit;
}
