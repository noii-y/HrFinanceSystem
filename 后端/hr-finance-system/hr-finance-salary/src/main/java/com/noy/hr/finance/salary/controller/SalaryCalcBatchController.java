package com.noy.hr.finance.salary.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.noy.hr.finance.common.web.ApiResponse;
import com.noy.hr.finance.common.web.PageRequest;
import com.noy.hr.finance.common.web.PageResult;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.noy.hr.finance.organization.entity.OrgEmployee;
import com.noy.hr.finance.organization.service.OrgEmployeeService;
import com.noy.hr.finance.salary.entity.SalaryCalcBatch;
import com.noy.hr.finance.salary.entity.SalaryGroup;
import com.noy.hr.finance.salary.entity.SalaryItem;
import com.noy.hr.finance.salary.entity.SalaryResult;
import com.noy.hr.finance.salary.service.SalaryCalcBatchService;
import com.noy.hr.finance.salary.service.SalaryGroupService;
import com.noy.hr.finance.salary.service.SalaryItemService;
import com.noy.hr.finance.salary.service.SalaryResultService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/salary/salary-calc-batch")
@RequiredArgsConstructor
public class SalaryCalcBatchController {

    private final SalaryCalcBatchService salaryCalcBatchService;
    private final SalaryGroupService salaryGroupService;
    private final SalaryItemService salaryItemService;
    private final SalaryResultService salaryResultService;
    private final OrgEmployeeService orgEmployeeService;

    @GetMapping
    public ApiResponse<?> list() {
        return ApiResponse.ok(salaryCalcBatchService.list());
    }

    @GetMapping("/{id}")
    public ApiResponse<?> get(@PathVariable Long id) {
        return ApiResponse.ok(salaryCalcBatchService.getById(id));
    }

    @PostMapping
    public ApiResponse<?> create(@RequestBody SalaryCalcBatch body) {
        return ApiResponse.ok(salaryCalcBatchService.save(body));
    }

