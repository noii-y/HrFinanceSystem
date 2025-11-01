package com.noy.hr.finance.salary.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.noy.hr.finance.common.web.ApiResponse;
import com.noy.hr.finance.common.web.PageRequest;
import com.noy.hr.finance.common.web.PageResult;
import com.noy.hr.finance.salary.entity.SalaryItem;
import com.noy.hr.finance.salary.service.SalaryItemService;
import java.util.List;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/salary/salary-item")
@RequiredArgsConstructor
public class SalaryItemController {

    private final SalaryItemService salaryItemService;

    @GetMapping
    public ApiResponse<?> list() {
        return ApiResponse.ok(salaryItemService.list());
    }

    @GetMapping("/{id}")
    public ApiResponse<?> get(@PathVariable Long id) {
        return ApiResponse.ok(salaryItemService.getById(id));
    }

    @PostMapping
    public ApiResponse<?> create(@RequestBody SalaryItem body) {
        return ApiResponse.ok(salaryItemService.save(body));
    }

    @PutMapping("/{id}")
    public ApiResponse<?> update(@PathVariable Long id, @RequestBody SalaryItem body) {
        body.setId(id);
        return ApiResponse.ok(salaryItemService.updateById(body));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<?> delete(@PathVariable Long id) {
        return ApiResponse.ok(salaryItemService.removeById(id));
    }

    @PostMapping("/search")
    public ApiResponse<PageResult<SalaryItem>> search(@RequestBody(required = false) SalaryItemQuery query,
                                                      @RequestParam(required = false) Integer page,
                                                      @RequestParam(required = false) Integer size) {
        PageRequest pr = new PageRequest();
        if (page != null) pr.setPage(page);
        if (size != null) pr.setSize(size);

        Page<SalaryItem> p = new Page<>(pr.getPage(), pr.getSize());
        LambdaQueryWrapper<SalaryItem> qw = new LambdaQueryWrapper<>();
        if (query != null) {
            if (query.getSchemeId() != null) qw.eq(SalaryItem::getSchemeId, query.getSchemeId());
            if (query.getItemType() != null) qw.eq(SalaryItem::getItemType, query.getItemType());
            if (query.getIsVisible() != null) qw.eq(SalaryItem::getIsVisible, query.getIsVisible());
            if (query.getItemCode() != null && !query.getItemCode().isEmpty()) qw.like(SalaryItem::getItemCode, query.getItemCode());
            if (query.getName() != null && !query.getName().isEmpty()) qw.like(SalaryItem::getName, query.getName());
        }
        Page<SalaryItem> result = salaryItemService.page(p, qw);
        return ApiResponse.ok(new PageResult<>(result.getTotal(), result.getRecords()));
    }

    @PostMapping("/export")
    public ApiResponse<List<SalaryItem>> export(@RequestBody(required = false) SalaryItemQuery query) {
        LambdaQueryWrapper<SalaryItem> qw = new LambdaQueryWrapper<>();
        if (query != null) {
            if (query.getSchemeId() != null) qw.eq(SalaryItem::getSchemeId, query.getSchemeId());
            if (query.getItemType() != null) qw.eq(SalaryItem::getItemType, query.getItemType());
            if (query.getIsVisible() != null) qw.eq(SalaryItem::getIsVisible, query.getIsVisible());
            if (query.getItemCode() != null && !query.getItemCode().isEmpty()) qw.like(SalaryItem::getItemCode, query.getItemCode());
            if (query.getName() != null && !query.getName().isEmpty()) qw.like(SalaryItem::getName, query.getName());
        }
        return ApiResponse.ok(salaryItemService.list(qw));
    }

    @PostMapping("/import")
    public ApiResponse<Boolean> importItems(@RequestBody List<SalaryItem> items) {
        // 批量导入：直接保存传入的项目列表
        return ApiResponse.ok(salaryItemService.saveBatch(items));
    }

    @Data
    public static class SalaryItemQuery {
        private Long schemeId;
        private Integer itemType;
        private Integer isVisible;
        private String itemCode;
        private String name;
    }
}