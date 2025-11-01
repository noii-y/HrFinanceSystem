package com.noy.hr.finance.salary.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.noy.hr.finance.common.web.ApiResponse;
import com.noy.hr.finance.common.web.PageRequest;
import com.noy.hr.finance.common.web.PageResult;
import com.noy.hr.finance.salary.entity.SalaryScheme;
import com.noy.hr.finance.salary.service.SalarySchemeService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/salary/salary-scheme")
@RequiredArgsConstructor
public class SalarySchemeController {

    private final SalarySchemeService salarySchemeService;

    @GetMapping
    public ApiResponse<?> list() {
        return ApiResponse.ok(salarySchemeService.list());
    }

    @GetMapping("/{id}")
    public ApiResponse<?> get(@PathVariable Long id) {
        return ApiResponse.ok(salarySchemeService.getById(id));
    }

    @PostMapping
    public ApiResponse<?> create(@RequestBody SalaryScheme body) {
        return ApiResponse.ok(salarySchemeService.save(body));
    }

    @PutMapping("/{id}")
    public ApiResponse<?> update(@PathVariable Long id, @RequestBody SalaryScheme body) {
        body.setId(id);
        return ApiResponse.ok(salarySchemeService.updateById(body));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<?> delete(@PathVariable Long id) {
        return ApiResponse.ok(salarySchemeService.removeById(id));
    }

    @PostMapping("/search")
    public ApiResponse<PageResult<SalaryScheme>> search(@RequestBody(required = false) SalarySchemeQuery query,
                                                        @RequestParam(required = false) Integer page,
                                                        @RequestParam(required = false) Integer size,
                                                        @RequestParam(required = false) String effectiveDate) {
        PageRequest pr = new PageRequest();
        if (page != null) pr.setPage(page);
        if (size != null) pr.setSize(size);

        Page<SalaryScheme> p = new Page<>(pr.getPage(), pr.getSize());
        LambdaQueryWrapper<SalaryScheme> qw = new LambdaQueryWrapper<>();
        if (query != null) {
            if (query.getCompanyId() != null) qw.eq(SalaryScheme::getCompanyId, query.getCompanyId());
            if (query.getStatus() != null) qw.eq(SalaryScheme::getStatus, query.getStatus());
            if (query.getSchemeCode() != null && !query.getSchemeCode().isEmpty()) qw.like(SalaryScheme::getSchemeCode, query.getSchemeCode());
            if (query.getName() != null && !query.getName().isEmpty()) qw.like(SalaryScheme::getName, query.getName());
        }
        if (effectiveDate != null && !effectiveDate.isEmpty()) {
            qw.eq(SalaryScheme::getEffectiveDate, java.time.LocalDate.parse(effectiveDate));
        }
        Page<SalaryScheme> result = salarySchemeService.page(p, qw);
        return ApiResponse.ok(new PageResult<>(result.getTotal(), result.getRecords()));
    }

    @Data
    public static class SalarySchemeQuery {
        private Long companyId;
        private Integer status;
        private String schemeCode;
        private String name;
    }
}