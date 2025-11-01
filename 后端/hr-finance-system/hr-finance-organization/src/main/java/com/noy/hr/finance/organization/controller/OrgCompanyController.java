package com.noy.hr.finance.organization.controller;

import com.noy.hr.finance.organization.entity.OrgCompany;
import com.noy.hr.finance.organization.service.OrgCompanyService;
import com.noy.hr.finance.common.web.ApiResponse;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organization/org-company")
@RequiredArgsConstructor
public class OrgCompanyController {

    private final OrgCompanyService orgCompanyService;

    @GetMapping
    public List<OrgCompany> list() {
        return orgCompanyService.list();
    }

    @GetMapping("/{id}")
    public OrgCompany get(@PathVariable Long id) {
        return orgCompanyService.getById(id);
    }

    @PostMapping
    public boolean create(@RequestBody OrgCompany body) {
        return orgCompanyService.save(body);
    }

    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody OrgCompany body) {
        body.setId(id);
        return orgCompanyService.updateById(body);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return orgCompanyService.removeById(id);
    }

    // 批量调整：示例为批量更新公司状态
    @PostMapping("/batch-adjust")
    public ApiResponse<Boolean> batchAdjust(@RequestBody BatchAdjustRequest req) {
        if (req.getIds() == null || req.getIds().isEmpty()) {
            return ApiResponse.ok(false);
        }
        OrgCompany patch = new OrgCompany();
        patch.setStatus(req.getStatus());
        boolean ok = orgCompanyService.update(patch,
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<OrgCompany>()
                        .in(OrgCompany::getId, req.getIds()));
        return ApiResponse.ok(ok);
    }

    @Data
    public static class BatchAdjustRequest {
        private List<Long> ids;
        private Integer status;
    }
}
