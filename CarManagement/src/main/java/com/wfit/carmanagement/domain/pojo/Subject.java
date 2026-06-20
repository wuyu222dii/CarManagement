package com.wfit.carmanagement.domain.pojo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.wfit.carmanagement.domain.BasePojo;
import lombok.Data;

@Data
public class Subject extends BasePojo {
	@ExcelProperty("题目标题")
	private String title;
	@ExcelProperty("题目类型")
	private Long type;
	@ExcelProperty("题目答案")
	private String answer;
	@ExcelProperty("是否开放")
	private Long isPublic;
	@ExcelProperty("是否开启")
	private Long isStart;
	@ExcelProperty("限制时间")
	private String limitTime;
	@ExcelProperty("题目积分")
	private Long score;
	@ExcelProperty("题目描述")
	private String description;

}