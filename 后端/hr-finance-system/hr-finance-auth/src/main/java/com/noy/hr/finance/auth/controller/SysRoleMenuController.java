package com.noy.hr.finance.auth.controller;

import com.noy.hr.finance.auth.entity.SysRoleMenu;
import com.noy.hr.finance.auth.service.SysRoleMenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth/sys-role-menu")
@RequiredArgsConstructor
public class SysRoleMenuController {

    private final SysRoleMenuService sysRoleMenuService;

    @GetMapping
    public List<SysRoleMenu> list() {
        return sysRoleMenuService.list();
    }

    @GetMapping("/{id}")
    public SysRoleMenu get(@PathVariable Long id) {
        return sysRoleMenuService.getById(id);
    }

    @PostMapping
    public boolean create(@RequestBody SysRoleMenu body) {
        return sysRoleMenuService.save(body);
    }

    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody SysRoleMenu body) {
        body.setId(id);
        return sysRoleMenuService.updateById(body);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return sysRoleMenuService.removeById(id);
    }
}