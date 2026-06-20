package com.wfit.carmanagement.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wfit.carmanagement.domain.pojo.Order;
import com.wfit.carmanagement.domain.pojo.User;
import com.wfit.carmanagement.domain.vo.OrderVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface OrderMapper extends BaseMapper<Order> {

    @Select("select * from order where id = #{id} union select * from order_info where order_id = #{id}")
    OrderVO selectInfoBySql(Long id);
}
