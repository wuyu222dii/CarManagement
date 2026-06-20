package com.wfit.carmanagement.controller;

import com.wfit.carmanagement.domain.Result;
import com.wfit.carmanagement.domain.pojo.AccessoryInfo;
import com.wfit.carmanagement.domain.pojo.Subsidy;
import com.wfit.carmanagement.service.SubsidyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.wfit.carmanagement.utils.FilterUtils.filterByNonNullFields;

@RestController
@RequestMapping("/subsidy")
public class SubsidyController {

    @Autowired
    private SubsidyService subsidyService;

    @PostMapping("/saveOrUpdate")
    public Result saveOrUpdate(@RequestBody Subsidy subsidy) {
        return Result.success(subsidyService.saveOrUpdate(subsidy));
    }

    @GetMapping("/list")
    public Result queryUser() {
        return Result.success(subsidyService.list());
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable("id") Long id) {
        return Result.success(subsidyService.removeById(id));
    }

    @PostMapping("/query")
    public Result query(@RequestBody Subsidy subsidy){
        List<Subsidy> comments = filterByNonNullFields(subsidyService.list(), subsidy);
        comments.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        return Result.success(comments);
    }
}
