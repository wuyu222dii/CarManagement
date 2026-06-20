package com.wfit.carmanagement.domain.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;
import java.util.List;
import java.io.Serializable;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * @description 国家补贴
 * @author BEJSON.com
 * @date 2025-03-31
 */
@Data
@TableName("t_subsidy")
public class Subsidy implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    /**
     * id
     */
    private Integer id;

    /**
     * 补贴金额
     */
    private Float money;

    public Subsidy() {}
}
