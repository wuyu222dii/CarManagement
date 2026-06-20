package com.wfit.carmanagement.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.wfit.carmanagement.annotate.RequireAdmin;
import com.wfit.carmanagement.annotate.SkipLoginValidation;
import com.wfit.carmanagement.domain.Result;
import com.wfit.carmanagement.domain.pojo.Car;
import com.wfit.carmanagement.domain.pojo.CarInfo;
import com.wfit.carmanagement.domain.pojo.User;
import com.wfit.carmanagement.domain.vo.CarVO;
import com.wfit.carmanagement.service.CarInfoService;
import com.wfit.carmanagement.service.CarService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.wfit.carmanagement.domain.TokenThreadLocal.getUserId;
import static com.wfit.carmanagement.utils.QueryHelper.buildWrapper;

@RestController
@RequestMapping("/car")
public class CarController {

    @Autowired
    private CarService carService;

    @Autowired
    private CarInfoService carInfoService;

    @RequireAdmin
    @PostMapping
    public Result add(@RequestBody Car car) {
        return Result.success(carService.save(car));
    }

    @RequireAdmin
    @PutMapping
    public Result update(@RequestBody Car car) {
        return Result.success(carService.updateById(car));
    }

    @RequireAdmin
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable("id") Long id) {
        return Result.success(carService.removeById(id));
    }

    @SkipLoginValidation
    @GetMapping("/{id}")
    public Result queryUserById(@PathVariable("id") Long id) {
        return Result.success(carService.getById(id));
    }

    @SkipLoginValidation
    @GetMapping("/list")
    public Result queryUser(@RequestParam(required = false)String name) {
        LambdaQueryWrapper<Car> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(StringUtils.checkValNotNull(name),Car::getName,name);
        List<Car> list = carService.list(lambdaQueryWrapper);
        list.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        return Result.success(list);
    }

    //    一对多
    @SkipLoginValidation
    @GetMapping("/queryInfo/{id}")
    public Result queryInfo(@PathVariable("id") Long id) {
        Car car = carService.getById(id);
        QueryWrapper<CarInfo> wrapper = new QueryWrapper<>();
        wrapper.eq("car_id", id);
        List<CarInfo> list = carInfoService.list(wrapper);
        CarVO carVO = new CarVO();
        BeanUtils.copyProperties(car, carVO);
        carVO.setList(list);
        return Result.success(carVO);
    }


    @SkipLoginValidation
    @PostMapping("/query")
    public Result query(@RequestBody Car car){
        List<Car> comments = carService.list(buildWrapper(car, Car.class));
        comments.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        return Result.success(comments);
    }


}
