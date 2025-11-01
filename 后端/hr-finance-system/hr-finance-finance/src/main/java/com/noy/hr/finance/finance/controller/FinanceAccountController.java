package com.noy.hr.finance.finance.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.noy.hr.finance.common.web.ApiResponse;
import com.noy.hr.finance.common.web.PageRequest;
import com.noy.hr.finance.common.web.PageResult;
import com.noy.hr.finance.finance.entity.FinanceAccount;
import com.noy.hr.finance.finance.service.FinanceAccountService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/finance/finance-account")
@RequiredArgsConstructor
public class FinanceAccountController {

    private final FinanceAccountService financeAccountService;

    @GetMapping("/{id}")
    public ApiResponse<FinanceAccount> get(@PathVariable Long id) {
        return ApiResponse.ok(financeAccountService.getById(id));
    }

    @PostMapping
    public ApiResponse<Boolean> create(@RequestBody FinanceAccount body) {
        return ApiResponse.ok(financeAccountService.save(body));
    }

    @PutMapping("/{id}")
    public ApiResponse<Boolean> update(@PathVariable Long id, @RequestBody FinanceAccount body) {
        body.setId(id);
        return ApiResponse.ok(financeAccountService.updateById(body));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Boolean> delete(@PathVariable Long id) {
        return ApiResponse.ok(financeAccountService.removeById(id));
    }

    @PostMapping("/search")
    public ApiResponse<PageResult<FinanceAccount>> search(@RequestBody FinanceAccountQuery query) {
        PageRequest pageReq = query.getPage();
        LambdaQueryWrapper<FinanceAccount> wrapper = new LambdaQueryWrapper<>();
        if (query.getCompanyId() != null) wrapper.eq(FinanceAccount::getCompanyId, query.getCompanyId());
        if (query.getAccountCode() != null && !query.getAccountCode().isEmpty()) wrapper.like(FinanceAccount::getAccountCode, query.getAccountCode());
        if (query.getName() != null && !query.getName().isEmpty()) wrapper.like(FinanceAccount::getName, query.getName());
        if (query.getStatus() != null) wrapper.eq(FinanceAccount::getStatus, query.getStatus());

        Page<FinanceAccount> page = financeAccountService.page(new Page<>(pageReq.getPage(), pageReq.getSize()), wrapper);
        return ApiResponse.ok(new PageResult<>(page.getTotal(), page.getRecords()));
    }

    @Data
    public static class FinanceAccountQuery {
        private PageRequest page = new PageRequest();
        private Long companyId;
        private String accountCode;
        private String name;
        private Integer status;
    }
}