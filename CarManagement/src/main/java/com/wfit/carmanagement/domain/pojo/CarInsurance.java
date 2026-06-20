package com.wfit.carmanagement.domain.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;
import java.util.List;
import java.io.Serializable;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * @description 商业保险管理
 * @author BEJSON.com
 * @date 2025-03-22
 */
@Data
@TableName("t_car_insurance")
public class CarInsurance implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    /**
     * id
     */
    private Integer id;

    /**
     * 保险名称
     */
    private String insuranceName;

    /**
     * 保险描述
     */
    private String insuranceContent;

    /**
     * 保险价格
     */
    private Float insurancePrice;

    public CarInsurance() {}
}
