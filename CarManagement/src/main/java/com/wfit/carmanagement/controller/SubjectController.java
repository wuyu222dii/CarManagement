package com.wfit.carmanagement.controller;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.wfit.carmanagement.annotate.SkipLoginValidation;
import com.wfit.carmanagement.domain.Result;
import com.wfit.carmanagement.domain.pojo.Subject;
import com.wfit.carmanagement.service.SubjectService;
import com.wfit.carmanagement.utils.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

import static com.wfit.carmanagement.utils.FilterUtils.filterByNonNullFields;

@RequestMapping("/subject")
@RestController
@SkipLoginValidation
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    @GetMapping("/list")
    public Result list(Subject data){
        List<Subject> datas = filterByNonNullFields(subjectService.list(), data);
        Collections.reverse(datas);
        return Result.success(datas);
    }

    @PostMapping("/add")
    public Result add(Subject data){
        return Result.success(subjectService.save(data));
    }

    @GetMapping("/delete/{id}")
    public Result delete(@PathVariable("id")Long id){
        return Result.success(subjectService.removeById(id));
    }

    @PostMapping("/update")
    public Result update(Subject data){
        return Result.success(subjectService.updateById(data));
    }

    @GetMapping("/export")
    public Result exportExcel(HttpServletResponse response,Subject data) throws IOException {
        List<Subject> datas = filterByNonNullFields(subjectService.list(), data);
        // 使用通用的导出方法
        Utils.exportExcel(response, datas, Subject.class, "export.xlsx");
        return Result.success();
    }

    @PostMapping("/import")
    public Result importExcel(@RequestParam("file") MultipartFile file) throws IOException {
        // 获取输入流
        InputStream inputStream = file.getInputStream();

        // 使用通用的导入方法
        Utils.importExcel(inputStream, Subject.class, new AnalysisEventListener<Subject>() {
            @Override
            public void invoke(Subject data, AnalysisContext context) {
                // 处理每一行的数据
                System.out.println("Imported: " + data);
            }

            @Override
            public void doAfterAllAnalysed(AnalysisContext context) {
                // 处理完所有数据后的逻辑
            }
        });
        return Result.success();
    }
}