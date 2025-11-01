package com.noy.hr.finance.salary.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.salary.entity.SalaryGroup;
import com.noy.hr.finance.salary.mapper.SalaryGroupMapper;
import com.noy.hr.finance.salary.service.SalaryGroupService;
import org.springframework.stereotype.Service;

@Service
public class SalaryGroupServiceImpl extends ServiceImpl<SalaryGroupMapper, SalaryGroup> implements SalaryGroupService {
}