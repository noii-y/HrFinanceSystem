package com.noy.hr.finance.auth.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.auth.entity.SysDataPermission;
import com.noy.hr.finance.auth.mapper.SysDataPermissionMapper;
import com.noy.hr.finance.auth.service.SysDataPermissionService;
import org.springframework.stereotype.Service;

@Service
public class SysDataPermissionServiceImpl extends ServiceImpl<SysDataPermissionMapper, SysDataPermission> implements SysDataPermissionService {
}