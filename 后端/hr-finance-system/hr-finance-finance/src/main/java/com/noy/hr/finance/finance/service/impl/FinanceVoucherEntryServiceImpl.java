package com.noy.hr.finance.finance.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.finance.entity.FinanceVoucherEntry;
import com.noy.hr.finance.finance.mapper.FinanceVoucherEntryMapper;
import com.noy.hr.finance.finance.service.FinanceVoucherEntryService;
import org.springframework.stereotype.Service;

@Service
public class FinanceVoucherEntryServiceImpl extends ServiceImpl<FinanceVoucherEntryMapper, FinanceVoucherEntry> implements FinanceVoucherEntryService {
}