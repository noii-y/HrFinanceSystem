package com.noy.hr.finance.salary.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.salary.entity.SalaryCalcBatch;
import com.noy.hr.finance.salary.mapper.SalaryCalcBatchMapper;
import com.noy.hr.finance.salary.service.SalaryCalcBatchService;
import org.springframework.stereotype.Service;

@Service
public class SalaryCalcBatchServiceImpl extends ServiceImpl<SalaryCalcBatchMapper, SalaryCalcBatch> implements SalaryCalcBatchService {
}