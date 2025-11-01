package com.noy.hr.finance.auth.controller;

import com.noy.hr.finance.auth.entity.SysMenu;
import com.noy.hr.finance.auth.service.SysMenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth/sys-menu")
@RequiredArgsConstructor
public class SysMenuController {

    private final SysMenuService sysMenuService;

    @GetMapping
    public List<SysMenu> list() {
        return sysMenuService.list();
    }

    @GetMapping("/{id}")
    public SysMenu get(@PathVariable Long id) {
        return sysMenuService.getById(id);
    }

    @PostMapping
    public boolean create(@RequestBody SysMenu body) {
        return sysMenuService.save(body);
    }

    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody SysMenu body) {
        body.setId(id);
        return sysMenuService.updateById(body);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return sysMenuService.removeById(id);
    }
}