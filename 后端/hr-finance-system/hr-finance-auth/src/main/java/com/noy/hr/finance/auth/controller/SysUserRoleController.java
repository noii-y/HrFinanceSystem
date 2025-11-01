package com.noy.hr.finance.auth.controller;

import com.noy.hr.finance.auth.entity.SysUserRole;
import com.noy.hr.finance.auth.service.SysUserRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth/sys-user-role")
@RequiredArgsConstructor
public class SysUserRoleController {

    private final SysUserRoleService sysUserRoleService;

    @GetMapping
    public List<SysUserRole> list() {
        return sysUserRoleService.list();
    }

    @GetMapping("/{id}")
    public SysUserRole get(@PathVariable Long id) {
        return sysUserRoleService.getById(id);
    }

    @PostMapping
    public boolean create(@RequestBody SysUserRole body) {
        return sysUserRoleService.save(body);
    }

    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody SysUserRole body) {
        body.setId(id);
        return sysUserRoleService.updateById(body);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return sysUserRoleService.removeById(id);
    }
}