package com.noy.hr.finance.auth.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.auth.entity.SysUserRole;
import com.noy.hr.finance.auth.mapper.SysUserRoleMapper;
import com.noy.hr.finance.auth.service.SysUserRoleService;
import org.springframework.stereotype.Service;

@Service
public class SysUserRoleServiceImpl extends ServiceImpl<SysUserRoleMapper, SysUserRole> implements SysUserRoleService {
}