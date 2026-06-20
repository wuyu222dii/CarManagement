package com.wfit.carmanagement.controller;

import cn.hutool.core.io.resource.ResourceUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.deepoove.poi.XWPFTemplate;
import com.deepoove.poi.data.RowRenderData;
import com.deepoove.poi.data.Rows;
import com.deepoove.poi.data.TableRenderData;
import com.deepoove.poi.data.Tables;
import com.wfit.carmanagement.domain.Result;
import com.wfit.carmanagement.domain.TokenThreadLocal;
import com.wfit.carmanagement.domain.pojo.*;
import com.wfit.carmanagement.domain.vo.BuyVO;
import com.wfit.carmanagement.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.*;

import static com.wfit.carmanagement.utils.FilterUtils.filterByNonNullFields;

@RestController
@RequestMapping("/orderInfo")
public class OrderInfoController {

    @Autowired
    private OrderInfoService orderInfoService;

    @Autowired
    private CarInfoService carInfoService;

//    @Autowired
//    private AddressService addressService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private AccessoryInfoService accessoryInfoService;

    @Autowired
    private NecessaryExpensesService necessaryExpensesService;

    @Autowired
    private CarInsuranceService carInsuranceService;

    @Autowired
    private SubsidyService subsidyService;

    @Value("${file.upload.docxpath}")
    private String uploadPath;

    @PostMapping
    public Result add(@RequestBody OrderInfo orderInfo) {
        return Result.success(orderInfoService.save(orderInfo));
    }

    @PutMapping
    public Result update(@RequestBody OrderInfo orderInfo) {
        return Result.success(orderInfoService.updateById(orderInfo));
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable("id") Long id) {
        return Result.success(orderInfoService.removeById(id));
    }

    @GetMapping("/{id}")
    public Result queryUserById(@PathVariable("id") Long id) {
        return Result.success(orderInfoService.getById(id));
    }

    @GetMapping("/list")
    public Result queryUser() {
        List<OrderInfo> list = orderInfoService.list();
        list.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        return Result.success(list);
    }

    @PostMapping("/query")
    public Result query(@RequestBody OrderInfo orderInfo){
        List<OrderInfo> list = filterByNonNullFields(orderInfoService.list(), orderInfo);
        list.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        return Result.success(list);
    }

    @PostMapping("/buy")
    @Transactional
    public Result buy(@RequestBody BuyVO buyVO){
        CarInfo carInfo = carInfoService.getById(buyVO.getCarInfoId());
        Long userId = TokenThreadLocal.getUserId();
        Order order = new Order();
        order.setDeposit(buyVO.getDeposit());
        // 用户信息
        order.setUserId(userId);
        // 状态
        order.setStatus("待支付");
        // 价格
        order.setPrice(buyVO.getTotalPrice());
        // 时间
        order.setCreateTime(new Date());
        order.setPayStatus(buyVO.getPayStatus());
        orderService.save(order);


        OrderInfo orderInfo = new OrderInfo();
        orderInfo.setOrderId(order.getId());
        orderInfo.setCar(carInfo.getName());
        orderInfo.setCount(buyVO.getCount());
        orderInfo.setPrice(carInfo.getPrice());
        orderInfo.setTotalPrice(buyVO.getTotalPrice());
        orderInfo.setAddress(buyVO.getAddress());
        orderInfo.setAccessoryIds(buyVO.getAccessoryIds());
        orderInfo.setInsuranceIds(buyVO.getInsuranceIds());
        orderInfo.setNecessaryIds(buyVO.getNecessaryIds());
        orderInfo.setContractInfo(buyVO.getContractInfo());
        orderInfo.setCarInfoId(buyVO.getCarInfoId());
        orderInfoService.save(orderInfo);


        //修改库存
        return Result.success("下单成功");
    }


    @GetMapping("/queryByOrderId/{id}")
    public Result queryByOrderId(@PathVariable("id") Long id){
        QueryWrapper<OrderInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("order_id",id);
        List<OrderInfo> list = orderInfoService.list(queryWrapper);
        for (OrderInfo orderInfo : list) {

            if(StringUtils.checkValNotNull(orderInfo.getAccessoryIds())){
                LambdaQueryWrapper<AccessoryInfo> accessoryInfoLambdaQueryWrapper = new LambdaQueryWrapper<>();
                accessoryInfoLambdaQueryWrapper.in(AccessoryInfo::getId,Arrays.asList(orderInfo.getAccessoryIds().split(",")));
                List<AccessoryInfo> accessoryInfoList = accessoryInfoService.list(accessoryInfoLambdaQueryWrapper);
                orderInfo.setAccessoryInfoList(accessoryInfoList);
            }

            if(StringUtils.checkValNotNull(orderInfo.getInsuranceIds())){
                LambdaQueryWrapper<CarInsurance> carInsuranceLambdaQueryWrapper = new LambdaQueryWrapper<>();
                carInsuranceLambdaQueryWrapper.in(CarInsurance::getId,Arrays.asList(orderInfo.getInsuranceIds().split(",")));
                List<CarInsurance> carInsuranceList = carInsuranceService.list(carInsuranceLambdaQueryWrapper);
                orderInfo.setInsuranceList(carInsuranceList);
            }

            if(StringUtils.checkValNotNull(orderInfo.getNecessaryIds())){
                LambdaQueryWrapper<NecessaryExpenses> necessaryExpensesLambdaQueryWrapper = new LambdaQueryWrapper<>();
                necessaryExpensesLambdaQueryWrapper.in(NecessaryExpenses::getId,Arrays.asList(orderInfo.getNecessaryIds().split(",")));
                List<NecessaryExpenses> necessaryExpensesList = necessaryExpensesService.list(necessaryExpensesLambdaQueryWrapper);
                orderInfo.setNecessaryList(necessaryExpensesList);
            }
        }
        list.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        return Result.success(list);
    }

