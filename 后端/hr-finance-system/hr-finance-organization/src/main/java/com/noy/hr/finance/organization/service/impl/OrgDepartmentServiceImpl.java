package com.noy.hr.finance.organization.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.organization.entity.OrgDepartment;
import com.noy.hr.finance.organization.mapper.OrgDepartmentMapper;
import com.noy.hr.finance.organization.service.OrgDepartmentService;
import org.springframework.stereotype.Service;

@Service
public class OrgDepartmentServiceImpl extends ServiceImpl<OrgDepartmentMapper, OrgDepartment> implements OrgDepartmentService {
}