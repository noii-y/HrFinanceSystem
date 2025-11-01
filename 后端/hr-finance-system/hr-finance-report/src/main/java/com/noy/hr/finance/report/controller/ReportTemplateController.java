package com.noy.hr.finance.report.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.noy.hr.finance.common.web.ApiResponse;
import com.noy.hr.finance.common.web.PageRequest;
import com.noy.hr.finance.common.web.PageResult;
import com.noy.hr.finance.report.entity.ReportTemplate;
import com.noy.hr.finance.report.service.ReportTemplateService;
import java.util.List;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/report/report-template")
@RequiredArgsConstructor
public class ReportTemplateController {

    private final ReportTemplateService reportTemplateService;

    @GetMapping("/{id}")
    public ApiResponse<ReportTemplate> get(@PathVariable Long id) {
        return ApiResponse.ok(reportTemplateService.getById(id));
    }

    @PostMapping
    public ApiResponse<Boolean> create(@RequestBody ReportTemplate body) {
        return ApiResponse.ok(reportTemplateService.save(body));
    }

    @PutMapping("/{id}")
    public ApiResponse<Boolean> update(@PathVariable Long id, @RequestBody ReportTemplate body) {
        body.setId(id);
        return ApiResponse.ok(reportTemplateService.updateById(body));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Boolean> delete(@PathVariable Long id) {
        return ApiResponse.ok(reportTemplateService.removeById(id));
    }

    @PostMapping("/search")
    public ApiResponse<PageResult<ReportTemplate>> search(@RequestBody ReportTemplateQuery query) {
        PageRequest pageReq = query.getPage();
        LambdaQueryWrapper<ReportTemplate> wrapper = new LambdaQueryWrapper<>();
        if (query.getCode() != null && !query.getCode().isEmpty()) wrapper.like(ReportTemplate::getCode, query.getCode());
        if (query.getName() != null && !query.getName().isEmpty()) wrapper.like(ReportTemplate::getName, query.getName());
        if (query.getType() != null && !query.getType().isEmpty()) wrapper.eq(ReportTemplate::getType, query.getType());
        if (query.getStatus() != null) wrapper.eq(ReportTemplate::getStatus, query.getStatus());

        Page<ReportTemplate> page = reportTemplateService.page(new Page<>(pageReq.getPage(), pageReq.getSize()), wrapper);
        return ApiResponse.ok(new PageResult<>(page.getTotal(), page.getRecords()));
    }

    @PostMapping("/export")
    public ApiResponse<List<ReportTemplate>> export(@RequestBody ReportTemplateQuery query) {
        LambdaQueryWrapper<ReportTemplate> wrapper = new LambdaQueryWrapper<>();
        if (query.getCode() != null && !query.getCode().isEmpty()) wrapper.like(ReportTemplate::getCode, query.getCode());
        if (query.getName() != null && !query.getName().isEmpty()) wrapper.like(ReportTemplate::getName, query.getName());
        if (query.getType() != null && !query.getType().isEmpty()) wrapper.eq(ReportTemplate::getType, query.getType());
        if (query.getStatus() != null) wrapper.eq(ReportTemplate::getStatus, query.getStatus());

        List<ReportTemplate> list = reportTemplateService.list(wrapper);
        return ApiResponse.ok(list);
    }

    @PostMapping("/print")
    public ApiResponse<Boolean> print(@RequestBody ReportTemplateQuery query) {
        // 这里暂时模拟打印任务的触发，实际项目可对模板内容进行渲染并输出到打印队列
        return ApiResponse.ok(true);
    }

    @Data
    public static class ReportTemplateQuery {
        private PageRequest page = new PageRequest();
        private String code;
        private String name;
        private String type;
        private Integer status;
    }
}