package com.noy.hr.finance.auth.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.auth.entity.SysUser;
import com.noy.hr.finance.auth.mapper.SysUserMapper;
import com.noy.hr.finance.auth.service.SysUserService;
import org.springframework.stereotype.Service;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {
}