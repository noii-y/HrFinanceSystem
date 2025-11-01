package com.noy.hr.finance.social.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.noy.hr.finance.common.web.ApiResponse;
import com.noy.hr.finance.common.web.PageRequest;
import com.noy.hr.finance.common.web.PageResult;
import com.noy.hr.finance.social.entity.SocialInsuranceScheme;
import com.noy.hr.finance.social.service.SocialInsuranceSchemeService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/social/social-insurance-scheme")
@RequiredArgsConstructor
public class SocialInsuranceSchemeController {

    private final SocialInsuranceSchemeService socialInsuranceSchemeService;

    @GetMapping
    public ApiResponse<?> list() {
        return ApiResponse.ok(socialInsuranceSchemeService.list());
    }

    @GetMapping("/{id}")
    public ApiResponse<?> get(@PathVariable Long id) {
        return ApiResponse.ok(socialInsuranceSchemeService.getById(id));
    }

    @PostMapping
    public ApiResponse<?> create(@RequestBody SocialInsuranceScheme body) {
        return ApiResponse.ok(socialInsuranceSchemeService.save(body));
    }

    @PutMapping("/{id}")
    public ApiResponse<?> update(@PathVariable Long id, @RequestBody SocialInsuranceScheme body) {
        body.setId(id);
        return ApiResponse.ok(socialInsuranceSchemeService.updateById(body));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<?> delete(@PathVariable Long id) {
        return ApiResponse.ok(socialInsuranceSchemeService.removeById(id));
    }

    @PostMapping("/search")
    public ApiResponse<PageResult<SocialInsuranceScheme>> search(@RequestBody(required = false) SocialInsuranceSchemeQuery query,
                                                                 @RequestParam(required = false) Integer page,
                                                                 @RequestParam(required = false) Integer size) {
        PageRequest pr = new PageRequest();
        if (page != null) pr.setPage(page);
        if (size != null) pr.setSize(size);

        Page<SocialInsuranceScheme> p = new Page<>(pr.getPage(), pr.getSize());
        LambdaQueryWrapper<SocialInsuranceScheme> qw = new LambdaQueryWrapper<>();
        if (query != null) {
            if (query.getCompanyId() != null) qw.eq(SocialInsuranceScheme::getCompanyId, query.getCompanyId());
            if (query.getRegionCode() != null && !query.getRegionCode().isEmpty()) qw.eq(SocialInsuranceScheme::getRegionCode, query.getRegionCode());
            if (query.getStatus() != null) qw.eq(SocialInsuranceScheme::getStatus, query.getStatus());
            if (query.getSchemeCode() != null && !query.getSchemeCode().isEmpty()) qw.like(SocialInsuranceScheme::getSchemeCode, query.getSchemeCode());
            if (query.getName() != null && !query.getName().isEmpty()) qw.like(SocialInsuranceScheme::getName, query.getName());
        }
        Page<SocialInsuranceScheme> result = socialInsuranceSchemeService.page(p, qw);
        return ApiResponse.ok(new PageResult<>(result.getTotal(), result.getRecords()));
    }

    @Data
    public static class SocialInsuranceSchemeQuery {
        private Long companyId;
        private String regionCode;
        private Integer status;
        private String schemeCode;
        private String name;
    }
}