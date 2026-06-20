package com.wfit.carmanagement.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wfit.carmanagement.domain.pojo.Car;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CarMapper extends BaseMapper<Car> {

}
