package com.noy.hr.finance.social.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.noy.hr.finance.common.web.ApiResponse;
import com.noy.hr.finance.common.web.PageRequest;
import com.noy.hr.finance.common.web.PageResult;
import com.noy.hr.finance.social.entity.SocialStatement;
import com.noy.hr.finance.social.service.SocialStatementService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/social/social-statement")
@RequiredArgsConstructor
public class SocialStatementController {

    private final SocialStatementService socialStatementService;

    @GetMapping
    public ApiResponse<?> list() {
        return ApiResponse.ok(socialStatementService.list());
    }

    @GetMapping("/{id}")
    public ApiResponse<?> get(@PathVariable Long id) {
        return ApiResponse.ok(socialStatementService.getById(id));
    }

    @PostMapping
    public ApiResponse<?> create(@RequestBody SocialStatement body) {
        return ApiResponse.ok(socialStatementService.save(body));
    }

    @PutMapping("/{id}")
    public ApiResponse<?> update(@PathVariable Long id, @RequestBody SocialStatement body) {
        body.setId(id);
        return ApiResponse.ok(socialStatementService.updateById(body));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<?> delete(@PathVariable Long id) {
        return ApiResponse.ok(socialStatementService.removeById(id));
    }

    @PostMapping("/search")
    public ApiResponse<PageResult<SocialStatement>> search(@RequestBody(required = false) SocialStatementQuery query,
                                                           @RequestParam(required = false) Integer page,
                                                           @RequestParam(required = false) Integer size) {
        PageRequest pr = new PageRequest();
        if (page != null) pr.setPage(page);
        if (size != null) pr.setSize(size);

        Page<SocialStatement> p = new Page<>(pr.getPage(), pr.getSize());
        LambdaQueryWrapper<SocialStatement> qw = new LambdaQueryWrapper<>();
        if (query != null) {
            if (query.getCompanyId() != null) qw.eq(SocialStatement::getCompanyId, query.getCompanyId());
            if (query.getPeriod() != null && !query.getPeriod().isEmpty()) qw.eq(SocialStatement::getPeriod, query.getPeriod());
            if (query.getStatus() != null) qw.eq(SocialStatement::getStatus, query.getStatus());
        }
        Page<SocialStatement> result = socialStatementService.page(p, qw);
        return ApiResponse.ok(new PageResult<>(result.getTotal(), result.getRecords()));
    }

    @Data
    public static class SocialStatementQuery {
        private Long companyId;
        private String period;
        private Integer status;
    }
}