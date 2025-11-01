package com.noy.hr.finance.salary.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.salary.entity.SalaryResult;
import com.noy.hr.finance.salary.mapper.SalaryResultMapper;
import com.noy.hr.finance.salary.service.SalaryResultService;
import org.springframework.stereotype.Service;

@Service
public class SalaryResultServiceImpl extends ServiceImpl<SalaryResultMapper, SalaryResult> implements SalaryResultService {
}