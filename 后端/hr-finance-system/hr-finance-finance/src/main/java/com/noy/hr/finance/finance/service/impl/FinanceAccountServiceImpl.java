package com.noy.hr.finance.finance.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.finance.entity.FinanceAccount;
import com.noy.hr.finance.finance.mapper.FinanceAccountMapper;
import com.noy.hr.finance.finance.service.FinanceAccountService;
import org.springframework.stereotype.Service;

@Service
public class FinanceAccountServiceImpl extends ServiceImpl<FinanceAccountMapper, FinanceAccount> implements FinanceAccountService {
}