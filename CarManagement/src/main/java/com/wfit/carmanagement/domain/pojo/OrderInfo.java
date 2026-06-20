package com.wfit.carmanagement.domain.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.List;

@Data
@TableName("t_order_info")
public class OrderInfo {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long orderId;
    private String car;
    private Integer count;
    private Double price;
    private Double totalPrice;
    private String address;
    private String insuranceIds;
    private String accessoryIds;
    private String necessaryIds;
    private String contractInfo;
    private Long carInfoId;

    @TableField(exist = false)
    private List<AccessoryInfo> accessoryInfoList;
    @TableField(exist = false)
    private List<NecessaryExpenses> necessaryList;
    @TableField(exist = false)
    private List<CarInsurance> insuranceList;
}
