package com.noy.hr.finance.finance.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.finance.entity.FinanceCostAllocation;
import com.noy.hr.finance.finance.mapper.FinanceCostAllocationMapper;
import com.noy.hr.finance.finance.service.FinanceCostAllocationService;
import org.springframework.stereotype.Service;

@Service
public class FinanceCostAllocationServiceImpl extends ServiceImpl<FinanceCostAllocationMapper, FinanceCostAllocation> implements FinanceCostAllocationService {
}