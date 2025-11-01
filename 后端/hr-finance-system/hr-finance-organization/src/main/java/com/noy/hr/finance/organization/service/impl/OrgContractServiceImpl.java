package com.noy.hr.finance.organization.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.organization.entity.OrgContract;
import com.noy.hr.finance.organization.mapper.OrgContractMapper;
import com.noy.hr.finance.organization.service.OrgContractService;
import org.springframework.stereotype.Service;

@Service
public class OrgContractServiceImpl extends ServiceImpl<OrgContractMapper, OrgContract> implements OrgContractService {
}