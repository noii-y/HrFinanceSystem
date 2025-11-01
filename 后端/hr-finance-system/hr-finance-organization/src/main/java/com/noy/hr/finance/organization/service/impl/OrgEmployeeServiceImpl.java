package com.noy.hr.finance.organization.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.organization.entity.OrgEmployee;
import com.noy.hr.finance.organization.mapper.OrgEmployeeMapper;
import com.noy.hr.finance.organization.service.OrgEmployeeService;
import org.springframework.stereotype.Service;

@Service
public class OrgEmployeeServiceImpl extends ServiceImpl<OrgEmployeeMapper, OrgEmployee> implements OrgEmployeeService {
}