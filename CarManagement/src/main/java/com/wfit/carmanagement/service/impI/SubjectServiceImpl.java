package com.wfit.carmanagement.service.impI;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wfit.carmanagement.domain.pojo.Subject;
import com.wfit.carmanagement.mapper.SubjectMapper;
import com.wfit.carmanagement.service.SubjectService;
import org.springframework.stereotype.Service;

@Service
public class SubjectServiceImpl extends ServiceImpl<SubjectMapper, Subject> implements SubjectService {
}
