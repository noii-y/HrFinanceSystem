package com.noy.hr.finance.auth.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.noy.hr.finance.auth.entity.SysMenu;
import com.noy.hr.finance.auth.mapper.SysMenuMapper;
import com.noy.hr.finance.auth.service.SysMenuService;
import org.springframework.stereotype.Service;

@Service
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenu> implements SysMenuService {
}