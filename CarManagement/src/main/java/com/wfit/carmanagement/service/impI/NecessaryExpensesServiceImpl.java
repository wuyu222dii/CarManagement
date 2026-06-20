package com.wfit.carmanagement.service.impI;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wfit.carmanagement.domain.pojo.NecessaryExpenses;
import com.wfit.carmanagement.mapper.NecessaryExpensesMapper;
import com.wfit.carmanagement.service.NecessaryExpensesService;
import org.springframework.stereotype.Service;

@Service
public class NecessaryExpensesServiceImpl extends ServiceImpl<NecessaryExpensesMapper, NecessaryExpenses> implements NecessaryExpensesService {
}
