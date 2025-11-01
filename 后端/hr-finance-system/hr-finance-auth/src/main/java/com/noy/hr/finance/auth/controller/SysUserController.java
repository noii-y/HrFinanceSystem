package com.noy.hr.finance.auth.controller;

import com.noy.hr.finance.auth.entity.SysUser;
import com.noy.hr.finance.auth.service.SysUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth/sys-user")
@RequiredArgsConstructor
public class SysUserController {

    private final SysUserService sysUserService;

    @GetMapping
    public List<SysUser> list() {
        return sysUserService.list();
    }

    @GetMapping("/{id}")
    public SysUser get(@PathVariable Long id) {
        return sysUserService.getById(id);
    }

    @PostMapping
    public boolean create(@RequestBody SysUser body) {
        return sysUserService.save(body);
    }

    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody SysUser body) {
        body.setId(id);
        return sysUserService.updateById(body);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return sysUserService.removeById(id);
    }
}