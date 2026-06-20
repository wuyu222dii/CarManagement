package com.wfit.carmanagement.controller;

import com.wfit.carmanagement.annotate.RequireAdmin;
import com.wfit.carmanagement.annotate.SkipLoginValidation;
import com.wfit.carmanagement.domain.Result;
import com.wfit.carmanagement.domain.pojo.CarInsurance;
import com.wfit.carmanagement.service.CarInsuranceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.wfit.carmanagement.utils.QueryHelper.buildWrapper;

@RestController
@RequestMapping("/insurance")
public class CarInsuranceController {

    @Autowired
    private CarInsuranceService carInsuranceService;

    @RequireAdmin
    @PostMapping("/saveOrUpdate")
    public Result saveOrUpdate(@RequestBody CarInsurance carInsurance) {
        return Result.success(carInsuranceService.saveOrUpdate(carInsurance));
    }

    @SkipLoginValidation
    @GetMapping("/list")
    public Result queryUser() {
        return Result.success(carInsuranceService.list());
    }

    @RequireAdmin
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable("id") Long id) {
        return Result.success(carInsuranceService.removeById(id));
    }

    @SkipLoginValidation
    @PostMapping("/query")
    public Result query(@RequestBody CarInsurance carInsurance) {
        List<CarInsurance> comments = carInsuranceService.list(buildWrapper(carInsurance, CarInsurance.class));
        comments.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        return Result.success(comments);
    }
}
