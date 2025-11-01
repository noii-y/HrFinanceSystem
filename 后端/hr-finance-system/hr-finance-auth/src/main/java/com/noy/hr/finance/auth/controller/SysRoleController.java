package com.noy.hr.finance.auth.controller;

import com.noy.hr.finance.auth.entity.SysRole;
import com.noy.hr.finance.auth.service.SysRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth/sys-role")
@RequiredArgsConstructor
public class SysRoleController {

    private final SysRoleService sysRoleService;

    @GetMapping
    public List<SysRole> list() {
        return sysRoleService.list();
    }

    @GetMapping("/{id}")
    public SysRole get(@PathVariable Long id) {
        return sysRoleService.getById(id);
    }

    @PostMapping
    public boolean create(@RequestBody SysRole body) {
        return sysRoleService.save(body);
    }

    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody SysRole body) {
        body.setId(id);
        return sysRoleService.updateById(body);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return sysRoleService.removeById(id);
    }
}