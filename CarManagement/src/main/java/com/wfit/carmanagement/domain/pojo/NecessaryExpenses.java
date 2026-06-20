package com.wfit.carmanagement.domain.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;
import java.util.List;
import java.io.Serializable;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * @description 必要花费管理
 * @author BEJSON.com
 * @date 2025-03-22
 */
@Data
@TableName("t_necessary_expenses")
public class NecessaryExpenses implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    /**
     * id
     */
    private Integer id;

    /**
     * 必要花费名称
     */
    private String necessaryName;

    /**
     * 必要花费价格
     */
    private Float necessaryPrice;

    public NecessaryExpenses() {}
}
