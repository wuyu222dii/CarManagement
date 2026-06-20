package com.wfit.carmanagement.controller;

import com.wfit.carmanagement.domain.Result;
import com.wfit.carmanagement.domain.pojo.AccessoryInfo;
import com.wfit.carmanagement.domain.pojo.NecessaryExpenses;
import com.wfit.carmanagement.service.NecessaryExpensesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.wfit.carmanagement.utils.FilterUtils.filterByNonNullFields;

@RestController
@RequestMapping("/necessary")
public class NecessaryExpensesController {

    @Autowired
    private NecessaryExpensesService necessaryExpensesService;

    @PostMapping("/saveOrUpdate")
    public Result saveOrUpdate(@RequestBody NecessaryExpenses necessaryExpenses) {
        return Result.success(necessaryExpensesService.saveOrUpdate(necessaryExpenses));
    }

    @GetMapping("/list")
    public Result queryUser() {
        return Result.success(necessaryExpensesService.list());
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable("id") Long id) {
        return Result.success(necessaryExpensesService.removeById(id));
    }

    @PostMapping("/query")
    public Result query(@RequestBody NecessaryExpenses necessaryExpenses){
        List<NecessaryExpenses> comments = filterByNonNullFields(necessaryExpensesService.list(), necessaryExpenses);
        comments.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        return Result.success(comments);
    }
}
