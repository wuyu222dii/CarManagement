package com.wfit.carmanagement.domain.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("t_accessory_info")
public class AccessoryInfo implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    /**
     * id
     */
    private Integer id;

    /**
     * 配件名称
     */
    private String accessoryName;

    /**
     * 配件描述
     */
    private String accessoryContent;

    /**
     * 配件价格
     */
    private Double accessoryPrice;

    /**
     * 配件图片
     */
    private String accessoryImg;

    /**
     * 配件分类
     */
    private String accessoryType;

    public AccessoryInfo() {}
}
