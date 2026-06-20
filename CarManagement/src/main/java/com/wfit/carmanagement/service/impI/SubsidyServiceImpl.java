package com.wfit.carmanagement.service.impI;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wfit.carmanagement.domain.pojo.Subsidy;
import com.wfit.carmanagement.mapper.SubsidyMapper;
import com.wfit.carmanagement.service.SubsidyService;
import org.springframework.stereotype.Service;

@Service
public class SubsidyServiceImpl extends ServiceImpl<SubsidyMapper, Subsidy> implements SubsidyService {
}
