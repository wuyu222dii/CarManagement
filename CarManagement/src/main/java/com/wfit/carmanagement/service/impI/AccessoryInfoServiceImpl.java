package com.wfit.carmanagement.service.impI;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wfit.carmanagement.domain.pojo.AccessoryInfo;
import com.wfit.carmanagement.mapper.AccessoryInfoMapper;
import com.wfit.carmanagement.service.AccessoryInfoService;
import org.springframework.stereotype.Service;

@Service
public class AccessoryInfoServiceImpl extends ServiceImpl<AccessoryInfoMapper, AccessoryInfo> implements AccessoryInfoService {
}
