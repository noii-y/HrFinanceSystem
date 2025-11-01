package com.noy.hr.finance.finance.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.noy.hr.finance.common.web.ApiResponse;
import com.noy.hr.finance.common.web.PageRequest;
import com.noy.hr.finance.common.web.PageResult;
import com.noy.hr.finance.finance.entity.FinanceVoucherEntry;
import com.noy.hr.finance.finance.service.FinanceVoucherEntryService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/finance/finance-voucher-entry")
@RequiredArgsConstructor
public class FinanceVoucherEntryController {

    private final FinanceVoucherEntryService financeVoucherEntryService;

    @GetMapping("/{id}")
    public ApiResponse<FinanceVoucherEntry> get(@PathVariable Long id) {
        return ApiResponse.ok(financeVoucherEntryService.getById(id));
    }

    @PostMapping
    public ApiResponse<Boolean> create(@RequestBody FinanceVoucherEntry body) {
        return ApiResponse.ok(financeVoucherEntryService.save(body));
    }

    @PutMapping("/{id}")
    public ApiResponse<Boolean> update(@PathVariable Long id, @RequestBody FinanceVoucherEntry body) {
        body.setId(id);
        return ApiResponse.ok(financeVoucherEntryService.updateById(body));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Boolean> delete(@PathVariable Long id) {
        return ApiResponse.ok(financeVoucherEntryService.removeById(id));
    }

    @PostMapping("/search")
    public ApiResponse<PageResult<FinanceVoucherEntry>> search(@RequestBody FinanceVoucherEntryQuery query) {
        PageRequest pageReq = query.getPage();
        LambdaQueryWrapper<FinanceVoucherEntry> wrapper = new LambdaQueryWrapper<>();
        if (query.getVoucherId() != null) wrapper.eq(FinanceVoucherEntry::getVoucherId, query.getVoucherId());
        if (query.getAccountId() != null) wrapper.eq(FinanceVoucherEntry::getAccountId, query.getAccountId());
        if (query.getSummary() != null && !query.getSummary().isEmpty()) wrapper.like(FinanceVoucherEntry::getSummary, query.getSummary());

        Page<FinanceVoucherEntry> page = financeVoucherEntryService.page(new Page<>(pageReq.getPage(), pageReq.getSize()), wrapper);
        return ApiResponse.ok(new PageResult<>(page.getTotal(), page.getRecords()));
    }

    @Data
    public static class FinanceVoucherEntryQuery {
        private PageRequest page = new PageRequest();
        private Long voucherId;
        private Long accountId;
        private String summary;
    }
}