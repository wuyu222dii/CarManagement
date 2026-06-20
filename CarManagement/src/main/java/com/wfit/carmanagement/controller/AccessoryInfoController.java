package com.wfit.carmanagement.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.wfit.carmanagement.domain.Result;
import com.wfit.carmanagement.domain.TokenThreadLocal;
import com.wfit.carmanagement.domain.pojo.AccessoryInfo;
import com.wfit.carmanagement.domain.pojo.Address;
import com.wfit.carmanagement.domain.pojo.Car;
import com.wfit.carmanagement.domain.pojo.CarInfo;
import com.wfit.carmanagement.domain.vo.CarVO;
import com.wfit.carmanagement.service.AccessoryInfoService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

import static com.wfit.carmanagement.utils.FilterUtils.filterByNonNullFields;

@RestController
@RequestMapping("/accessory")
public class AccessoryInfoController {
    @Autowired
    private AccessoryInfoService accessoryInfoService;

    @PostMapping("/saveOrUpdate")
    public Result saveOrUpdate(@RequestBody AccessoryInfo accessoryInfo) {
        return Result.success(accessoryInfoService.saveOrUpdate(accessoryInfo));
    }

    @GetMapping("/list")
    public Result queryUser() {
        return Result.success(accessoryInfoService.list());
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable("id") Long id) {
        return Result.success(accessoryInfoService.removeById(id));
    }

    @PostMapping("/query")
    public Result query(@RequestBody AccessoryInfo accessoryInfo){
        List<AccessoryInfo> comments = filterByNonNullFields(accessoryInfoService.list(), accessoryInfo);
        comments.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        return Result.success(comments);
    }
}
