package com.wfit.carmanagement.domain;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.util.Date;

@Data
public class BasePojo {
    @TableId(type = IdType.AUTO)
    @ExcelProperty("id")
    private Long id;
    @ExcelProperty("创建时间")
    private Date createTime;
    @ExcelProperty("是否删除")
    private Integer isDelete;
    @ExcelIgnore
    @TableField(exist = false)
    private Integer pageSize;
    @ExcelIgnore
    @TableField(exist = false)
    private Integer pageNum;

}
