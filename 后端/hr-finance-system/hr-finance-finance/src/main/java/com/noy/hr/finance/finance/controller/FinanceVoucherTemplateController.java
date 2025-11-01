package com.noy.hr.finance.finance.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.noy.hr.finance.common.web.ApiResponse;
import com.noy.hr.finance.common.web.PageRequest;
import com.noy.hr.finance.common.web.PageResult;
import com.noy.hr.finance.finance.entity.FinanceVoucherTemplate;
import com.noy.hr.finance.finance.service.FinanceVoucherTemplateService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/finance/finance-voucher-template")
@RequiredArgsConstructor
public class FinanceVoucherTemplateController {

    private final FinanceVoucherTemplateService financeVoucherTemplateService;

    @GetMapping("/{id}")
    public ApiResponse<FinanceVoucherTemplate> get(@PathVariable Long id) {
        return ApiResponse.ok(financeVoucherTemplateService.getById(id));
    }

    @PostMapping
    public ApiResponse<Boolean> create(@RequestBody FinanceVoucherTemplate body) {
        return ApiResponse.ok(financeVoucherTemplateService.save(body));
    }

    @PutMapping("/{id}")
    public ApiResponse<Boolean> update(@PathVariable Long id, @RequestBody FinanceVoucherTemplate body) {
        body.setId(id);
        return ApiResponse.ok(financeVoucherTemplateService.updateById(body));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Boolean> delete(@PathVariable Long id) {
        return ApiResponse.ok(financeVoucherTemplateService.removeById(id));
    }

    @PostMapping("/search")
    public ApiResponse<PageResult<FinanceVoucherTemplate>> search(@RequestBody FinanceVoucherTemplateQuery query) {
        PageRequest pageReq = query.getPage();
        LambdaQueryWrapper<FinanceVoucherTemplate> wrapper = new LambdaQueryWrapper<>();
        if (query.getCompanyId() != null) wrapper.eq(FinanceVoucherTemplate::getCompanyId, query.getCompanyId());
        if (query.getTemplateCode() != null && !query.getTemplateCode().isEmpty()) wrapper.like(FinanceVoucherTemplate::getTemplateCode, query.getTemplateCode());
        if (query.getName() != null && !query.getName().isEmpty()) wrapper.like(FinanceVoucherTemplate::getName, query.getName());
        if (query.getScene() != null && !query.getScene().isEmpty()) wrapper.eq(FinanceVoucherTemplate::getScene, query.getScene());
        if (query.getStatus() != null) wrapper.eq(FinanceVoucherTemplate::getStatus, query.getStatus());

        Page<FinanceVoucherTemplate> page = financeVoucherTemplateService.page(new Page<>(pageReq.getPage(), pageReq.getSize()), wrapper);
        return ApiResponse.ok(new PageResult<>(page.getTotal(), page.getRecords()));
    }

    @Data
    public static class FinanceVoucherTemplateQuery {
        private PageRequest page = new PageRequest();
        private Long companyId;
        private String templateCode;
        private String name;
        private String scene;
        private Integer status;
    }
}