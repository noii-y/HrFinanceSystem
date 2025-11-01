package com.noy.hr.finance.finance.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.noy.hr.finance.common.web.ApiResponse;
import com.noy.hr.finance.common.web.PageRequest;
import com.noy.hr.finance.common.web.PageResult;
import com.noy.hr.finance.finance.entity.FinanceVoucher;
import com.noy.hr.finance.finance.service.FinanceVoucherService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/finance/finance-voucher")
@RequiredArgsConstructor
public class FinanceVoucherController {

    private final FinanceVoucherService financeVoucherService;

    @GetMapping("/{id}")
    public ApiResponse<FinanceVoucher> get(@PathVariable Long id) {
        return ApiResponse.ok(financeVoucherService.getById(id));
    }

    @PostMapping
    public ApiResponse<Boolean> create(@RequestBody FinanceVoucher body) {
        return ApiResponse.ok(financeVoucherService.save(body));
    }

    @PutMapping("/{id}")
    public ApiResponse<Boolean> update(@PathVariable Long id, @RequestBody FinanceVoucher body) {
        body.setId(id);
        return ApiResponse.ok(financeVoucherService.updateById(body));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Boolean> delete(@PathVariable Long id) {
        return ApiResponse.ok(financeVoucherService.removeById(id));
    }

    @PostMapping("/search")
    public ApiResponse<PageResult<FinanceVoucher>> search(@RequestBody FinanceVoucherQuery query) {
        PageRequest pageReq = query.getPage();
        LambdaQueryWrapper<FinanceVoucher> wrapper = new LambdaQueryWrapper<>();
        if (query.getCompanyId() != null) wrapper.eq(FinanceVoucher::getCompanyId, query.getCompanyId());
        if (query.getVoucherNo() != null && !query.getVoucherNo().isEmpty()) wrapper.like(FinanceVoucher::getVoucherNo, query.getVoucherNo());
        if (query.getPeriod() != null && !query.getPeriod().isEmpty()) wrapper.eq(FinanceVoucher::getPeriod, query.getPeriod());
        if (query.getStatus() != null) wrapper.eq(FinanceVoucher::getStatus, query.getStatus());

        Page<FinanceVoucher> page = financeVoucherService.page(new Page<>(pageReq.getPage(), pageReq.getSize()), wrapper);
        return ApiResponse.ok(new PageResult<>(page.getTotal(), page.getRecords()));
    }

    /**
     * 凭证过账
     * 将凭证状态从审核(1)变更为过账(2)，并执行相关业务逻辑
     */
    @PostMapping("/{id}/post")
    public ApiResponse<Boolean> postVoucher(@PathVariable Long id) {
        return ApiResponse.ok(financeVoucherService.postVoucher(id));
    }

    /**
     * 凭证反过账
     * 将凭证状态从过账(2)回退为审核(1)，并撤销相关业务逻辑
     */
    @PostMapping("/{id}/unpost")
    public ApiResponse<Boolean> unpostVoucher(@PathVariable Long id) {
        return ApiResponse.ok(financeVoucherService.unpostVoucher(id));
    }

    @Data
    public static class FinanceVoucherQuery {
        private PageRequest page = new PageRequest();
        private Long companyId;
        private String voucherNo;
        private String period;
        private Integer status;
    }
}