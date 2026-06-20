package com.wfit.carmanagement.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.wfit.carmanagement.annotate.RequireAdmin;
import com.wfit.carmanagement.annotate.SkipLoginValidation;
import com.wfit.carmanagement.domain.Result;
import com.wfit.carmanagement.domain.pojo.*;
import com.wfit.carmanagement.domain.vo.BuyVO;
import com.wfit.carmanagement.service.CarInfoService;
import com.wfit.carmanagement.service.OrderInfoService;
import com.wfit.carmanagement.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

import static com.wfit.carmanagement.domain.TokenThreadLocal.getUserId;
import static com.wfit.carmanagement.utils.QueryHelper.buildWrapper;

@RestController
@RequestMapping("/carInfo")
public class CarInfoController {

    @Autowired
    private CarInfoService carInfoService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderInfoService orderInfoService;

    @RequireAdmin
    @PostMapping
    public Result add(@RequestBody CarInfo carInfo) {
        return Result.success(carInfoService.save(carInfo));
    }

    @RequireAdmin
    @PutMapping
    public Result update(@RequestBody CarInfo carInfo) {
        return Result.success(carInfoService.updateById(carInfo));
    }

    @RequireAdmin
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable("id") Long id) {
        return Result.success(carInfoService.removeById(id));
    }

    @SkipLoginValidation
    @GetMapping("/list")
    public Result list() {
        List<CarInfo> list = carInfoService.list();
        list.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        return Result.success(list);
    }

    @SkipLoginValidation
    @GetMapping("/{id}")
    public Result queryById(@PathVariable Long id) {
        return Result.success(carInfoService.getById(id));
    }

    @SkipLoginValidation
    @PostMapping("/query")
    public Result query(@RequestBody CarInfo carInfo){
        List<CarInfo> comments = carInfoService.list(buildWrapper(carInfo, CarInfo.class));
        comments.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        return Result.success(comments);
    }



    @SkipLoginValidation
    @GetMapping("/queryByCarId/{id}")
    public Result queryByCarId(@PathVariable("id") Long id){
        QueryWrapper<CarInfo> wrapper = new QueryWrapper<>();
        wrapper.eq("car_id",id);
        return Result.success(carInfoService.list(wrapper));
    }
}
