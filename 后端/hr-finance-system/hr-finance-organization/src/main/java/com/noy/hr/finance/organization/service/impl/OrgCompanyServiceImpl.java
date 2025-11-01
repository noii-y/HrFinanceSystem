package com.noy.hr.finance.organization.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.organization.entity.OrgCompany;
import com.noy.hr.finance.organization.mapper.OrgCompanyMapper;
import com.noy.hr.finance.organization.service.OrgCompanyService;
import org.springframework.stereotype.Service;

@Service
public class OrgCompanyServiceImpl extends ServiceImpl<OrgCompanyMapper, OrgCompany> implements OrgCompanyService {
}