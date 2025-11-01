package com.noy.hr.finance.salary.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.noy.hr.finance.common.web.ApiResponse;
import com.noy.hr.finance.common.web.PageRequest;
import com.noy.hr.finance.common.web.PageResult;
import com.noy.hr.finance.salary.entity.SalaryResult;
import com.noy.hr.finance.salary.service.SalaryResultService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/salary/salary-result")
@RequiredArgsConstructor
public class SalaryResultController {

    private final SalaryResultService salaryResultService;

    @GetMapping
    public ApiResponse<?> list() {
        return ApiResponse.ok(salaryResultService.list());
    }

    @GetMapping("/{id}")
    public ApiResponse<?> get(@PathVariable Long id) {
        return ApiResponse.ok(salaryResultService.getById(id));
    }

    @PostMapping
    public ApiResponse<?> create(@RequestBody SalaryResult body) {
        return ApiResponse.ok(salaryResultService.save(body));
    }

    @PutMapping("/{id}")
    public ApiResponse<?> update(@PathVariable Long id, @RequestBody SalaryResult body) {
        body.setId(id);
        return ApiResponse.ok(salaryResultService.updateById(body));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<?> delete(@PathVariable Long id) {
        return ApiResponse.ok(salaryResultService.removeById(id));
    }

    @PostMapping("/search")
    public ApiResponse<PageResult<SalaryResult>> search(@RequestBody(required = false) SalaryResultQuery query,
                                                        @RequestParam(required = false) Integer page,
                                                        @RequestParam(required = false) Integer size) {
        PageRequest pr = new PageRequest();
        if (page != null) pr.setPage(page);
        if (size != null) pr.setSize(size);

        Page<SalaryResult> p = new Page<>(pr.getPage(), pr.getSize());
        LambdaQueryWrapper<SalaryResult> qw = new LambdaQueryWrapper<>();
        if (query != null) {
            if (query.getBatchId() != null) qw.eq(SalaryResult::getBatchId, query.getBatchId());
            if (query.getEmployeeId() != null) qw.eq(SalaryResult::getEmployeeId, query.getEmployeeId());
            if (query.getIssued() != null) qw.eq(SalaryResult::getIssued, query.getIssued());
        }
        Page<SalaryResult> result = salaryResultService.page(p, qw);
        return ApiResponse.ok(new PageResult<>(result.getTotal(), result.getRecords()));
    }

    @Data
    public static class SalaryResultQuery {
        private Long batchId;
        private Long employeeId;
        private Integer issued;
    }
}