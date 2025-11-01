package com.noy.hr.finance.social.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.noy.hr.finance.common.web.ApiResponse;
import com.noy.hr.finance.common.web.PageRequest;
import com.noy.hr.finance.common.web.PageResult;
import com.noy.hr.finance.social.entity.SocialEmployeeInsurance;
import com.noy.hr.finance.social.service.SocialEmployeeInsuranceService;
import java.util.List;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/social/social-employee-insurance")
@RequiredArgsConstructor
public class SocialEmployeeInsuranceController {

    private final SocialEmployeeInsuranceService socialEmployeeInsuranceService;

    @GetMapping
    public ApiResponse<?> list() {
        return ApiResponse.ok(socialEmployeeInsuranceService.list());
    }

    @GetMapping("/{id}")
    public ApiResponse<?> get(@PathVariable Long id) {
        return ApiResponse.ok(socialEmployeeInsuranceService.getById(id));
    }

    @PostMapping
    public ApiResponse<?> create(@RequestBody SocialEmployeeInsurance body) {
        return ApiResponse.ok(socialEmployeeInsuranceService.save(body));
    }

    @PutMapping("/{id}")
    public ApiResponse<?> update(@PathVariable Long id, @RequestBody SocialEmployeeInsurance body) {
        body.setId(id);
        return ApiResponse.ok(socialEmployeeInsuranceService.updateById(body));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<?> delete(@PathVariable Long id) {
        return ApiResponse.ok(socialEmployeeInsuranceService.removeById(id));
    }

    @PostMapping("/search")
    public ApiResponse<PageResult<SocialEmployeeInsurance>> search(@RequestBody(required = false) SocialEmployeeInsuranceQuery query,
                                                                   @RequestParam(required = false) Integer page,
                                                                   @RequestParam(required = false) Integer size) {
        PageRequest pr = new PageRequest();
        if (page != null) pr.setPage(page);
        if (size != null) pr.setSize(size);

        Page<SocialEmployeeInsurance> p = new Page<>(pr.getPage(), pr.getSize());
        LambdaQueryWrapper<SocialEmployeeInsurance> qw = new LambdaQueryWrapper<>();
        if (query != null) {
            if (query.getEmployeeId() != null) qw.eq(SocialEmployeeInsurance::getEmployeeId, query.getEmployeeId());
            if (query.getCompanyId() != null) qw.eq(SocialEmployeeInsurance::getCompanyId, query.getCompanyId());
            if (query.getSchemeId() != null) qw.eq(SocialEmployeeInsurance::getSchemeId, query.getSchemeId());
            if (query.getStatus() != null) qw.eq(SocialEmployeeInsurance::getStatus, query.getStatus());
            if (query.getStartMonth() != null && !query.getStartMonth().isEmpty()) qw.eq(SocialEmployeeInsurance::getStartMonth, query.getStartMonth());
            if (query.getEndMonth() != null && !query.getEndMonth().isEmpty()) qw.eq(SocialEmployeeInsurance::getEndMonth, query.getEndMonth());
        }
        Page<SocialEmployeeInsurance> result = socialEmployeeInsuranceService.page(p, qw);
        return ApiResponse.ok(new PageResult<>(result.getTotal(), result.getRecords()));
    }

    // 参保变更：按ID列表批量更新方案、基数或状态等字段（任意提供的字段）
    @PostMapping("/change")
    public ApiResponse<Boolean> change(@RequestBody ChangeRequest req) {
        if (req.getIds() == null || req.getIds().isEmpty()) {
            return ApiResponse.ok(false);
        }
        SocialEmployeeInsurance patch = new SocialEmployeeInsurance();
        patch.setSchemeId(req.getSchemeId());
        patch.setBaseAmount(req.getBaseAmount());
        patch.setStatus(req.getStatus());
        boolean ok = socialEmployeeInsuranceService.update(patch,
                new LambdaQueryWrapper<SocialEmployeeInsurance>().in(SocialEmployeeInsurance::getId, req.getIds()));
        return ApiResponse.ok(ok);
    }

    // 导入：批量新增参保记录
    @PostMapping("/import")
    public ApiResponse<Boolean> importIns(@RequestBody List<SocialEmployeeInsurance> items) {
        return ApiResponse.ok(socialEmployeeInsuranceService.saveBatch(items));
    }

    @Data
    public static class SocialEmployeeInsuranceQuery {
        private Long employeeId;
        private Long companyId;
        private Long schemeId;
        private Integer status;
        private String startMonth;
        private String endMonth;
    }

    @Data
    public static class ChangeRequest {
        private List<Long> ids;
        private Long schemeId;
        private String baseAmount;
        private Integer status;
    }
}