package com.noy.hr.finance.organization.controller;

import com.noy.hr.finance.organization.entity.OrgEmployee;
import com.noy.hr.finance.organization.service.OrgEmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organization/org-employee")
@RequiredArgsConstructor
public class OrgEmployeeController {

    private final OrgEmployeeService orgEmployeeService;

    @GetMapping
    public List<OrgEmployee> list() {
        return orgEmployeeService.list();
    }

    @GetMapping("/{id}")
    public OrgEmployee get(@PathVariable Long id) {
        return orgEmployeeService.getById(id);
    }

    @PostMapping
    public boolean create(@RequestBody OrgEmployee body) {
        return orgEmployeeService.save(body);
    }

    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody OrgEmployee body) {
        body.setId(id);
        return orgEmployeeService.updateById(body);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return orgEmployeeService.removeById(id);
    }
}
