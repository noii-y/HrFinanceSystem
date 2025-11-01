package com.noy.hr.finance.salary.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.salary.entity.SalaryScheme;
import com.noy.hr.finance.salary.mapper.SalarySchemeMapper;
import com.noy.hr.finance.salary.service.SalarySchemeService;
import org.springframework.stereotype.Service;

@Service
public class SalarySchemeServiceImpl extends ServiceImpl<SalarySchemeMapper, SalaryScheme> implements SalarySchemeService {
}