    @PutMapping("/{id}")
    public ApiResponse<?> update(@PathVariable Long id, @RequestBody SalaryCalcBatch body) {
        body.setId(id);
        return ApiResponse.ok(salaryCalcBatchService.updateById(body));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<?> delete(@PathVariable Long id) {
        return ApiResponse.ok(salaryCalcBatchService.removeById(id));
    }

    @PostMapping("/search")
    public ApiResponse<PageResult<SalaryCalcBatch>> search(@RequestBody(required = false) SalaryCalcBatchQuery query,
                                                           @RequestParam(required = false) Integer page,
                                                           @RequestParam(required = false) Integer size) {
        PageRequest pr = new PageRequest();
        if (page != null) pr.setPage(page);
        if (size != null) pr.setSize(size);

        Page<SalaryCalcBatch> p = new Page<>(pr.getPage(), pr.getSize());
        LambdaQueryWrapper<SalaryCalcBatch> qw = new LambdaQueryWrapper<>();
        if (query != null) {
            if (query.getGroupId() != null) qw.eq(SalaryCalcBatch::getGroupId, query.getGroupId());
            if (query.getPeriod() != null && !query.getPeriod().isEmpty()) qw.eq(SalaryCalcBatch::getPeriod, query.getPeriod());
            if (query.getStatus() != null) qw.eq(SalaryCalcBatch::getStatus, query.getStatus());
            if (query.getTriggerType() != null) qw.eq(SalaryCalcBatch::getTriggerType, query.getTriggerType());
        }
        Page<SalaryCalcBatch> result = salaryCalcBatchService.page(p, qw);
        return ApiResponse.ok(new PageResult<>(result.getTotal(), result.getRecords()));
    }

    /**
     * 计算指定批次的薪资结果：
     * - 按批次关联的薪资组，选择部门或公司下的在职员工
     * - 读取薪资方案的薪资项（calcFormula支持常量数值，其他表达式置0）
     * - 生成每位员工的结果：gross(应发)、deductions(扣减)、tax(税额)、social(福利)、net(实发)
     * - 覆盖写入本批次的历史结果
     */
    @PostMapping("/{id}/calculate")
    public ApiResponse<Boolean> calculate(@PathVariable Long id) {
        SalaryCalcBatch batch = salaryCalcBatchService.getById(id);
        if (batch == null) {
            return ApiResponse.ok(false);
        }
        // 标记计算中
        SalaryCalcBatch patch = new SalaryCalcBatch();
        patch.setId(id);
        patch.setStatus(1);
        salaryCalcBatchService.updateById(patch);

        try {
            // 读取薪资组与薪资项
            SalaryGroup group = salaryGroupService.getById(batch.getGroupId());
            if (group == null) throw new IllegalStateException("薪资组不存在");
            java.util.List<SalaryItem> items = salaryItemService.list(new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<SalaryItem>()
                    .eq(SalaryItem::getSchemeId, group.getSchemeId()));

            // 选择员工（优先部门）
            com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<OrgEmployee> empQw = new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<>();
            if (group.getDeptId() != null) {
                empQw.eq(OrgEmployee::getDeptId, group.getDeptId());
            } else {
                empQw.eq(OrgEmployee::getCompanyId, group.getCompanyId());
            }
            empQw.eq(OrgEmployee::getStatus, 1);
            java.util.List<OrgEmployee> employees = orgEmployeeService.list(empQw);

            // 覆盖旧结果
            salaryResultService.remove(new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<SalaryResult>()
                    .eq(SalaryResult::getBatchId, id));

            ObjectMapper mapper = new ObjectMapper();
            java.util.List<SalaryResult> results = new java.util.ArrayList<>();

            for (OrgEmployee emp : employees) {
                java.math.BigDecimal gross = java.math.BigDecimal.ZERO;
                java.math.BigDecimal deductions = java.math.BigDecimal.ZERO;
                java.math.BigDecimal tax = java.math.BigDecimal.ZERO;
                java.math.BigDecimal social = java.math.BigDecimal.ZERO;

                java.util.List<java.util.Map<String, Object>> detail = new java.util.ArrayList<>();
                for (SalaryItem it : items) {
                    java.math.BigDecimal amt;
                    try {
                        String f = it.getCalcFormula();
                        if (f == null || f.trim().isEmpty()) {
                            amt = java.math.BigDecimal.ZERO;
                        } else {
                            amt = new java.math.BigDecimal(f.trim());
                        }
                    } catch (Exception e) {
                        amt = java.math.BigDecimal.ZERO;
                    }

                    java.util.Map<String, Object> d = new java.util.HashMap<>();
                    d.put("code", it.getItemCode());
                    d.put("name", it.getName());
                    d.put("type", it.getItemType());
                    d.put("amount", amt);
                    detail.add(d);

                    if (java.util.Objects.equals(it.getItemType(), 1)) {
                        gross = gross.add(amt);
                    } else if (java.util.Objects.equals(it.getItemType(), 2)) {
                        deductions = deductions.add(amt);
                    } else if (java.util.Objects.equals(it.getItemType(), 3)) {
                        tax = tax.add(amt);
                    } else if (java.util.Objects.equals(it.getItemType(), 4)) {
                        social = social.add(amt);
                    }
                }

                java.math.BigDecimal net = gross.subtract(deductions).subtract(tax).subtract(social);

                SalaryResult r = new SalaryResult();
                r.setBatchId(id);
                r.setEmployeeId(emp.getId());
                r.setGrossAmount(gross);
                r.setTaxAmount(tax);
                r.setSocialAmount(social);
                r.setNetAmount(net);
                r.setIssued(0);
                r.setDetailsJson(mapper.writeValueAsString(detail));
                results.add(r);
            }

            if (!results.isEmpty()) {
                salaryResultService.saveBatch(results);
            }

            // 更新批次
            SalaryCalcBatch finish = new SalaryCalcBatch();
            finish.setId(id);
            finish.setStatus(2);
            finish.setTotalEmployees(employees.size());
            salaryCalcBatchService.updateById(finish);
            return ApiResponse.ok(true);
        } catch (Exception e) {
            SalaryCalcBatch fail = new SalaryCalcBatch();
            fail.setId(id);
            fail.setStatus(3);
            fail.setRemark(e.getMessage());
            salaryCalcBatchService.updateById(fail);
            return ApiResponse.ok(false);
        }
    }

    @Data
    public static class SalaryCalcBatchQuery {
        private Long groupId;
        private String period;
        private Integer status;
        private Integer triggerType;
    }
}