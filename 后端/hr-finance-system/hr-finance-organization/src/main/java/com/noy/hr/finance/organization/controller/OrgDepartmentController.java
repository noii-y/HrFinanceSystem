package com.noy.hr.finance.organization.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.noy.hr.finance.common.web.ApiResponse;
import com.noy.hr.finance.common.web.PageRequest;
import com.noy.hr.finance.common.web.PageResult;
import com.noy.hr.finance.organization.entity.OrgDepartment;
import com.noy.hr.finance.organization.service.OrgDepartmentService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organization/org-department")
@RequiredArgsConstructor
public class OrgDepartmentController {

    private final OrgDepartmentService orgDepartmentService;

    @GetMapping
    public ApiResponse<List<OrgDepartment>> list() {
        return ApiResponse.ok(orgDepartmentService.list());
    }

    @GetMapping("/{id}")
    public ApiResponse<OrgDepartment> get(@PathVariable Long id) {
        return ApiResponse.ok(orgDepartmentService.getById(id));
    }

    @PostMapping
    public ApiResponse<Boolean> create(@RequestBody OrgDepartment body) {
        return ApiResponse.ok(orgDepartmentService.save(body));
    }

    @PutMapping("/{id}")
    public ApiResponse<Boolean> update(@PathVariable Long id, @RequestBody OrgDepartment body) {
        body.setId(id);
        return ApiResponse.ok(orgDepartmentService.updateById(body));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Boolean> delete(@PathVariable Long id) {
        return ApiResponse.ok(orgDepartmentService.removeById(id));
    }

    @PostMapping("/search")
    public ApiResponse<PageResult<OrgDepartment>> search(@RequestBody DepartmentQuery query) {
        PageRequest pr = query.getPage();
        LambdaQueryWrapper<OrgDepartment> qw = new LambdaQueryWrapper<>();
        if (query.getCompanyId() != null) qw.eq(OrgDepartment::getCompanyId, query.getCompanyId());
        if (query.getParentId() != null) qw.eq(OrgDepartment::getParentId, query.getParentId());
        if (query.getStatus() != null) qw.eq(OrgDepartment::getStatus, query.getStatus());
        if (query.getDeptCode() != null && !query.getDeptCode().isEmpty()) qw.like(OrgDepartment::getDeptCode, query.getDeptCode());
        if (query.getName() != null && !query.getName().isEmpty()) qw.like(OrgDepartment::getName, query.getName());
        Page<OrgDepartment> page = orgDepartmentService.page(new Page<>(pr.getPage(), pr.getSize()), qw);
        return ApiResponse.ok(new PageResult<>(page.getTotal(), page.getRecords()));
    }

    @Data
    public static class DepartmentQuery {
        private PageRequest page = new PageRequest();
        private Long companyId;
        private Long parentId;
        private String deptCode;
        private String name;
        private Integer status;
    }
}