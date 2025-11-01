package com.noy.hr.finance.auth.controller;

import com.noy.hr.finance.auth.entity.SysDataPermission;
import com.noy.hr.finance.auth.service.SysDataPermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth/sys-data-permission")
@RequiredArgsConstructor
public class SysDataPermissionController {

    private final SysDataPermissionService sysDataPermissionService;

    @GetMapping
    public List<SysDataPermission> list() {
        return sysDataPermissionService.list();
    }

    @GetMapping("/{id}")
    public SysDataPermission get(@PathVariable Long id) {
        return sysDataPermissionService.getById(id);
    }

    @PostMapping
    public boolean create(@RequestBody SysDataPermission body) {
        return sysDataPermissionService.save(body);
    }

    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody SysDataPermission body) {
        body.setId(id);
        return sysDataPermissionService.updateById(body);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return sysDataPermissionService.removeById(id);
    }
}