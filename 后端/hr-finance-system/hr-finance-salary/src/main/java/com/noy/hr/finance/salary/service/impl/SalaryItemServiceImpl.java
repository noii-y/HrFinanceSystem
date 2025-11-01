package com.noy.hr.finance.salary.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.salary.entity.SalaryItem;
import com.noy.hr.finance.salary.mapper.SalaryItemMapper;
import com.noy.hr.finance.salary.service.SalaryItemService;
import org.springframework.stereotype.Service;

@Service
public class SalaryItemServiceImpl extends ServiceImpl<SalaryItemMapper, SalaryItem> implements SalaryItemService {
}