package com.wfit.carmanagement.controller;

import com.wfit.carmanagement.annotate.RequireAdmin;
import com.wfit.carmanagement.annotate.SkipLoginValidation;
import com.wfit.carmanagement.domain.Result;
import com.wfit.carmanagement.domain.pojo.AccessoryInfo;
import com.wfit.carmanagement.service.AccessoryInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.wfit.carmanagement.utils.QueryHelper.buildWrapper;

@RestController
@RequestMapping("/accessory")
public class AccessoryInfoController {

    @Autowired
    private AccessoryInfoService accessoryInfoService;

    @RequireAdmin
    @PostMapping("/saveOrUpdate")
    public Result saveOrUpdate(@RequestBody AccessoryInfo accessoryInfo) {
        return Result.success(accessoryInfoService.saveOrUpdate(accessoryInfo));
    }

    @SkipLoginValidation
    @GetMapping("/list")
    public Result queryUser() {
        return Result.success(accessoryInfoService.list());
    }

    @RequireAdmin
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable("id") Long id) {
        return Result.success(accessoryInfoService.removeById(id));
    }

    @SkipLoginValidation
    @PostMapping("/query")
    public Result query(@RequestBody AccessoryInfo accessoryInfo) {
        List<AccessoryInfo> comments = accessoryInfoService.list(buildWrapper(accessoryInfo, AccessoryInfo.class));
        comments.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        return Result.success(comments);
    }
}
