package com.noy.hr.finance.organization.controller;

import com.noy.hr.finance.organization.entity.OrgContract;
import com.noy.hr.finance.organization.service.OrgContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organization/org-contract")
@RequiredArgsConstructor
public class OrgContractController {

    private final OrgContractService orgContractService;

    @GetMapping
    public List<OrgContract> list() {
        return orgContractService.list();
    }

    @GetMapping("/{id}")
    public OrgContract get(@PathVariable Long id) {
        return orgContractService.getById(id);
    }

    @PostMapping
    public boolean create(@RequestBody OrgContract body) {
        return orgContractService.save(body);
    }

    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody OrgContract body) {
        body.setId(id);
        return orgContractService.updateById(body);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return orgContractService.removeById(id);
    }
}