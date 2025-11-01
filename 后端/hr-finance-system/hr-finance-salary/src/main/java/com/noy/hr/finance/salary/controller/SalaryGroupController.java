package com.noy.hr.finance.salary.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.noy.hr.finance.common.web.ApiResponse;
import com.noy.hr.finance.common.web.PageRequest;
import com.noy.hr.finance.common.web.PageResult;
import com.noy.hr.finance.salary.entity.SalaryGroup;
import com.noy.hr.finance.salary.service.SalaryGroupService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/salary/salary-group")
@RequiredArgsConstructor
public class SalaryGroupController {

    private final SalaryGroupService salaryGroupService;

    @GetMapping
    public ApiResponse<?> list() {
        return ApiResponse.ok(salaryGroupService.list());
    }

    @GetMapping("/{id}")
    public ApiResponse<?> get(@PathVariable Long id) {
        return ApiResponse.ok(salaryGroupService.getById(id));
    }

    @PostMapping
    public ApiResponse<?> create(@RequestBody SalaryGroup body) {
        return ApiResponse.ok(salaryGroupService.save(body));
    }

    @PutMapping("/{id}")
    public ApiResponse<?> update(@PathVariable Long id, @RequestBody SalaryGroup body) {
        body.setId(id);
        return ApiResponse.ok(salaryGroupService.updateById(body));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<?> delete(@PathVariable Long id) {
        return ApiResponse.ok(salaryGroupService.removeById(id));
    }

    @PostMapping("/search")
    public ApiResponse<PageResult<SalaryGroup>> search(@RequestBody(required = false) SalaryGroupQuery query,
                                                       @RequestParam(required = false) Integer page,
                                                       @RequestParam(required = false) Integer size) {
        PageRequest pr = new PageRequest();
        if (page != null) pr.setPage(page);
        if (size != null) pr.setSize(size);

        Page<SalaryGroup> p = new Page<>(pr.getPage(), pr.getSize());
        LambdaQueryWrapper<SalaryGroup> qw = new LambdaQueryWrapper<>();
        if (query != null) {
            if (query.getCompanyId() != null) qw.eq(SalaryGroup::getCompanyId, query.getCompanyId());
            if (query.getSchemeId() != null) qw.eq(SalaryGroup::getSchemeId, query.getSchemeId());
            if (query.getDeptId() != null) qw.eq(SalaryGroup::getDeptId, query.getDeptId());
            if (query.getStatus() != null) qw.eq(SalaryGroup::getStatus, query.getStatus());
            if (query.getGroupCode() != null && !query.getGroupCode().isEmpty()) qw.like(SalaryGroup::getGroupCode, query.getGroupCode());
            if (query.getName() != null && !query.getName().isEmpty()) qw.like(SalaryGroup::getName, query.getName());
        }
        Page<SalaryGroup> result = salaryGroupService.page(p, qw);
        return ApiResponse.ok(new PageResult<>(result.getTotal(), result.getRecords()));
    }

    @Data
    public static class SalaryGroupQuery {
        private Long companyId;
        private Long schemeId;
        private Long deptId;
        private Integer status;
        private String groupCode;
        private String name;
    }
}