    @PostMapping("/generateContract")
    @Transactional
    public Result generateContract(@RequestBody BuyVO buyVO){

        String uuid = UUID.randomUUID().toString().replace("-","");
        String fileName = uuid + ".docx";
        try {
            InputStream stream = ResourceUtil.getStream("classpath:static/template.docx");

            CarInfo carInfo = carInfoService.getById(buyVO.getCarInfoId());

            List<Subsidy> subsidies = subsidyService.list();
            Map<String,Object> map = new HashMap<>();
            map.put("userName", "测试");
            map.put("subsidy", subsidies.isEmpty() ? 0 : subsidies.get(0).getMoney());
            map.put("car",carInfo.getName());
            map.put("total_price",buyVO.getTotalPrice());
            map.put("price",carInfo.getPrice());
            map.put("date", new SimpleDateFormat("yyyy-MM-dd").format(new Date()));

            RowRenderData row0 = Rows.of("配件分类", "配件名称","配件描述","配件价格").textColor("FFFFFF")
                    .bgColor("4472C4").center().create();

            LambdaQueryWrapper<AccessoryInfo> accessoryInfoLambdaQueryWrapper = new LambdaQueryWrapper<>();
            accessoryInfoLambdaQueryWrapper.in(AccessoryInfo::getId,Arrays.asList(buyVO.getAccessoryIds().split(",")));
            List<AccessoryInfo> accessoryInfoList = accessoryInfoService.list(accessoryInfoLambdaQueryWrapper);

            List<RowRenderData> rowRenderDataList = new ArrayList<>();
            rowRenderDataList.add(row0);
            for (AccessoryInfo accessoryInfo : accessoryInfoList) {
                rowRenderDataList.add(Rows.create(accessoryInfo.getAccessoryType(),accessoryInfo.getAccessoryName(),accessoryInfo.getAccessoryContent(),String.valueOf(accessoryInfo.getAccessoryPrice())));
            }

            map.put("accessoryTable", Tables.create(rowRenderDataList.toArray(rowRenderDataList.stream().toArray(RowRenderData[]::new))));

            LambdaQueryWrapper<CarInsurance> carInsuranceLambdaQueryWrapper = new LambdaQueryWrapper<>();
            carInsuranceLambdaQueryWrapper.in(CarInsurance::getId,Arrays.asList(buyVO.getInsuranceIds().split(",")));
            List<CarInsurance> carInsuranceList = carInsuranceService.list(carInsuranceLambdaQueryWrapper);

            row0 = Rows.of("保险名称", "保险描述","保险价格").textColor("FFFFFF")
                    .bgColor("4472C4").center().create();
            rowRenderDataList = new ArrayList<>();

            rowRenderDataList.add(row0);
            for (CarInsurance insurance : carInsuranceList) {
                rowRenderDataList.add(Rows.create(insurance.getInsuranceName(),insurance.getInsuranceContent(),String.valueOf(insurance.getInsurancePrice())));
            }

            map.put("insuranceTable", Tables.create(rowRenderDataList.toArray(rowRenderDataList.stream().toArray(RowRenderData[]::new))));

            LambdaQueryWrapper<NecessaryExpenses> necessaryExpensesLambdaQueryWrapper = new LambdaQueryWrapper<>();
            necessaryExpensesLambdaQueryWrapper.in(NecessaryExpenses::getId,Arrays.asList(buyVO.getNecessaryIds().split(",")));
            List<NecessaryExpenses> necessaryExpensesList = necessaryExpensesService.list(necessaryExpensesLambdaQueryWrapper);

            row0 = Rows.of("名称","价格").textColor("FFFFFF")
                    .bgColor("4472C4").center().create();
            rowRenderDataList = new ArrayList<>();
            rowRenderDataList.add(row0);
            for (NecessaryExpenses necessaryExpenses : necessaryExpensesList) {
                rowRenderDataList.add(Rows.create(necessaryExpenses.getNecessaryName(),String.valueOf(necessaryExpenses.getNecessaryPrice())));
            }

            map.put("necessaryTable", Tables.create(rowRenderDataList.toArray(rowRenderDataList.stream().toArray(RowRenderData[]::new))));

            XWPFTemplate template = XWPFTemplate.compile(stream).render(map);

            File dir = new File(uploadPath);
            if (!dir.exists() && !dir.mkdirs()) {
                return Result.error("合同目录创建失败");
            }
            File outFile = new File(dir, fileName);
            template.writeAndClose(new FileOutputStream(outFile));
            if (!outFile.exists()) {
                return Result.error("合同文件生成失败");
            }
        } catch (IOException e) {
            e.printStackTrace();
            return Result.error("合同生成异常：" + e.getMessage());
        }

        // 经 webpack 代理 /api -> 8080，或直连后端均可访问
        return Result.success("成功", "/api/contract/" + fileName);
    }


}
