package com.noy.hr.finance.auth.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.auth.entity.SysRoleMenu;
import com.noy.hr.finance.auth.mapper.SysRoleMenuMapper;
import com.noy.hr.finance.auth.service.SysRoleMenuService;
import org.springframework.stereotype.Service;

@Service
public class SysRoleMenuServiceImpl extends ServiceImpl<SysRoleMenuMapper, SysRoleMenu> implements SysRoleMenuService {
}