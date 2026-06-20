package com.wfit.carmanagement.controller;

import com.alibaba.fastjson.JSONObject;
import com.wfit.carmanagement.annotate.SkipLoginValidation;
import com.wfit.carmanagement.domain.Result;
import com.wfit.carmanagement.domain.pojo.Order;
import com.wfit.carmanagement.domain.pojo.OrderInfo;
import com.wfit.carmanagement.domain.pojo.User;
import com.wfit.carmanagement.service.*;
import com.wfit.carmanagement.utils.DateTimeUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.*;

@RestController
@RequestMapping("/common")
public class CommonController {

    @Value("${file.upload.path}")
    private String uploadPath;

    @SkipLoginValidation
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws IOException {
        String originalFilename = file.getOriginalFilename();
        if(originalFilename == null){
            return Result.error("文件上传失败");
        }
        String substring = originalFilename.substring(originalFilename.indexOf("."));
        String uuid = UUID.randomUUID().toString().replace("-","");
        String fileName = uuid + substring;
        File path = new File(uploadPath);
        if (!path.exists() && !path.mkdirs()) {
            return Result.error("文件上传失败");
        }
        file.transferTo(new File(uploadPath + fileName));
        return Result.success("http://localhost:8081/" + fileName);
    }

    @Autowired
    private UserService userService;

    @Autowired
    private CarInfoService carInfoService;

    @Autowired
    private OrderInfoService orderInfoService;

    @Autowired
    private CarService carService;

    @Autowired
    private OrderService orderService;

    @GetMapping("/analysis")
    public Result analysis(){
        HashMap<String,Object> retMap = new HashMap<>();
        int userSize = userService.list().size();
        int carSize = carService.list().size();
        List<OrderInfo> orderList = orderInfoService.list();
        int orderSize = orderList.size();
        HashMap<String,Double> orderInfoMap = new HashMap<>();
        orderList.forEach(item-> {
            if(orderInfoMap.containsKey(item.getCar())){
                orderInfoMap.put(item.getCar(),orderInfoMap.get(item.getCar())+item.getTotalPrice());
            }else{
                orderInfoMap.put(item.getCar(),item.getTotalPrice());
            }
        });
        // 将 HashMap 转换成 List
        List<Map.Entry<String, Double>> list = new ArrayList<>(orderInfoMap.entrySet());
        System.out.println(list);
        if(list.size() > 5){
            list = list.subList(0,5);
        }
        HashMap<String,Double> orderMap = new HashMap<>();
        List<Order> orderList1 = orderService.list();
        orderList1.forEach(item-> {
            Date createTime = item.getCreateTime();
            String dateTimeParse = DateTimeUtil.dateTimeParse(createTime, "yyyy-MM-dd");
            if(orderMap.containsKey(dateTimeParse)){
                orderMap.put(dateTimeParse,orderMap.get(dateTimeParse)+item.getPrice());
            }else{
                orderMap.put(dateTimeParse,item.getPrice());
            }
        });
        // 将 HashMap 转换成 List
        List<Map.Entry<String, Double>> dayPriceList = new ArrayList<>(orderMap.entrySet());
        if(dayPriceList.size() > 7){
            dayPriceList = dayPriceList.subList(0,7);
        }

        dayPriceList.sort(Map.Entry.comparingByKey());
        HashMap<String, Integer> orderMap1 = new HashMap<>();

        orderList1.forEach(item-> {
            if(orderMap1.containsKey(item.getStatus())){
                orderMap1.put(item.getStatus(),orderMap1.get(item.getStatus())+1);
            }else {
                orderMap1.put(item.getStatus(), 1);
            }
        });
        List<Map.Entry<String, Integer>> orderMapList = new ArrayList<>(orderMap1.entrySet());
        // 根据值排序
        list.sort(Map.Entry.comparingByValue());
        retMap.put("userSize",userSize);
        retMap.put("carSize",carSize);
        retMap.put("orderSize",orderSize);
        retMap.put("carPriceMap", list);
        retMap.put("dayPriceList", dayPriceList);
        retMap.put("orderMapList", orderMapList);
        return Result.success(retMap);
    }
}
