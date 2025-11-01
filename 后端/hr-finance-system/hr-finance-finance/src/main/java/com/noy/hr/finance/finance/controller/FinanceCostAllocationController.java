package com.noy.hr.finance.finance.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.noy.hr.finance.common.web.ApiResponse;
import com.noy.hr.finance.common.web.PageRequest;
import com.noy.hr.finance.common.web.PageResult;
import com.noy.hr.finance.finance.entity.FinanceCostAllocation;
import com.noy.hr.finance.finance.service.FinanceCostAllocationService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/finance/finance-cost-allocation")
@RequiredArgsConstructor
public class FinanceCostAllocationController {

    private final FinanceCostAllocationService financeCostAllocationService;

    @GetMapping("/{id}")
    public ApiResponse<FinanceCostAllocation> get(@PathVariable Long id) {
        return ApiResponse.ok(financeCostAllocationService.getById(id));
    }

    @PostMapping
    public ApiResponse<Boolean> create(@RequestBody FinanceCostAllocation body) {
        return ApiResponse.ok(financeCostAllocationService.save(body));
    }

    @PutMapping("/{id}")
    public ApiResponse<Boolean> update(@PathVariable Long id, @RequestBody FinanceCostAllocation body) {
        body.setId(id);
        return ApiResponse.ok(financeCostAllocationService.updateById(body));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Boolean> delete(@PathVariable Long id) {
        return ApiResponse.ok(financeCostAllocationService.removeById(id));
    }

    @PostMapping("/search")
    public ApiResponse<PageResult<FinanceCostAllocation>> search(@RequestBody FinanceCostAllocationQuery query) {
        PageRequest pageReq = query.getPage();
        LambdaQueryWrapper<FinanceCostAllocation> wrapper = new LambdaQueryWrapper<>();
        if (query.getCompanyId() != null) wrapper.eq(FinanceCostAllocation::getCompanyId, query.getCompanyId());
        if (query.getAllocationCode() != null && !query.getAllocationCode().isEmpty()) wrapper.like(FinanceCostAllocation::getAllocationCode, query.getAllocationCode());
        if (query.getName() != null && !query.getName().isEmpty()) wrapper.like(FinanceCostAllocation::getName, query.getName());
        if (query.getMethod() != null) wrapper.eq(FinanceCostAllocation::getMethod, query.getMethod());
        if (query.getStatus() != null) wrapper.eq(FinanceCostAllocation::getStatus, query.getStatus());

        Page<FinanceCostAllocation> page = financeCostAllocationService.page(new Page<>(pageReq.getPage(), pageReq.getSize()), wrapper);
        return ApiResponse.ok(new PageResult<>(page.getTotal(), page.getRecords()));
    }

    @Data
    public static class FinanceCostAllocationQuery {
        private PageRequest page = new PageRequest();
        private Long companyId;
        private String allocationCode;
        private String name;
        private Integer method;
        private Integer status;
    }
}