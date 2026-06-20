package com.wfit.carmanagement.controller;

import com.wfit.carmanagement.domain.Result;
import com.wfit.carmanagement.domain.pojo.AccessoryInfo;
import com.wfit.carmanagement.domain.pojo.CarInsurance;
import com.wfit.carmanagement.service.CarInsuranceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.wfit.carmanagement.utils.FilterUtils.filterByNonNullFields;

@RestController
@RequestMapping("/insurance")
public class CarInsuranceController {

    @Autowired
    private CarInsuranceService carInsuranceService;

    @PostMapping("/saveOrUpdate")
    public Result saveOrUpdate(@RequestBody CarInsurance carInsurance) {
        return Result.success(carInsuranceService.saveOrUpdate(carInsurance));
    }

    @GetMapping("/list")
    public Result queryUser() {
        return Result.success(carInsuranceService.list());
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable("id") Long id) {
        return Result.success(carInsuranceService.removeById(id));
    }

    @PostMapping("/query")
    public Result query(@RequestBody CarInsurance carInsurance){
        List<CarInsurance> comments = filterByNonNullFields(carInsuranceService.list(), carInsurance);
        comments.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        return Result.success(comments);
    }
}
