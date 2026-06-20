package com.wfit.carmanagement.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wfit.carmanagement.domain.pojo.OrderInfo;
import com.wfit.carmanagement.domain.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface OrderInfoMapper extends BaseMapper<OrderInfo> {
}
